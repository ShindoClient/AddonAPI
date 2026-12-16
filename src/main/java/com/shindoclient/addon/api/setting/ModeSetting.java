package com.shindoclient.addon.api.setting;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ModeSetting extends Setting<String> {
    private final List<String> modes;

    public ModeSetting(String id, String name, String[] modes) {
        super(id, name, modes[0]);
        this.modes = Collections.unmodifiableList(Arrays.asList(modes.clone()));
    }

    public List<String> modes() {
        return modes;
    }

    public boolean is(String mode) {
        return get().equals(mode);
    }
}
