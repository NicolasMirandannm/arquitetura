package lab.loja.arquitetura;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import java.util.regex.Pattern;
import java.util.spi.ToolProvider;

/**
 * Fronteiras do monólito modular, verificadas no bytecode com jdeps (papel do ArchUnit / Spring Modulith).
 *  1. Entre módulos, só se usa o pacote api do outro módulo.
 *  2. O pacote api não depende dos internos do próprio módulo (senão vaza).
 *  3. Sem ciclos entre módulos.
 *  4. Dentro do módulo, Dependency Rule: dominio -> só dominio/api próprio/compartilhado; aplicacao não usa adaptadores.
 *  5. compartilhado não depende de nenhum módulo.
 *  lab.loja.App (composition root) é a exceção.
 */
public class ArquiteturaModulosTest {
    static final String BASE = "lab.loja.";
    static final String COMPARTILHADO = "compartilhado";

    record Local(String modulo, String camada) {}

    public static void main(String[] args) {
        String classes = args.length > 0 ? args[0] : "out/main";
        List<String[]> deps = dependencias(classes);
        Set<String> violacoes = new TreeSet<>();
        Map<String, Set<String>> grafo = new TreeMap<>();

        for (String[] d : deps) {
            Local de = local(d[0]), para = local(d[1]);
            if (de == null || para == null || de.modulo().equals("raiz")) continue;
            String regra = null;

            if (!de.modulo().equals(para.modulo())) {
                if (de.modulo().equals(COMPARTILHADO))
                    regra = "compartilhado não depende de módulo";
                else if (!para.modulo().equals(COMPARTILHADO)) {
                    grafo.computeIfAbsent(de.modulo(), k -> new TreeSet<>()).add(para.modulo());
                    if (!para.camada().equals("api"))
                        regra = "módulo " + de.modulo() + " usa interno de " + para.modulo();
                }
            } else if (de.camada().equals("api") && !para.camada().equals("api"))
                regra = "api de " + de.modulo() + " vaza tipo interno";
            else if (de.camada().equals("dominio") && !Set.of("dominio", "api").contains(para.camada()))
                regra = "domínio de " + de.modulo() + " depende de " + para.camada();
            else if (de.camada().equals("aplicacao") && para.camada().equals("adaptadores"))
                regra = "aplicação de " + de.modulo() + " depende de adaptadores";

            if (regra != null) violacoes.add(regra + ": " + d[0] + " -> " + d[1]);
        }
        ciclos(grafo).forEach(c -> violacoes.add("ciclo entre módulos: " + c));

        System.out.println("ArquiteturaModulosTest: " + deps.size() + " dependências; grafo de módulos " + grafo);
        if (violacoes.isEmpty()) { System.out.println("  OK    fronteiras respeitadas, sem ciclos"); return; }
        violacoes.forEach(v -> System.out.println("  FALHA " + v));
        System.exit(1);
    }

    static Local local(String classe) {
        if (!classe.startsWith(BASE)) return null;
        String[] p = classe.substring(BASE.length()).split("\\.");
        if (p.length == 1) return new Local("raiz", "");
        return new Local(p[0], p.length > 2 ? p[1] : "");
    }

    static List<String> ciclos(Map<String, Set<String>> g) {
        List<String> r = new ArrayList<>();
        for (String a : g.keySet())
            for (String b : g.get(a))
                if (a.compareTo(b) < 0 && alcanca(g, b, a, new HashSet<>())) r.add(a + " <-> " + b);
        return r;
    }

    static boolean alcanca(Map<String, Set<String>> g, String de, String alvo, Set<String> vistos) {
        if (de.equals(alvo)) return true;
        if (!vistos.add(de)) return false;
        for (String n : g.getOrDefault(de, Set.of())) if (alcanca(g, n, alvo, vistos)) return true;
        return false;
    }

    static List<String[]> dependencias(String pastaClasses) {
        ToolProvider jdeps = ToolProvider.findFirst("jdeps").orElseThrow();
        StringWriter out = new StringWriter();
        int rc = jdeps.run(new PrintWriter(out), new PrintWriter(System.err), "-verbose:class", "-filter:none", pastaClasses);
        if (rc != 0) throw new IllegalStateException("jdeps falhou: " + rc);
        Pattern linha = Pattern.compile("^\\s+(\\S+)\\s+->\\s+(\\S+)");
        List<String[]> r = new ArrayList<>();
        for (String l : out.toString().split("\\R")) { var m = linha.matcher(l); if (m.find()) r.add(new String[]{m.group(1), m.group(2)}); }
        return r;
    }
}
