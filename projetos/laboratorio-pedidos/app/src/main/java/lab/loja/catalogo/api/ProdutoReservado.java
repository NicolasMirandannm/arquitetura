package lab.loja.catalogo.api;

import java.math.BigDecimal;

/** DTO da fronteira: nunca a entidade Produto. */
public record ProdutoReservado(String produtoId, String nome, BigDecimal precoUnitario, int quantidade) {}
