package lab.loja.pedidos.dominio;

import java.math.BigDecimal;

/** Cópia do nome e do preço NO MOMENTO da compra: dado de pedidos, não referência viva ao catálogo. */
public record ItemPedido(String produtoId, String nomeProduto, int quantidade, BigDecimal precoUnitario) {
    public ItemPedido {
        if (quantidade <= 0) throw new IllegalArgumentException("quantidade deve ser positiva");
    }
    public BigDecimal subtotal() { return precoUnitario.multiply(BigDecimal.valueOf(quantidade)); }
}
