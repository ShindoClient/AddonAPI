package com.shindoclient.addon.api.module;

import com.shindoclient.addon.api.event.EventBus;
import com.shindoclient.addon.api.setting.BooleanSetting;
import com.shindoclient.addon.api.setting.ColorSetting;
import com.shindoclient.addon.api.setting.KeybindSetting;
import com.shindoclient.addon.api.setting.ModeSetting;
import com.shindoclient.addon.api.setting.NumberSetting;
import com.shindoclient.addon.api.setting.Setting;
import com.shindoclient.addon.api.setting.TextSetting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;

/**
 * A toggleable feature shown in the Addons page of the mod menu.
 * Declare settings and listeners in the constructor. Listeners only fire while the module is enabled.
 */
public abstract class Module {

    private static final Pattern ID = Pattern.compile("[a-z0-9_-]+");

    private final String id;
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();
    private final EventBus events = new EventBus();
    private boolean enabled;

    protected Module(String id, String name, String description, Category category) {
        this.id = requireId(id);
        this.name = name;
        this.description = description;
        this.category = category;
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    public final EventBus events() {
        return events;
    }

    public final boolean isEnabled() {
        return enabled;
    }

    protected final BooleanSetting booleanSetting(String id, String name, boolean defaultValue) {
        return add(new BooleanSetting(requireId(id), name, defaultValue));
    }

    protected final NumberSetting numberSetting(String id, String name, double defaultValue, double min, double max) {
        return add(new NumberSetting(requireId(id), name, defaultValue, min, max, false));
    }

    protected final NumberSetting integerSetting(String id, String name, int defaultValue, int min, int max) {
        return add(new NumberSetting(requireId(id), name, defaultValue, min, max, true));
    }

    /** The first mode is the default. */
    protected final ModeSetting modeSetting(String id, String name, String... modes) {
        if (modes.length == 0 || new LinkedHashSet<>(java.util.Arrays.asList(modes)).size() != modes.length) {
            throw new IllegalArgumentException("A mode setting needs at least one mode and no duplicates");
        }
        return add(new ModeSetting(requireId(id), name, modes));
    }

    /** @param defaultKey LWJGL 2 key code, 0 for none. */
    protected final KeybindSetting keybindSetting(String id, String name, int defaultKey) {
        return add(new KeybindSetting(requireId(id), name, defaultKey));
    }

    protected final TextSetting textSetting(String id, String name, String defaultValue) {
        return add(new TextSetting(requireId(id), name, defaultValue));
    }

    /** @param defaultArgb color as 0xAARRGGBB. */
    protected final ColorSetting colorSetting(String id, String name, int defaultArgb) {
        return add(new ColorSetting(requireId(id), name, defaultArgb));
    }

    private <T extends Setting<?>> T add(T setting) {
        for (Setting<?> other : settings) {
            if (other.id().equals(setting.id())) {
                throw new IllegalArgumentException("Duplicate setting id: " + setting.id());
            }
        }
        settings.add(setting);
        return setting;
    }

    private static String requireId(String id) {
        if (id == null || !ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Invalid id '" + id + "', allowed: a-z 0-9 _ -");
        }
        return id;
    }

    public final String id() {
        return id;
    }

    public final String name() {
        return name;
    }

    public final String description() {
        return description;
    }

    public final Category category() {
        return category;
    }

    public final List<Setting<?>> settings() {
        return Collections.unmodifiableList(settings);
    }

    /** Host only: addons must not call this, the client owns the toggle state. */
    public final void hostSetEnabled(boolean value) {
        if (enabled == value) {
            return;
        }
        enabled = value;
        if (value) {
            onEnable();
        } else {
            onDisable();
        }
    }
}
