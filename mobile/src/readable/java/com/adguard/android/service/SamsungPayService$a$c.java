package com.adguard.android.service;

import T0.i$d;

/** SamsungPayService.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class SamsungPayService$a$c {
    private SamsungPayService$a$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$d.values().length];

        try {
            caseByOrdinal[i$d.Started.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$d.Restarting.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i$d.Stopped.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i$d.Paused.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i$d.Starting.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
