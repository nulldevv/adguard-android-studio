package s2;

/** UnlockAdvancedFeaturesStoryFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class w$b {
    private w$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[x.values().length];

        try {
            caseByOrdinal[x.Trial.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[x.Buy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
