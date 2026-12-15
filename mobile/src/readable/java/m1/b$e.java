package m1;

import T0.i$d;

/** WidgetManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$e {
    private b$e() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[i$d.values().length];

        try {
            caseByOrdinal[i$d.Stopped.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$d.Starting.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i$d.Started.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i$d.Restarting.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i$d.Paused.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[m1.a.values().length];

        try {
            caseByOrdinal[m1.a.Started.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[m1.a.Stopped.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[m1.a.Paused.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        b = caseByOrdinal;
    }
}
