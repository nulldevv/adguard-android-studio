package com.adguard.android.ui.fragment.low_level;

import com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class LowLevelPreferencesBlockingModeDetailsFragment$a$a$b {
    private LowLevelPreferencesBlockingModeDetailsFragment$a$a$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[BlockingMode.values().length];

        try {
            caseByOrdinal[BlockingMode.ADDRESS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[BlockingMode.UNSPECIFIED_ADDRESS.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
