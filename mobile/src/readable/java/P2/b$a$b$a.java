package p2;

import q0.a$e;

/** Kind.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$a$b$a {
    private b$a$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[a$e.values().length];

        try {
            caseByOrdinal[a$e.Success.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[a$e.Fail.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[a$e.Final.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
