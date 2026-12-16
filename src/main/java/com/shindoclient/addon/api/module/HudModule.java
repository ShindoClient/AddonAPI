package com.shindoclient.addon.api.module;

import com.shindoclient.addon.api.hud.HudCanvas;

/** A module with a draggable, scalable element on screen. */
public abstract class HudModule extends Module {

    protected HudModule(String id, String name, String description) {
        super(id, name, description, Category.HUD);
    }

    /** Called every frame while enabled. Coordinates are relative to the element's top-left corner. */
    public abstract void render(HudCanvas canvas, float partialTicks);
}
