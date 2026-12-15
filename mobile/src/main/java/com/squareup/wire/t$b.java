package com.squareup.wire;

/** ProtoReader.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class t$b {
    private t$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[d.values().length];

        try {
            caseByOrdinal[d.LENGTH_DELIMITED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[d.FIXED32.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[d.FIXED64.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[d.VARINT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
