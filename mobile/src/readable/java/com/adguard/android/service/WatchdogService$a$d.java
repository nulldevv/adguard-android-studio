package com.adguard.android.service;

import z1.p;

/** WatchdogService.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class WatchdogService$a$d {
    private WatchdogService$a$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[p.values().length];

        try {
            caseByOrdinal[p.WatchdogEnabled.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[p.WatchdogPeriod.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
