package com.shindoclient.addon.api.event;

/** A key was pressed while no screen was open. Uses LWJGL 2 key codes. */
public final class KeyEvent extends AddonEvent {
    private final int keyCode;

    public KeyEvent(int keyCode) {
        this.keyCode = keyCode;
    }

    public int getKeyCode() {
        return keyCode;
    }
}
