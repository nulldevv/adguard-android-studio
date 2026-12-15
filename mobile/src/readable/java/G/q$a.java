package g;

import z5.c;

/** TupleDoubleDataUnitExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class q$a {
    private q$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[A5.e.values().length];

        try {
            caseByOrdinal[A5.e.Units.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[A5.e.Thousands.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[A5.e.TenThousands.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[A5.e.HundredThousands.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[A5.e.Millions.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[A5.e.TenMillions.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[A5.e.HundredMillions.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[A5.e.Billions.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[c.values().length];

        try {
            caseByOrdinal[c.Bytes.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[c.Kilobytes.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[c.Megabytes.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[c.Gigabytes.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[c.Terabytes.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[c.Petabytes.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        b = caseByOrdinal;
    }
}
