package b8;

import A8.x0;

/** TypeMappingMode.kt */
public final class D$b {
    private D$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[x0.values().length];

        try {
            caseByOrdinal[x0.IN_VARIANCE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[x0.INVARIANT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
