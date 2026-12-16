package com.shindoclient.addon.api;

/** Read and act on the game without depending on Minecraft classes. */
public interface ShindoGame {

    /** Prints a message to the local chat only. */
    void printChat(String message);

    /** Sends a message (or server command) as the player. Does nothing outside a world. */
    void sendChat(String message);

    /** Shows a Shindo notification. */
    void notify(String title, String message);

    /** @return false while in menus; player coordinates are meaningless then. */
    boolean isInWorld();

    String playerName();

    double playerX();

    double playerY();

    double playerZ();

    /** @return the server address, or null in singleplayer and menus. */
    String serverAddress();

    int fps();
}
