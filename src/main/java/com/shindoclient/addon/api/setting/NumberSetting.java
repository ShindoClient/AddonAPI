package com.shindoclient.addon.api.setting;

public final class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final boolean integer;

    public NumberSetting(String id, String name, double defaultValue, double min, double max, boolean integer) {
        super(id, name, defaultValue);
        this.min = min;
        this.max = max;
        this.integer = integer;
    }

    public int getInt() {
        return get().intValue();
    }

    public double min() {
        return min;
    }

    public double max() {
        return max;
    }

    public boolean isInteger() {
        return integer;
    }
}
