package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.C4606R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes2.dex */
public class ElevationOverlayProvider {
    private static final float FORMULA_MULTIPLIER = 4.5f;
    private static final float FORMULA_OFFSET = 2.0f;
    private static final int OVERLAY_ACCENT_COLOR_ALPHA = (int) Math.round(5.1000000000000005d);
    private final int colorSurface;
    private final float displayDensity;
    private final int elevationOverlayAccentColor;
    private final int elevationOverlayColor;
    private final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(@NonNull Context context) {
        this(MaterialAttributes.resolveBoolean(context, C4606R.attr.elevationOverlayEnabled, false), MaterialColors.getColor(context, C4606R.attr.elevationOverlayColor, 0), MaterialColors.getColor(context, C4606R.attr.elevationOverlayAccentColor, 0), MaterialColors.getColor(context, C4606R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean isThemeSurfaceColor(@ColorInt int i9) {
        return ColorUtils.setAlphaComponent(i9, 255) == this.colorSurface;
    }

    public int calculateOverlayAlpha(float f9) {
        return Math.round(calculateOverlayAlphaFraction(f9) * 255.0f);
    }

    public float calculateOverlayAlphaFraction(float f9) {
        float f10 = this.displayDensity;
        if (f10 <= 0.0f || f9 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f9 / f10)) * FORMULA_MULTIPLIER) + FORMULA_OFFSET) / 100.0f, 1.0f);
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int i9, float f9, @NonNull View view) {
        return compositeOverlay(i9, f9 + getParentAbsoluteElevation(view));
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int i9, float f9, @NonNull View view) {
        return compositeOverlayIfNeeded(i9, f9 + getParentAbsoluteElevation(view));
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f9, @NonNull View view) {
        return compositeOverlayWithThemeSurfaceColorIfNeeded(f9 + getParentAbsoluteElevation(view));
    }

    public float getParentAbsoluteElevation(@NonNull View view) {
        return ViewUtils.getParentAbsoluteElevation(view);
    }

    @ColorInt
    public int getThemeElevationOverlayColor() {
        return this.elevationOverlayColor;
    }

    @ColorInt
    public int getThemeSurfaceColor() {
        return this.colorSurface;
    }

    public boolean isThemeElevationOverlayEnabled() {
        return this.elevationOverlayEnabled;
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int i9, float f9) {
        int i10;
        float fCalculateOverlayAlphaFraction = calculateOverlayAlphaFraction(f9);
        int iAlpha = Color.alpha(i9);
        int iLayer = MaterialColors.layer(ColorUtils.setAlphaComponent(i9, 255), this.elevationOverlayColor, fCalculateOverlayAlphaFraction);
        if (fCalculateOverlayAlphaFraction > 0.0f && (i10 = this.elevationOverlayAccentColor) != 0) {
            iLayer = MaterialColors.layer(iLayer, ColorUtils.setAlphaComponent(i10, OVERLAY_ACCENT_COLOR_ALPHA));
        }
        return ColorUtils.setAlphaComponent(iLayer, iAlpha);
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int i9, float f9) {
        return (this.elevationOverlayEnabled && isThemeSurfaceColor(i9)) ? compositeOverlay(i9, f9) : i9;
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f9) {
        return compositeOverlayIfNeeded(this.colorSurface, f9);
    }

    public ElevationOverlayProvider(boolean z9, @ColorInt int i9, @ColorInt int i10, @ColorInt int i11, float f9) {
        this.elevationOverlayEnabled = z9;
        this.elevationOverlayColor = i9;
        this.elevationOverlayAccentColor = i10;
        this.colorSurface = i11;
        this.displayDensity = f9;
    }
}
