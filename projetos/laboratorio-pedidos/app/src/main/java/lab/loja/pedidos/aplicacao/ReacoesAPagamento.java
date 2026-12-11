package lab.loja.pedidos.aplicacao;

import lab.loja.pagamentos.api.PagamentoAprovado;
import lab.loja.pagamentos.api.PagamentoIndeterminado;
import lab.loja.pagamentos.api.PagamentoRecusado;
import lab.loja.pedidos.dominio.Pedido;

import java.util.UUID;
import java.util.function.Consumer;

/** Listeners de pedidos para os eventos de pagamentos. Pagamentos não sabe que isto existe. */
public class ReacoesAPagamento {
    private final PedidoRepositorio pedidos;
    public ReacoesAPagamento(PedidoRepositorio pedidos) { this.pedidos = pedidos; }

    public void aoAprovar(PagamentoAprovado e)       { atualizar(e.referencia(), p -> p.confirmarPagamento(e.idTransacaoGateway())); }
    public void aoRecusar(PagamentoRecusado e)       { atualizar(e.referencia(), p -> p.recusarPagamento(e.idTransacaoGateway())); }
    // Lacuna consciente: ao recusar, o estoque reservado não é devolvido (compensação/saga: M9).
    public void aoFicarIndeterminado(PagamentoIndeterminado e) { atualizar(e.referencia(), Pedido::colocarPagamentoEmVerificacao); }

    private void atualizar(UUID referencia, Consumer<Pedido> acao) {
        Pedido p = pedidos.buscarPorReferenciaPagamento(referencia)
                .orElseThrow(() -> new IllegalStateException("nenhum pedido com referência " + referencia));
        acao.accept(p);
        pedidos.salvar(p);
    }
}
