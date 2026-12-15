package n7;

import l7.o$c$c;

/** NameResolverImpl.kt */
public final class d$a {
    private d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[o$c$c.values().length];

        try {
            caseByOrdinal[o$c$c.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[o$c$c.PACKAGE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[o$c$c.LOCAL.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
