package com.shindoclient.addon.api;

import com.shindoclient.addon.api.event.EventBus;
import com.shindoclient.addon.api.module.Module;

import java.io.File;
import java.util.function.Consumer;

/** Everything an addon can reach. One instance per addon. */
public interface AddonContext {

    String addonId();

    AddonLogger logger();

    ShindoGame game();

    /** Private folder of this addon, created on first access. */
    File dataDir();

    /** Listeners registered here are always active, regardless of any module state. */
    EventBus events();

    /** Adds a module to the Addons page. Module ids must be unique within the addon. */
    void register(Module module);

    /** Registers a chat command: typing ".name a b" calls the handler with ["a", "b"]. */
    void registerCommand(String name, Consumer<String[]> handler);
}
