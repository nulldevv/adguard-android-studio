package com.google.android.material.color;

/** ColorRoles.java */
public final class ColorRoles {
    private final int accent;
    private final int accentContainer;
    private final int onAccent;
    private final int onAccentContainer;

    public ColorRoles(int value, int value2, int value3, int value4) {
        this.accent = value;
        this.onAccent = value2;
        this.accentContainer = value3;
        this.onAccentContainer = value4;
    }

    public int getAccent() {
        return this.accent;
    }

    public int getAccentContainer() {
        return this.accentContainer;
    }

    public int getOnAccent() {
        return this.onAccent;
    }

    public int getOnAccentContainer() {
        return this.onAccentContainer;
    }
}
