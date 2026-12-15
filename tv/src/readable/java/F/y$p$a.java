package F;

import N0.i$d;

/** FirewallManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class y$p$a {
    private y$p$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$d.values().length];

        try {
            caseByOrdinal[i$d.Restarting.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$d.Stopped.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i$d.Paused.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i$d.Started.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i$d.Starting.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
