package C4;

import y4.f;

/** AbstractDialogPackager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$c$a {
    private a$c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[f.values().length];

        try {
            caseByOrdinal[f.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[f.FollowParent.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
