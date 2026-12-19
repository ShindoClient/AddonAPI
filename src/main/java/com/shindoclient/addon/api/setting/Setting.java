package com.shindoclient.addon.api.setting;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * A value editable in the Addons page and saved in the player's profiles.
 * Before the client binds it (that is, inside the module constructor) it holds the default value.
 */
public abstract class Setting<T> {
    private final String id;
    private final String name;
    private final T defaultValue;
    private Supplier<T> getter;
    private Consumer<T> setter;
    private T unbound;

    Setting(String id, String name, T defaultValue) {
        this.id = id;
        this.name = name;
        this.defaultValue = defaultValue;
        this.unbound = defaultValue;
    }

    public T get() {
        return getter == null ? unbound : getter.get();
    }

    public void set(T value) {
        if (setter == null) {
            unbound = value;
        } else {
            setter.accept(value);
        }
    }

    public final String id() {
        return id;
    }

    public final String name() {
        return name;
    }

    public final T defaultValue() {
        return defaultValue;
    }

    /** Host only: connects this setting to the client's storage. */
    public final void hostBind(Supplier<T> getter, Consumer<T> setter) {
        this.getter = getter;
        this.setter = setter;
    }
}
