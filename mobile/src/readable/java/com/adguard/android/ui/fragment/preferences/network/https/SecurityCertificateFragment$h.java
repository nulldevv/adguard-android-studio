package com.adguard.android.ui.fragment.preferences.network.https;

import J.p;

/** SecurityCertificateFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class SecurityCertificateFragment$h {
    private SecurityCertificateFragment$h() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[p.values().length];

        try {
            caseByOrdinal[p.Unknown.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[p.Modern.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[p.Legacy.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
