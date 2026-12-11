package lab.loja.catalogo.api;

/** API pública do módulo catálogo. Quem está fora só enxerga este pacote. */
@FunctionalInterface
public interface CatalogoApi {
    /** Baixa o estoque e devolve preço e nome do momento da reserva. */
    ProdutoReservado reservar(String produtoId, int quantidade);
}
