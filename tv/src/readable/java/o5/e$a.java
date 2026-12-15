package o5;

/** MultiFormatWriter.java */
public class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[o5.a.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[o5.a.EAN_8.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[o5.a.UPC_E.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[o5.a.EAN_13.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[o5.a.UPC_A.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[o5.a.QR_CODE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[o5.a.CODE_39.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[o5.a.CODE_93.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[o5.a.CODE_128.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[o5.a.ITF.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            a[o5.a.PDF_417.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            a[o5.a.CODABAR.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            a[o5.a.DATA_MATRIX.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            a[o5.a.AZTEC.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }
    }
}
