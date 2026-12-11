package lab.loja.pagamentos.aplicacao;

import lab.loja.pagamentos.dominio.ResultadoCobranca;
import java.math.BigDecimal;
import java.util.UUID;

@FunctionalInterface
public interface GatewayPagamento {
    ResultadoCobranca cobrar(UUID referencia, String clienteId, BigDecimal valor);
}
