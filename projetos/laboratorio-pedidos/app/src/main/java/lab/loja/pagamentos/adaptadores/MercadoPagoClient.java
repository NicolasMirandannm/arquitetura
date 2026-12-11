package lab.loja.pagamentos.adaptadores;

import java.math.BigDecimal;
import java.net.SocketTimeoutException;
import java.util.UUID;

/** Simula o SDK externo: recusa acima de 10.000; dá timeout se o valor terminar em ,99 (para o laboratório). */
public class MercadoPagoClient {
    public record MercadoPagoResposta(String status, String idTransacao) {}

    public MercadoPagoResposta cobrar(String externalReference, String payerId, BigDecimal valor) throws SocketTimeoutException {
        if (valor.remainder(BigDecimal.ONE).compareTo(new BigDecimal("0.99")) == 0)
            throw new SocketTimeoutException("Read timed out");
        String status = valor.compareTo(new BigDecimal("10000")) > 0 ? "rejected" : "approved";
        return new MercadoPagoResposta(status, "mp-" + UUID.randomUUID());
    }
}
