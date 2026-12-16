package com.shindoclient.addon.api.event;

/** The player is about to send a chat message. Cancel to keep it local. */
public final class ChatSendEvent extends CancellableEvent {
    private final String message;

    public ChatSendEvent(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
