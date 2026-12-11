package lab.loja.pagamentos.api;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * API pública de pagamentos. Não devolve o resultado: ele sai como evento.
 * Pagamentos não conhece pedidos; só sabe que alguém pediu uma cobrança com uma referência.
 */
@FunctionalInterface
public interface PagamentosApi {
    record SolicitacaoCobranca(UUID referencia, String clienteId, BigDecimal valor) {}
    void solicitarCobranca(SolicitacaoCobranca solicitacao);
}
