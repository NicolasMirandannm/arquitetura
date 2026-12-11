package lab.loja.pagamentos.api;

import java.util.UUID;

/** Evento publicado (contrato público do módulo). */
public record PagamentoAprovado(UUID referencia, String idTransacaoGateway) {}
