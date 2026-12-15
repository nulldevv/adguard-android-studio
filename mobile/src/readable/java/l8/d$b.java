package l8;

/** DescriptorRendererImpl.kt */
public final class d$b {
    private d$b() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[m.values().length];

        try {
            caseByOrdinal[m.PLAIN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[m.HTML.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[k.values().length];

        try {
            caseByOrdinal[k.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[k.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[k.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        b = caseByOrdinal;
    }
}
