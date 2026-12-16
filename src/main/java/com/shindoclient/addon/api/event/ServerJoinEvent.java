package com.shindoclient.addon.api.event;

/** Fired when connecting to a server. */
public final class ServerJoinEvent extends AddonEvent {
    private final String address;

    public ServerJoinEvent(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
