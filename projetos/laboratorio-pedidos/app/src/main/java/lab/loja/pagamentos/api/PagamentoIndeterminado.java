package lab.loja.pagamentos.api;

import java.util.UUID;

/** Não sabemos se cobrou (timeout). Exige conciliação pela referência (M9). */
public record PagamentoIndeterminado(UUID referencia) {}
