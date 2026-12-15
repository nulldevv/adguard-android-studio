package E7;

import R6.b$a;
import l7.x;

/** ProtoEnumFlagsUtils.kt */
public final class C$a {
    private C$a() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[l7.j.values().length];

        try {
            caseByOrdinal[l7.j.DECLARATION.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[l7.j.FAKE_OVERRIDE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[l7.j.DELEGATION.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[l7.j.SYNTHESIZED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[b$a.values().length];

        try {
            caseByOrdinal[b$a.DECLARATION.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[b$a.FAKE_OVERRIDE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[b$a.DELEGATION.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[b$a.SYNTHESIZED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[x.values().length];

        try {
            caseByOrdinal[x.INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[x.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[x.PRIVATE_TO_THIS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[x.PROTECTED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[x.PUBLIC.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[x.LOCAL.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        c = caseByOrdinal;
    }
}
