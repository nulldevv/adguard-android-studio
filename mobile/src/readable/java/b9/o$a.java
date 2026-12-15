package b9;

/** LinkReferenceDefinitionParser.java */
public class o$a {
    private o$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[o$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[o$b.PARAGRAPH.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[o$b.START_DEFINITION.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[o$b.LABEL.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[o$b.DESTINATION.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[o$b.START_TITLE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[o$b.TITLE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
