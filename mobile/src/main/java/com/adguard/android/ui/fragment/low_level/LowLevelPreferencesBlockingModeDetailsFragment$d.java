package com.adguard.android.ui.fragment.low_level;

import com.adguard.android.ui.preferences.catalog.BlockingModeType;
import com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class LowLevelPreferencesBlockingModeDetailsFragment$d {
    private LowLevelPreferencesBlockingModeDetailsFragment$d() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[BlockingModeType.values().length];

        try {
            caseByOrdinal[BlockingModeType.AdBlockRules.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[BlockingModeType.HostsRules.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[BlockingMode.values().length];

        try {
            caseByOrdinal[BlockingMode.REFUSED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[BlockingMode.NXDOMAIN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[BlockingMode.UNSPECIFIED_ADDRESS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[BlockingMode.ADDRESS.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        b = caseByOrdinal;
    }
}
