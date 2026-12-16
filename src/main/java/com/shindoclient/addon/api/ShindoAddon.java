package com.shindoclient.addon.api;

/** Entry point of an addon. The class named in shindo.addon.json must extend this and have a public no-arg constructor. */
public abstract class ShindoAddon {

    /** Called once during client startup. Register modules, commands and global listeners here. */
    public abstract void onLoad(AddonContext context);

    /** Called once when the game is closing. */
    public void onShutdown() {
    }
}
