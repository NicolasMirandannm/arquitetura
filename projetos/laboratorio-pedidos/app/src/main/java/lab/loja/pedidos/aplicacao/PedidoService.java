package lab.loja.pedidos.aplicacao;

import lab.loja.catalogo.api.CatalogoApi;
import lab.loja.pagamentos.api.PagamentosApi;
import lab.loja.pagamentos.api.PagamentosApi.SolicitacaoCobranca;
import lab.loja.pedidos.api.PedidoUseCase;
import lab.loja.pedidos.api.PedidoView;
import lab.loja.pedidos.dominio.ItemPedido;
import lab.loja.pedidos.dominio.Pedido;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Pedidos depende das APIs de catálogo (síncrono: precisa da reserva para seguir)
 * e de pagamentos (só solicita; o resultado volta por evento). Nunca dos internos deles.
 */
public class PedidoService implements PedidoUseCase {
    private final PedidoRepositorio pedidos;
    private final CatalogoApi catalogo;
    private final PagamentosApi pagamentos;

    public PedidoService(PedidoRepositorio pedidos, CatalogoApi catalogo, PagamentosApi pagamentos) {
        this.pedidos = pedidos; this.catalogo = catalogo; this.pagamentos = pagamentos;
    }

    @Override
    public PedidoView criar(CriarPedido cmd) {
        List<ItemPedido> itens = new ArrayList<>();
        for (var e : cmd.quantidades().entrySet()) {
            var r = catalogo.reservar(e.getKey(), e.getValue());
            itens.add(new ItemPedido(r.produtoId(), r.nome(), r.quantidade(), r.precoUnitario()));
        }
        Pedido pedido = Pedido.criar(cmd.clienteId(), itens);
        pedidos.salvar(pedido); // antes de cobrar: a referência existe mesmo se cair durante a chamada

        pagamentos.solicitarCobranca(new SolicitacaoCobranca(pedido.referenciaPagamento(), pedido.clienteId(), pedido.total()));
        // Barramento síncrono: o evento já foi tratado aqui. Com listener assíncrono, o status voltaria AGUARDANDO_PAGAMENTO.
        return consultar(pedido.id()).orElseThrow();
    }

    @Override
    public Optional<PedidoView> consultar(UUID id) {
        return pedidos.buscar(id).map(PedidoService::view);
    }

    static PedidoView view(Pedido p) { return new PedidoView(p.id().toString(), p.status().name(), p.total()); }
}
