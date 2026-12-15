package s7;

/** FieldSet.java */
public class h$a {
    private h$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[s7.z$b.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[s7.z$b.DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[s7.z$b.FLOAT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[s7.z$b.INT64.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            b[s7.z$b.UINT64.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            b[s7.z$b.INT32.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            b[s7.z$b.FIXED64.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            b[s7.z$b.FIXED32.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            b[s7.z$b.BOOL.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            b[s7.z$b.STRING.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            b[s7.z$b.BYTES.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            b[s7.z$b.UINT32.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            b[s7.z$b.SFIXED32.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            b[s7.z$b.SFIXED64.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            b[s7.z$b.SINT32.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            b[s7.z$b.SINT64.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            b[s7.z$b.GROUP.ordinal()] = 16;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            b[s7.z$b.MESSAGE.ordinal()] = 17;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            b[s7.z$b.ENUM.ordinal()] = 18;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        caseByOrdinal = new int[z$c.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[z$c.INT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError19) {
        }

        try {
            a[z$c.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError20) {
        }

        try {
            a[z$c.FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError21) {
        }

        try {
            a[z$c.DOUBLE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError22) {
        }

        try {
            a[z$c.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError23) {
        }

        try {
            a[z$c.STRING.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError24) {
        }

        try {
            a[z$c.BYTE_STRING.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError25) {
        }

        try {
            a[z$c.ENUM.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError26) {
        }

        try {
            a[z$c.MESSAGE.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError27) {
        }
    }
}
