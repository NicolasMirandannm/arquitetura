package lab.loja.pagamentos.adaptadores;

import lab.loja.pagamentos.aplicacao.GatewayPagamento;
import lab.loja.pagamentos.dominio.ResultadoCobranca;

import java.math.BigDecimal;
import java.net.SocketTimeoutException;
import java.util.UUID;

/** Adaptador de saída: traduz o vocabulário do Mercado Pago para o do domínio. */
public class MercadoPagoAdapter implements GatewayPagamento {
    private final MercadoPagoClient client;
    public MercadoPagoAdapter(MercadoPagoClient client) { this.client = client; }

    @Override
    public ResultadoCobranca cobrar(UUID referencia, String clienteId, BigDecimal valor) {
        try {
            var r = client.cobrar(referencia.toString(), clienteId, valor);
            return switch (r.status()) {
                case "approved" -> ResultadoCobranca.aprovada(r.idTransacao());
                case "rejected" -> ResultadoCobranca.recusada(r.idTransacao());
                default -> ResultadoCobranca.indeterminada(); // status desconhecido: não presumir
            };
        } catch (SocketTimeoutException e) {
            return ResultadoCobranca.indeterminada(); // pode ter cobrado: conciliar pela referência
        }
    }
}
