package com.adguard.android.ui.fragment.protection.tracking_protection;

import com.adguard.android.management.filtering.ClientHelloSplitStrategy;

/** TrackingProtectionClientHelloFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TrackingProtectionClientHelloFragment$g$a$c {
    private TrackingProtectionClientHelloFragment$g$a$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[ClientHelloSplitStrategy.values().length];

        try {
            caseByOrdinal[ClientHelloSplitStrategy.TcpFixed.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.Fixed.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniStart.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniEnd.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniMiddle.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniRandom.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
    }
}
