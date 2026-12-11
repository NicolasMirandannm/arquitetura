package lab.loja.pagamentos.api;

import java.util.UUID;

public record PagamentoRecusado(UUID referencia, String idTransacaoGateway) {}
