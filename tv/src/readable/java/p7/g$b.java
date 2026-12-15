package p7;

import o7.a$e$c$c;

/** JvmNameResolverBase.kt */
public final class g$b {
    private g$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[a$e$c$c.values().length];

        try {
            caseByOrdinal[a$e$c$c.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[a$e$c$c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[a$e$c$c.DESC_TO_CLASS_ID.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
