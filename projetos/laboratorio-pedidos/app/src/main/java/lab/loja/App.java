package lab.loja;

import lab.loja.catalogo.adaptadores.ProdutoRepositorioEmMemoria;
import lab.loja.catalogo.aplicacao.CatalogoService;
import lab.loja.catalogo.dominio.Produto;
import lab.loja.compartilhado.eventos.Eventos;
import lab.loja.pagamentos.adaptadores.MercadoPagoAdapter;
import lab.loja.pagamentos.adaptadores.MercadoPagoClient;
import lab.loja.pagamentos.api.PagamentoAprovado;
import lab.loja.pagamentos.api.PagamentoIndeterminado;
import lab.loja.pagamentos.api.PagamentoRecusado;
import lab.loja.pagamentos.aplicacao.PagamentoService;
import lab.loja.pedidos.adaptadores.PedidoController;
import lab.loja.pedidos.adaptadores.PedidoController.CriarPedidoRequest;
import lab.loja.pedidos.adaptadores.PedidoRepositorioEmMemoria;
import lab.loja.pedidos.aplicacao.PedidoService;
import lab.loja.pedidos.aplicacao.ReacoesAPagamento;

import java.math.BigDecimal;
import java.util.Map;

/** Composition root: único lugar autorizado a conhecer os internos de todos os módulos (papel do Spring). */
public class App {
    public static void main(String[] args) {
        var eventos = new Eventos();

        var catalogo = new CatalogoService(new ProdutoRepositorioEmMemoria());
        catalogo.cadastrar(new Produto("p1", "Teclado", new BigDecimal("250.00"), 10));
        catalogo.cadastrar(new Produto("p2", "Monitor", new BigDecimal("1200.00"), 3));
        catalogo.cadastrar(new Produto("p3", "Cabo", new BigDecimal("19.99"), 50));
        catalogo.cadastrar(new Produto("p9", "Servidor", new BigDecimal("20000.00"), 2));

        var pagamentos = new PagamentoService(new MercadoPagoAdapter(new MercadoPagoClient()), eventos);

        var repoPedidos = new PedidoRepositorioEmMemoria();
        var reacoes = new ReacoesAPagamento(repoPedidos);
        eventos.assinar(PagamentoAprovado.class, reacoes::aoAprovar);
        eventos.assinar(PagamentoRecusado.class, reacoes::aoRecusar);
        eventos.assinar(PagamentoIndeterminado.class, reacoes::aoFicarIndeterminado);

        var controller = new PedidoController(new PedidoService(repoPedidos, catalogo, pagamentos));

        var ok = controller.criar(new CriarPedidoRequest("cli-1", Map.of("p1", 2, "p2", 1)));
        System.out.println("aprovado:   " + ok);
        System.out.println("consulta:   " + controller.consultar(ok.id()));
        System.out.println("recusado:   " + controller.criar(new CriarPedidoRequest("cli-2", Map.of("p9", 1))));
        System.out.println("timeout:    " + controller.criar(new CriarPedidoRequest("cli-3", Map.of("p3", 1))));
    }
}
