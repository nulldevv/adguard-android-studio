package A8;

/** TypeSubstitutor.java */
public class q0$b {
    private q0$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[q0$d.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[q0$d.OUT_IN_IN_POSITION.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[q0$d.IN_IN_OUT_POSITION.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[q0$d.NO_CONFLICT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
