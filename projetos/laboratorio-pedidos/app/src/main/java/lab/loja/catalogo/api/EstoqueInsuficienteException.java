package lab.loja.catalogo.api;

/** Fica na API porque quem chama o catálogo precisa poder tratá-la. */
public class EstoqueInsuficienteException extends RuntimeException {
    public EstoqueInsuficienteException(String produtoId, int disponivel, int pedido) {
        super("Estoque insuficiente para " + produtoId + ": disponível " + disponivel + ", pedido " + pedido);
    }
}
