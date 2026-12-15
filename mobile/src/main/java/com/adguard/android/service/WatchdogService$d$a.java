package com.adguard.android.service;

import com.adguard.android.service.WatchdogService$c;

/** WatchdogService.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class WatchdogService$d$a {
    private WatchdogService$d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[WatchdogService$c.values().length];

        try {
            caseByOrdinal[WatchdogService$c.ResetAlarm.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[WatchdogService$c.StopWatch.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[WatchdogService$c.RestoreProtection.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[WatchdogService$c.DoNotRestore.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
