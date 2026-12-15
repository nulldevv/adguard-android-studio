package S7;

import m8.l$i$a;

/** ErasedOverridabilityCondition.kt */
public final class l$a {
    private l$a() {}

    public static final int[] a;

    static {
        int[] indices = new int[l$i$a.values().length];

        try {
            indices[l$i$a.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        a = indices;
    }
}
