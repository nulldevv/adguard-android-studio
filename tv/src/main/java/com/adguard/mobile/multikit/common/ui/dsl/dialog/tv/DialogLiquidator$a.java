package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

import androidx.lifecycle.Lifecycle$Event;

/** DialogLiquidator.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class DialogLiquidator$a {
    private DialogLiquidator$a() {}

    public static final int[] a;

    static {
        int[] indices = new int[Lifecycle$Event.values().length];

        try {
            indices[Lifecycle$Event.ON_DESTROY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
