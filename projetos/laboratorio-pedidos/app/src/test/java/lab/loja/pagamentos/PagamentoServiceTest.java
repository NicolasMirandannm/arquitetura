package lab.loja.pagamentos;

import lab.loja.compartilhado.eventos.Eventos;
import lab.loja.pagamentos.adaptadores.MercadoPagoAdapter;
import lab.loja.pagamentos.adaptadores.MercadoPagoClient;
import lab.loja.pagamentos.api.*;
import lab.loja.pagamentos.api.PagamentosApi.SolicitacaoCobranca;
import lab.loja.pagamentos.aplicacao.GatewayPagamento;
import lab.loja.pagamentos.aplicacao.PagamentoService;
import lab.loja.pagamentos.dominio.ResultadoCobranca;
import lab.loja.pagamentos.dominio.StatusCobranca;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static lab.loja.Check.*;

public class PagamentoServiceTest {
    static List<Object> publicados(GatewayPagamento gw, UUID ref) {
        var eventos = new Eventos();
        var lista = new ArrayList<Object>();
        eventos.assinar(PagamentoAprovado.class, lista::add);
        eventos.assinar(PagamentoRecusado.class, lista::add);
        eventos.assinar(PagamentoIndeterminado.class, lista::add);
        new PagamentoService(gw, eventos).solicitarCobranca(new SolicitacaoCobranca(ref, "c1", BigDecimal.TEN));
        return lista;
    }

    public static void main(String[] args) {
        System.out.println("PagamentoServiceTest");
        var ref = UUID.randomUUID();
        teste("aprovada publica PagamentoAprovado com a referência", () ->
                verdade(publicados((r, c, v) -> ResultadoCobranca.aprovada("tx"), ref).equals(List.of(new PagamentoAprovado(ref, "tx"))), "evento"));
        teste("indeterminada publica PagamentoIndeterminado", () ->
                verdade(publicados((r, c, v) -> ResultadoCobranca.indeterminada(), ref).equals(List.of(new PagamentoIndeterminado(ref))), "evento"));

        var adapter = new MercadoPagoAdapter(new MercadoPagoClient());
        teste("adaptador: approved -> APROVADA", () ->
                verdade(adapter.cobrar(ref, "c", new BigDecimal("100")).status() == StatusCobranca.APROVADA, "approved"));
        teste("adaptador: rejected -> RECUSADA", () ->
                verdade(adapter.cobrar(ref, "c", new BigDecimal("20000")).status() == StatusCobranca.RECUSADA, "rejected"));
        teste("adaptador: timeout -> INDETERMINADA (não RECUSADA)", () ->
                verdade(adapter.cobrar(ref, "c", new BigDecimal("19.99")).status() == StatusCobranca.INDETERMINADA, "timeout"));
        fim();
    }
}
