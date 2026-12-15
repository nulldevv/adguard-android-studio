package com.adguard.android.ui.fragment.https_ca_installation;

import I2.I$e;

/** HttpsInstallCAFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class HttpsInstallCAFragment$f {
    private HttpsInstallCAFragment$f() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[I$e.values().length];

        try {
            caseByOrdinal[I$e.Settings.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[I$e.SecuritySettings.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
