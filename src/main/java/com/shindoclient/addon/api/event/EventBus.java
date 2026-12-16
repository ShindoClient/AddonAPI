package com.shindoclient.addon.api.event;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/** Minimal typed event bus. Events are matched by exact class. Safe to post from any thread. */
public final class EventBus {

    /** A listener failing this many times in a row is dropped, so a broken addon cannot flood the log every frame. */
    private static final int MAX_FAILURES = 10;

    private final List<Listener<?>> listeners = new CopyOnWriteArrayList<>();

    public <E extends AddonEvent> Subscription on(Class<E> type, Consumer<? super E> handler) {
        Listener<E> listener = new Listener<>(type, handler);
        listeners.add(listener);
        return () -> listeners.remove(listener);
    }

    /** Host only. */
    public void post(AddonEvent event, BiConsumer<String, Throwable> errorSink) {
        for (Listener<?> listener : listeners) {
            if (listener.type != event.getClass()) {
                continue;
            }
            try {
                listener.accept(event);
                listener.failures = 0;
            } catch (Throwable t) {
                if (++listener.failures >= MAX_FAILURES) {
                    listeners.remove(listener);
                    errorSink.accept("Listener for " + event.getClass().getSimpleName() + " removed after repeated errors", t);
                } else {
                    errorSink.accept("Error in " + event.getClass().getSimpleName() + " listener", t);
                }
            }
        }
    }

    private static final class Listener<E extends AddonEvent> {
        private final Class<E> type;
        private final Consumer<? super E> handler;
        private int failures;

        private Listener(Class<E> type, Consumer<? super E> handler) {
            this.type = type;
            this.handler = handler;
        }

        private void accept(AddonEvent event) {
            handler.accept(type.cast(event));
        }
    }
}
