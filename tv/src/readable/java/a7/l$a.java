package a7;

import u7.l$i$a;

/** ErasedOverridabilityCondition.kt */
public final class l$a {
    private l$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[l$i$a.values().length];

        try {
            caseByOrdinal[l$i$a.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = caseByOrdinal;
    }
}
