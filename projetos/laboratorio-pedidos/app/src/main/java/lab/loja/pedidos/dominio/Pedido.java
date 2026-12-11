package lab.loja.pedidos.dominio;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Pedido {
    private final UUID id;
    private final String clienteId;
    private final List<ItemPedido> itens;
    /** Gerada por nós antes da cobrança: chave de idempotência e referência para conciliar. */
    private final UUID referenciaPagamento;
    private String idTransacaoGateway;
    private StatusPedido status;

    private Pedido(String clienteId, List<ItemPedido> itens) {
        this.id = UUID.randomUUID();
        this.referenciaPagamento = UUID.randomUUID();
        this.clienteId = clienteId;
        this.itens = List.copyOf(itens);
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
    }

    public static Pedido criar(String clienteId, List<ItemPedido> itens) {
        if (itens == null || itens.isEmpty()) throw new IllegalArgumentException("pedido sem itens");
        return new Pedido(clienteId, itens);
    }

    public BigDecimal total() {
        return itens.stream().map(ItemPedido::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Idempotente: o mesmo evento entregue duas vezes não muda nada nem lança erro. */
    public void confirmarPagamento(String idTransacao) {
        if (status == StatusPedido.PAGO) return;
        exigirPendente();
        this.idTransacaoGateway = idTransacao;
        this.status = StatusPedido.PAGO;
    }

    public void recusarPagamento(String idTransacao) {
        if (status == StatusPedido.PAGAMENTO_RECUSADO) return;
        exigirPendente();
        this.idTransacaoGateway = idTransacao;
        this.status = StatusPedido.PAGAMENTO_RECUSADO;
    }

    public void colocarPagamentoEmVerificacao() {
        if (status == StatusPedido.PAGAMENTO_EM_VERIFICACAO) return;
        exigirPendente();
        this.status = StatusPedido.PAGAMENTO_EM_VERIFICACAO;
    }

    private void exigirPendente() {
        if (status != StatusPedido.AGUARDANDO_PAGAMENTO && status != StatusPedido.PAGAMENTO_EM_VERIFICACAO)
            throw new IllegalStateException("pedido " + id + " já está " + status);
    }

    public UUID id() { return id; }
    public String clienteId() { return clienteId; }
    public List<ItemPedido> itens() { return itens; }
    public UUID referenciaPagamento() { return referenciaPagamento; }
    public String idTransacaoGateway() { return idTransacaoGateway; }
    public StatusPedido status() { return status; }
}
