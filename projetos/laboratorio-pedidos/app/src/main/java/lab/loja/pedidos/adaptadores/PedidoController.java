package lab.loja.pedidos.adaptadores;

import lab.loja.pedidos.api.PedidoUseCase;
import lab.loja.pedidos.api.PedidoView;

import java.util.Map;
import java.util.UUID;

/** Controller do recurso pedido (HTTP simulado). Só enxerga a API do próprio módulo. */
public class PedidoController {
    public record CriarPedidoRequest(String clienteId, Map<String, Integer> itens) {}

    private final PedidoUseCase pedidos;
    public PedidoController(PedidoUseCase pedidos) { this.pedidos = pedidos; }

    public PedidoView criar(CriarPedidoRequest req) {
        return pedidos.criar(new PedidoUseCase.CriarPedido(req.clienteId(), req.itens()));
    }

    public PedidoView consultar(String id) {
        return pedidos.consultar(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("pedido não encontrado: " + id));
    }
}
