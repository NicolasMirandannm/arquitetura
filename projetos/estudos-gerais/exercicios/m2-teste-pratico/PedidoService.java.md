# M2 — teste prático: revisão de código

Contexto: API de pedidos em Spring Boot 3, Java 21, PostgreSQL. O código abaixo está em produção e "funciona".
Tarefa: revisar como arquiteto. Para cada problema: o que está errado, que falha concreta isso causa, como corrigir e qual o trade-off da correção.

```java
// ===== pacote com.loja.pedidos.controller =====
@RestController
public class PedidoController {

    @Autowired
    PedidoService service;

    @PostMapping("/pedidos")
    public Pedido criar(@RequestBody CriarPedidoRequest req) {
        return service.criarPedido(req);
    }
}

// ===== pacote com.loja.pedidos.domain =====
@Entity
public class Pedido {
    @Id @GeneratedValue Long id;
    String clienteEmail;
    String tipoCliente;            // "COMUM", "VIP", "FUNCIONARIO"
    BigDecimal total;
    String status;                 // "NOVO", "PAGO", "RECUSADO"
    @OneToMany(cascade = CascadeType.ALL)
    List<ItemPedido> itens = new ArrayList<>();
    // getters e setters para todos os campos
}

// ===== pacote com.loja.pedidos.service =====
import com.loja.infra.mercadopago.MercadoPagoClient;
import com.loja.infra.mercadopago.MercadoPagoResponse;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;     // Spring Data JPA
    private final ProdutoRepository produtoRepository;   // Spring Data JPA
    private final MercadoPagoClient mercadoPago;         // cliente HTTP do gateway
    private final JavaMailSender mailSender;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdutoRepository produtoRepository,
                         MercadoPagoClient mercadoPago,
                         JavaMailSender mailSender) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
        this.mercadoPago = mercadoPago;
        this.mailSender = mailSender;
    }

    @Transactional
    public Pedido criarPedido(CriarPedidoRequest req) {
        if (req.getItens() == null || req.getItens().isEmpty()) {
            throw new RuntimeException("Pedido vazio");
        }

        Pedido p = new Pedido();
        p.setClienteEmail(req.getEmail());
        p.setTipoCliente(req.getTipoCliente());
        p.setStatus("NOVO");

        BigDecimal total = BigDecimal.ZERO;
        for (ItemRequest i : req.getItens()) {
            Produto prod = produtoRepository.findById(i.getProdutoId()).get();
            if (prod.getEstoque() < i.getQuantidade()) {
                throw new RuntimeException("Sem estoque");
            }
            prod.setEstoque(prod.getEstoque() - i.getQuantidade());
            produtoRepository.save(prod);
            total = total.add(prod.getPreco().multiply(BigDecimal.valueOf(i.getQuantidade())));
            p.getItens().add(new ItemPedido(prod.getId(), i.getQuantidade(), prod.getPreco()));
        }

        if (p.getTipoCliente().equals("VIP")) {
            total = total.multiply(new BigDecimal("0.90"));
        } else if (p.getTipoCliente().equals("FUNCIONARIO")) {
            total = total.multiply(new BigDecimal("0.70"));
        }
        p.setTotal(total);
        pedidoRepository.save(p);

        // chamada HTTP ao gateway, timeout padrão do cliente
        MercadoPagoResponse resp = mercadoPago.cobrar(req.getCartaoToken(), total);
        if (resp.getStatus().equals("approved")) {
            p.setStatus("PAGO");
        } else {
            p.setStatus("RECUSADO");
        }
        pedidoRepository.save(p);

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(p.getClienteEmail());
        msg.setSubject("Pedido " + p.getId());
        msg.setText("Status: " + p.getStatus());
        mailSender.send(msg);

        new RelatorioVendasHelper().registrar(p);   // grava uma linha num CSV em disco

        return p;
    }
}
```
