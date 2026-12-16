package com.shindoclient.addon.api.event;

/** A chat message arrived, without formatting codes (action bar messages included). Fired on the NETWORK thread: do not draw or touch the world here. */
public final class ChatReceiveEvent extends CancellableEvent {
    private final String message;

    public ChatReceiveEvent(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
