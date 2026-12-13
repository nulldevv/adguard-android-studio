package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.C4606R;
import com.google.android.material.color.utilities.Blend;
import com.google.android.material.color.utilities.Contrast;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialColors {
    public static final float ALPHA_DISABLED = 0.38f;
    public static final float ALPHA_DISABLED_LOW = 0.12f;
    public static final float ALPHA_FULL = 1.0f;
    public static final float ALPHA_LOW = 0.32f;
    public static final float ALPHA_MEDIUM = 0.54f;
    private static final int TONE_ACCENT_CONTAINER_DARK = 30;
    private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
    private static final int TONE_ACCENT_DARK = 80;
    private static final int TONE_ACCENT_LIGHT = 40;
    private static final int TONE_ON_ACCENT_CONTAINER_DARK = 90;
    private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
    private static final int TONE_ON_ACCENT_DARK = 20;
    private static final int TONE_ON_ACCENT_LIGHT = 100;

    private MaterialColors() {
    }

    @ColorInt
    public static int compositeARGBWithAlpha(@ColorInt int i9, @IntRange(from = 0, m9175to = 255) int i10) {
        return ColorUtils.setAlphaComponent(i9, (Color.alpha(i9) * i10) / 255);
    }

    @ColorInt
    public static int getColor(@NonNull View view, @AttrRes int i9) {
        return resolveColor(view.getContext(), MaterialAttributes.resolveTypedValueOrThrow(view, i9));
    }

    @ColorInt
    private static int getColorRole(@ColorInt int i9, @IntRange(from = 0, m9175to = 100) int i10) {
        Hct hctFromInt = Hct.fromInt(i9);
        hctFromInt.setTone(i10);
        return hctFromInt.toInt();
    }

    @NonNull
    public static ColorRoles getColorRoles(@NonNull Context context, @ColorInt int i9) {
        return getColorRoles(i9, MaterialAttributes.resolveBoolean(context, C4606R.attr.isLightTheme, true));
    }

    @NonNull
    public static ColorStateList getColorStateList(@NonNull Context context, @AttrRes int i9, @NonNull ColorStateList colorStateList) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(context, i9);
        ColorStateList colorStateListResolveColorStateList = typedValueResolve != null ? resolveColorStateList(context, typedValueResolve) : null;
        return colorStateListResolveColorStateList == null ? colorStateList : colorStateListResolveColorStateList;
    }

    @Nullable
    public static ColorStateList getColorStateListOrNull(@NonNull Context context, @AttrRes int i9) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(context, i9);
        if (typedValueResolve == null) {
            return null;
        }
        int i10 = typedValueResolve.resourceId;
        if (i10 != 0) {
            return ContextCompat.getColorStateList(context, i10);
        }
        int i11 = typedValueResolve.data;
        if (i11 != 0) {
            return ColorStateList.valueOf(i11);
        }
        return null;
    }

    @ColorInt
    public static int harmonize(@ColorInt int i9, @ColorInt int i10) {
        return Blend.harmonize(i9, i10);
    }

    @ColorInt
    public static int harmonizeWithPrimary(@NonNull Context context, @ColorInt int i9) {
        return harmonize(i9, getColor(context, C4606R.attr.colorPrimary, MaterialColors.class.getCanonicalName()));
    }

    public static boolean isColorLight(@ColorInt int i9) {
        return i9 != 0 && ColorUtils.calculateLuminance(i9) > 0.5d;
    }

    @ColorInt
    public static int layer(@NonNull View view, @AttrRes int i9, @AttrRes int i10) {
        return layer(view, i9, i10, 1.0f);
    }

    private static int resolveColor(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i9 = typedValue.resourceId;
        return i9 != 0 ? ContextCompat.getColor(context, i9) : typedValue.data;
    }

    private static ColorStateList resolveColorStateList(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i9 = typedValue.resourceId;
        return i9 != 0 ? ContextCompat.getColorStateList(context, i9) : ColorStateList.valueOf(typedValue.data);
    }

    @ColorInt
    public static int layer(@NonNull View view, @AttrRes int i9, @AttrRes int i10, @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        return layer(getColor(view, i9), getColor(view, i10), f9);
    }

    @ColorInt
    public static int getColor(Context context, @AttrRes int i9, String str) {
        return resolveColor(context, MaterialAttributes.resolveTypedValueOrThrow(context, i9, str));
    }

    @NonNull
    public static ColorRoles getColorRoles(@ColorInt int i9, boolean z9) {
        if (z9) {
            return new ColorRoles(getColorRole(i9, 40), getColorRole(i9, 100), getColorRole(i9, 90), getColorRole(i9, 10));
        }
        return new ColorRoles(getColorRole(i9, 80), getColorRole(i9, 20), getColorRole(i9, 30), getColorRole(i9, 90));
    }

    @ColorInt
    public static int layer(@ColorInt int i9, @ColorInt int i10, @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        return layer(i9, ColorUtils.setAlphaComponent(i10, Math.round(Color.alpha(i10) * f9)));
    }

    @ColorInt
    public static int getColor(@NonNull View view, @AttrRes int i9, @ColorInt int i10) {
        return getColor(view.getContext(), i9, i10);
    }

    @ColorInt
    public static int getColor(@NonNull Context context, @AttrRes int i9, @ColorInt int i10) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(context, i9);
        return typedValueResolve != null ? resolveColor(context, typedValueResolve) : i10;
    }

    @ColorInt
    public static int layer(@ColorInt int i9, @ColorInt int i10) {
        return ColorUtils.compositeColors(i10, i9);
    }
}
