package lab.loja.catalogo.aplicacao;

import lab.loja.catalogo.dominio.Produto;
import java.util.Optional;

public interface ProdutoRepositorio {
    Optional<Produto> buscar(String id);
    void salvar(Produto produto);
}
