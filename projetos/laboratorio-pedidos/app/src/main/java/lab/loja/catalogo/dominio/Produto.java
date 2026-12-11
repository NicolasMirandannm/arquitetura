package lab.loja.catalogo.dominio;

import lab.loja.catalogo.api.EstoqueInsuficienteException;
import java.math.BigDecimal;

public class Produto {
    private final String id;
    private final String nome;
    private final BigDecimal preco;
    private int estoque;

    public Produto(String id, String nome, BigDecimal preco, int estoque) {
        this.id = id; this.nome = nome; this.preco = preco; this.estoque = estoque;
    }

    public void baixarEstoque(int quantidade) {
        if (quantidade > estoque) throw new EstoqueInsuficienteException(id, estoque, quantidade);
        estoque -= quantidade;
    }

    public String id() { return id; }
    public String nome() { return nome; }
    public BigDecimal preco() { return preco; }
    public int estoque() { return estoque; }
}
