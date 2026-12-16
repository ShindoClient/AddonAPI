package com.shindoclient.addon.api.event;

public abstract class CancellableEvent extends AddonEvent {
    private boolean cancelled;

    public final boolean isCancelled() {
        return cancelled;
    }

    public final void cancel() {
        cancelled = true;
    }
}
