package m6;

/** LazyJVM.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class i$a {
    private i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[k.values().length];

        try {
            caseByOrdinal[k.SYNCHRONIZED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[k.PUBLICATION.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[k.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
