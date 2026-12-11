package lab.loja.pagamentos.aplicacao;

import lab.loja.compartilhado.eventos.Eventos;
import lab.loja.pagamentos.api.PagamentoAprovado;
import lab.loja.pagamentos.api.PagamentoIndeterminado;
import lab.loja.pagamentos.api.PagamentoRecusado;
import lab.loja.pagamentos.api.PagamentosApi;

public class PagamentoService implements PagamentosApi {
    private final GatewayPagamento gateway;
    private final Eventos eventos;

    public PagamentoService(GatewayPagamento gateway, Eventos eventos) {
        this.gateway = gateway; this.eventos = eventos;
    }

    @Override
    public void solicitarCobranca(SolicitacaoCobranca s) {
        var r = gateway.cobrar(s.referencia(), s.clienteId(), s.valor());
        eventos.publicar(switch (r.status()) {
            case APROVADA -> new PagamentoAprovado(s.referencia(), r.idTransacaoGateway());
            case RECUSADA -> new PagamentoRecusado(s.referencia(), r.idTransacaoGateway());
            case INDETERMINADA -> new PagamentoIndeterminado(s.referencia());
        });
    }
}
