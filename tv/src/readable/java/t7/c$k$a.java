package t7;

import R6.f;

/** DescriptorRenderer.kt */
public final class c$k$a {
    private c$k$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[f.values().length];

        try {
            caseByOrdinal[f.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[f.INTERFACE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[f.ENUM_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[f.OBJECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[f.ANNOTATION_CLASS.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[f.ENUM_ENTRY.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        a = caseByOrdinal;
    }
}
