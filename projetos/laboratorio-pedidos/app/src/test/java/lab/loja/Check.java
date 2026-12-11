package lab.loja;

/** Mini "framework" de teste: sem rede para baixar JUnit. */
public final class Check {
    private static int falhas = 0;
    public static void teste(String nome, Runnable corpo) {
        try { corpo.run(); System.out.println("  OK    " + nome); }
        catch (Throwable t) { falhas++; System.out.println("  FALHA " + nome + " -> " + t.getMessage()); }
    }
    public static void verdade(boolean cond, String msg) { if (!cond) throw new AssertionError(msg); }
    public static void lanca(Class<? extends Throwable> tipo, Runnable r) {
        try { r.run(); } catch (Throwable t) { if (tipo.isInstance(t)) return; throw new AssertionError("lançou " + t); }
        throw new AssertionError("esperava " + tipo.getSimpleName());
    }
    public static void fim() { if (falhas > 0) { System.out.println(falhas + " falha(s)"); System.exit(1); } }
}
