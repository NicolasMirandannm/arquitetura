package lab.loja.pedidos.api;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/** API pública do módulo pedidos (porta de entrada por recurso). */
public interface PedidoUseCase {
    record CriarPedido(String clienteId, Map<String, Integer> quantidades) {}
    PedidoView criar(CriarPedido comando);
    Optional<PedidoView> consultar(UUID id);
}
