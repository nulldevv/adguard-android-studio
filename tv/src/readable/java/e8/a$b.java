package e8;

import e8.a$d;

/** CoroutineScheduler.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class a$b {
    private a$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[a$d.values().length];

        try {
            caseByOrdinal[a$d.PARKING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[a$d.BLOCKING.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[a$d.CPU_ACQUIRED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[a$d.DORMANT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[a$d.TERMINATED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
