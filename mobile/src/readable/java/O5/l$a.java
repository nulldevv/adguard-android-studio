package O5;

import T5.i$a;

/** MergePathsContent.java */
public class l$a {
    private l$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$a.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[i$a.MERGE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[i$a.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[i$a.SUBTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[i$a.INTERSECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[i$a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
