package com.adguard.android.management.filtering;

import com.adguard.corelibs.proxy.SplitStrategy;

/** ClientHelloSplitStrategy.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class ClientHelloSplitStrategy$Companion$b {
    private ClientHelloSplitStrategy$Companion$b() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[SplitStrategy.values().length];

        try {
            caseByOrdinal[SplitStrategy.TCP_FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[SplitStrategy.FIXED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[SplitStrategy.SNI_START.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[SplitStrategy.SNI_END.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[SplitStrategy.SNI_MIDDLE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[SplitStrategy.SNI_RANDOM.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[ClientHelloSplitStrategy.values().length];

        try {
            caseByOrdinal[ClientHelloSplitStrategy.TcpFixed.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.Fixed.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniStart.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniEnd.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniMiddle.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[ClientHelloSplitStrategy.SniRandom.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        b = caseByOrdinal;
    }
}
