package com.adguard.android.ui.fragment.preferences.network;

import com.adguard.android.storage.RoutingMode;

/** RoutingModeFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class RoutingModeFragment$c$a$b {
    private RoutingModeFragment$c$a$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[RoutingMode.values().length];

        try {
            caseByOrdinal[RoutingMode.LocalVpn.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[RoutingMode.AutoProxy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[RoutingMode.ManualProxy.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
