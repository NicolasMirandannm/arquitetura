package lab.loja.pedidos.aplicacao;

import lab.loja.pedidos.dominio.Pedido;
import java.util.Optional;
import java.util.UUID;

public interface PedidoRepositorio {
    void salvar(Pedido pedido);
    Optional<Pedido> buscar(UUID id);
    Optional<Pedido> buscarPorReferenciaPagamento(UUID referencia);
}
