package k5;

import com.google.crypto.tink.shaded.protobuf.y$f;

/** AesGcmHkdfStreamingKeyFormat.java */
public class p$a {
    private p$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[y$f.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[y$f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[y$f.NEW_BUILDER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[y$f.BUILD_MESSAGE_INFO.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[y$f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[y$f.GET_PARSER.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[y$f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[y$f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }
    }
}
