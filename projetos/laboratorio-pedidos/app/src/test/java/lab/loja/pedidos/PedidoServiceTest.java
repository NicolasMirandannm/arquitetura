package lab.loja.pedidos;

import lab.loja.catalogo.api.CatalogoApi;
import lab.loja.catalogo.api.EstoqueInsuficienteException;
import lab.loja.catalogo.api.ProdutoReservado;
import lab.loja.compartilhado.eventos.Eventos;
import lab.loja.pagamentos.api.*;
import lab.loja.pedidos.adaptadores.PedidoRepositorioEmMemoria;
import lab.loja.pedidos.api.PedidoUseCase.CriarPedido;
import lab.loja.pedidos.aplicacao.PedidoService;
import lab.loja.pedidos.aplicacao.ReacoesAPagamento;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

import static lab.loja.Check.*;

/** Testa o módulo pedidos sozinho: catálogo e pagamentos são simulados pelas APIs públicas deles. */
public class PedidoServiceTest {

    static final CatalogoApi CATALOGO = (id, qtd) -> new ProdutoReservado(id, "Teclado", new BigDecimal("250"), qtd);

    /** Monta pedidos com um "pagamentos" falso que publica o evento escolhido. */
    static PedidoService montar(PedidoRepositorioEmMemoria repo, Function<UUID, Object> eventoDoPagamento) {
        var eventos = new Eventos();
        var reacoes = new ReacoesAPagamento(repo);
        eventos.assinar(PagamentoAprovado.class, reacoes::aoAprovar);
        eventos.assinar(PagamentoRecusado.class, reacoes::aoRecusar);
        eventos.assinar(PagamentoIndeterminado.class, reacoes::aoFicarIndeterminado);
        PagamentosApi pagamentos = s -> eventos.publicar(eventoDoPagamento.apply(s.referencia()));
        return new PedidoService(repo, CATALOGO, pagamentos);
    }

    public static void main(String[] args) {
        System.out.println("PedidoServiceTest");
        var cmd = new CriarPedido("c1", Map.of("p1", 2));

        teste("evento PagamentoAprovado deixa o pedido PAGO", () -> {
            var v = montar(new PedidoRepositorioEmMemoria(), ref -> new PagamentoAprovado(ref, "tx-1")).criar(cmd);
            verdade(v.status().equals("PAGO"), v.status());
            verdade(v.total().compareTo(new BigDecimal("500")) == 0, "total com preço da reserva");
        });

        teste("evento PagamentoRecusado deixa PAGAMENTO_RECUSADO", () -> {
            var v = montar(new PedidoRepositorioEmMemoria(), ref -> new PagamentoRecusado(ref, "tx-2")).criar(cmd);
            verdade(v.status().equals("PAGAMENTO_RECUSADO"), v.status());
        });

        teste("evento PagamentoIndeterminado deixa EM_VERIFICACAO", () -> {
            var v = montar(new PedidoRepositorioEmMemoria(), PagamentoIndeterminado::new).criar(cmd);
            verdade(v.status().equals("PAGAMENTO_EM_VERIFICACAO"), v.status());
        });

        teste("listener idempotente: PagamentoAprovado entregue duas vezes não quebra", () -> {
            var repo = new PedidoRepositorioEmMemoria();
            var ultimo = new AtomicReference<PagamentoAprovado>();
            var v = montar(repo, ref -> { var e = new PagamentoAprovado(ref, "tx-3"); ultimo.set(e); return e; }).criar(cmd);
            new ReacoesAPagamento(repo).aoAprovar(ultimo.get()); // reentrega
            verdade(repo.buscar(UUID.fromString(v.id())).orElseThrow().status().name().equals("PAGO"), "continua PAGO");
        });

        teste("estoque insuficiente no catálogo: nada é cobrado", () -> {
            var cobrou = new AtomicReference<>(false);
            CatalogoApi semEstoque = (id, qtd) -> { throw new EstoqueInsuficienteException(id, 0, qtd); };
            PagamentosApi pagamentos = s -> cobrou.set(true);
            lanca(EstoqueInsuficienteException.class,
                    () -> new PedidoService(new PedidoRepositorioEmMemoria(), semEstoque, pagamentos).criar(cmd));
            verdade(!cobrou.get(), "não deveria cobrar");
        });

        fim();
    }
}
