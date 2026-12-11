package lab.loja.compartilhado.eventos;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Barramento de eventos em memória, síncrono (papel do ApplicationEventPublisher do Spring).
 * LIMITAÇÃO consciente: não é durável. Se o processo cair entre publicar e o listener terminar,
 * o evento se perde. A solução (registro de publicações / outbox) é assunto do M9.
 */
public class Eventos {
    private final Map<Class<?>, List<Consumer<Object>>> assinantes = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <E> void assinar(Class<E> tipo, Consumer<E> listener) {
        assinantes.computeIfAbsent(tipo, t -> new CopyOnWriteArrayList<>()).add((Consumer<Object>) listener);
    }

    public void publicar(Object evento) {
        assinantes.getOrDefault(evento.getClass(), List.of()).forEach(l -> l.accept(evento));
    }
}
