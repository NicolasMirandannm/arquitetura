package lab.loja.pedidos.adaptadores;

import lab.loja.pedidos.aplicacao.PedidoRepositorio;
import lab.loja.pedidos.dominio.Pedido;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositorioEmMemoria implements PedidoRepositorio {
    private final Map<UUID, Pedido> tabela = new ConcurrentHashMap<>();
    @Override public void salvar(Pedido p) { tabela.put(p.id(), p); }
    @Override public Optional<Pedido> buscar(UUID id) { return Optional.ofNullable(tabela.get(id)); }
    @Override public Optional<Pedido> buscarPorReferenciaPagamento(UUID ref) {
        return tabela.values().stream().filter(p -> p.referenciaPagamento().equals(ref)).findFirst();
    }
}
