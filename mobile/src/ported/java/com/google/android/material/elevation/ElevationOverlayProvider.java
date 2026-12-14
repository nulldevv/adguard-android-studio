package com.google.android.material.elevation;

/** ElevationOverlayProvider.java */
public class ElevationOverlayProvider {
    private static final float FORMULA_MULTIPLIER = 4.5f;
    private static final float FORMULA_OFFSET = 2.0f;
    private static final int OVERLAY_ACCENT_COLOR_ALPHA;
    private final int colorSurface;
    private final float displayDensity;
    private final int elevationOverlayAccentColor;
    private final int elevationOverlayColor;
    private final boolean elevationOverlayEnabled;

    static {
        long value = Math.round(5.1000000000000005d);
        int value2 = (int) value;
        OVERLAY_ACCENT_COLOR_ALPHA = value2;
    }

    public ElevationOverlayProvider(android.content.Context context) {
        this(com.google.android.material.resources.MaterialAttributes.resolveBoolean(context, com.google.android.material.R.attr.elevationOverlayEnabled, false), com.google.android.material.color.MaterialColors.getColor(context, com.google.android.material.R.attr.elevationOverlayColor, 0), com.google.android.material.color.MaterialColors.getColor(context, com.google.android.material.R.attr.elevationOverlayAccentColor, 0), com.google.android.material.color.MaterialColors.getColor(context, com.google.android.material.R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public ElevationOverlayProvider(boolean flag, int value, int value2, int value3, float value4) {
        this.elevationOverlayEnabled = flag;
        this.elevationOverlayColor = value;
        this.elevationOverlayAccentColor = value2;
        this.colorSurface = value3;
        this.displayDensity = value4;
    }

    private boolean isThemeSurfaceColor(int value) {
        int value2 = androidx.core.graphics.ColorUtils.setAlphaComponent(value, 255);
        int value3 = this.colorSurface;
        if (value2 != value3) {
            return false;
        }
        return true;
    }

    public int calculateOverlayAlpha(float value) {
        float value2 = this.calculateOverlayAlphaFraction(value);
        float value3 = (value2 * 255.0f);
        return Math.round(value3);
    }

    public float calculateOverlayAlphaFraction(float value) {
        float value2 = this.displayDensity;
        int value3 = (value2 == 0.0f ? 0 : value2 < 0.0f ? -1 : 1);
        if (value3 <= 0) {
            return 0.0f;
        }
        int value4 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
        if (value4 > 0) {
            float value5 = (value / value2);
            double value6 = (double) value5;
            double value7 = Math.log1p(value6);
            float value8 = (float) value7;
            float value9 = (value8 * 4.5f);
            float value10 = (value9 + 2.0f);
            float value11 = (value10 / 100.0f);
            return Math.min(value11, 1.0f);
        }
        return 0.0f;
    }

    public int compositeOverlay(int value, float value2) {
        float value3 = this.calculateOverlayAlphaFraction(value2);
        int value4 = android.graphics.Color.alpha(value);
        int value5 = androidx.core.graphics.ColorUtils.setAlphaComponent(value, 255);
        int value6 = this.elevationOverlayColor;
        int value7 = com.google.android.material.color.MaterialColors.layer(value5, value6, value3);
        int value8 = (value3 == 0.0f ? 0 : value3 > 0.0f ? 1 : -1);
        if (value8 <= 0) {
            return androidx.core.graphics.ColorUtils.setAlphaComponent(value7, value4);
        }
        int value9 = this.elevationOverlayAccentColor;
        if (value9 == 0) {
            return androidx.core.graphics.ColorUtils.setAlphaComponent(value7, value4);
        }
        int value10 = com.google.android.material.elevation.ElevationOverlayProvider.OVERLAY_ACCENT_COLOR_ALPHA;
        int value11 = androidx.core.graphics.ColorUtils.setAlphaComponent(value9, value10);
        int value12 = com.google.android.material.color.MaterialColors.layer(value7, value11);
        return androidx.core.graphics.ColorUtils.setAlphaComponent(value12, value4);
    }

    public int compositeOverlay(int value, float value2, android.view.View view) {
        float value3 = this.getParentAbsoluteElevation(view);
        float value4 = (value2 + value3);
        return this.compositeOverlay(value, value4);
    }

    public int compositeOverlayIfNeeded(int value, float value2) {
        boolean flag = this.elevationOverlayEnabled;
        if (!flag) {
            return value;
        }
        boolean flag2 = this.isThemeSurfaceColor(value);
        if (!flag2) {
            return value;
        }
        return this.compositeOverlay(value, value2);
    }

    public int compositeOverlayIfNeeded(int value, float value2, android.view.View view) {
        float value3 = this.getParentAbsoluteElevation(view);
        float value4 = (value2 + value3);
        return this.compositeOverlayIfNeeded(value, value4);
    }

    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float value) {
        int value2 = this.colorSurface;
        return this.compositeOverlayIfNeeded(value2, value);
    }

    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float value, android.view.View view) {
        float value2 = this.getParentAbsoluteElevation(view);
        float value3 = (value + value2);
        return this.compositeOverlayWithThemeSurfaceColorIfNeeded(value3);
    }

    public float getParentAbsoluteElevation(android.view.View view) {
        return com.google.android.material.internal.ViewUtils.getParentAbsoluteElevation(view);
    }

    public int getThemeElevationOverlayColor() {
        return this.elevationOverlayColor;
    }

    public int getThemeSurfaceColor() {
        return this.colorSurface;
    }

    public boolean isThemeElevationOverlayEnabled() {
        return this.elevationOverlayEnabled;
    }
}
