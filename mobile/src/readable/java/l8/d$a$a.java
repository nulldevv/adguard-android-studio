package l8;

/** DescriptorRendererImpl.kt */
public final class d$a$a {
    private d$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[l.values().length];

        try {
            caseByOrdinal[l.PRETTY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[l.DEBUG.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[l.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
