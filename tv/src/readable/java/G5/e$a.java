package G5;

import D5.d;

/** PlaybackResumer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[d.values().length];

        try {
            caseByOrdinal[d.ENDED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[d.PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[d.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
