package com.shindoclient.addon.api.hud;

/** Drawing surface of a HUD element. Position and scale chosen by the player are applied automatically. Colors are 0xAARRGGBB. */
public interface HudCanvas {

    /** Sets the element size, used by the HUD editor for dragging. Call it every frame. */
    void size(int width, int height);

    /** Background that follows the HUD theme selected by the player. */
    void background(float width, float height);

    void rect(float x, float y, float width, float height, int argb);

    void roundedRect(float x, float y, float width, float height, float radius, int argb);

    /** Text in the theme's font color. */
    void text(String text, float x, float y, float size);

    void text(String text, float x, float y, float size, int argb);

    float textWidth(String text, float size);

    /** @return true while the player is in the HUD editor, useful to draw placeholder content. */
    boolean isEditing();
}
