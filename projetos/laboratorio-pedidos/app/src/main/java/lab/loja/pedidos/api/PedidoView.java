package lab.loja.pedidos.api;

import java.math.BigDecimal;

/** DTO da fronteira do módulo: a entidade Pedido não sai de pedidos. */
public record PedidoView(String id, String status, BigDecimal total) {}
