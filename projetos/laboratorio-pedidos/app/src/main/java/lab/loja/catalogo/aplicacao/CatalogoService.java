package lab.loja.catalogo.aplicacao;

import lab.loja.catalogo.api.CatalogoApi;
import lab.loja.catalogo.api.ProdutoReservado;
import lab.loja.catalogo.dominio.Produto;

/** public por exigência do Java (pacotes diferentes); a fronteira é garantida pelo teste de arquitetura. */
public class CatalogoService implements CatalogoApi {
    private final ProdutoRepositorio produtos;
    public CatalogoService(ProdutoRepositorio produtos) { this.produtos = produtos; }

    public void cadastrar(Produto produto) { produtos.salvar(produto); }

    @Override
    public ProdutoReservado reservar(String produtoId, int quantidade) {
        Produto p = produtos.buscar(produtoId)
                .orElseThrow(() -> new IllegalArgumentException("produto inexistente: " + produtoId));
        p.baixarEstoque(quantidade);
        produtos.salvar(p);
        return new ProdutoReservado(p.id(), p.nome(), p.preco(), quantidade);
    }
}
