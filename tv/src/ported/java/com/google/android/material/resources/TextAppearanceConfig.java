package com.google.android.material.resources;

/** TextAppearanceConfig.java */
public class TextAppearanceConfig {
    private static boolean shouldLoadFontSynchronously;

    public TextAppearanceConfig() {}

    public static void setShouldLoadFontSynchronously(boolean flag) {
        com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously = flag;
    }

    public static boolean shouldLoadFontSynchronously() {
        return com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously;
    }
}
