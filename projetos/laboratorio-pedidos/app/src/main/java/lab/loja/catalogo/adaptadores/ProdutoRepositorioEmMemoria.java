package lab.loja.catalogo.adaptadores;

import lab.loja.catalogo.aplicacao.ProdutoRepositorio;
import lab.loja.catalogo.dominio.Produto;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ProdutoRepositorioEmMemoria implements ProdutoRepositorio {
    private final Map<String, Produto> tabela = new ConcurrentHashMap<>();
    @Override public void salvar(Produto p) { tabela.put(p.id(), p); }
    @Override public Optional<Produto> buscar(String id) { return Optional.ofNullable(tabela.get(id)); }
}
