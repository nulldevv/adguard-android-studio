package lowered.q6;

/** q6.z */
public final class z {
    /** Ljava/util/regex/Pattern; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "([0-9a-zA-Z\\-\\.\\_~])+";
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o0, (api.java.lang.Object) o0, (api.java.lang.Object) o0};
        o2 = "^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$";
        o1 = api.java.lang.String.format(o2, o1);
        i2 = 2;
        o1 = api.java.util.regex.Pattern.compile(o1, i2);
        api.q6.z.a = o1;
        o1 = "^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$";
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o0, (api.java.lang.Object) o0, (api.java.lang.Object) o0, (api.java.lang.Object) o0};
        o0 = api.java.lang.String.format(o1, o0);
        o0 = api.java.util.regex.Pattern.compile(o0, i2);
        api.q6.z.b = o0;
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 32;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    arg1 = arg1 * 8;
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o1 = "invalid key size %d; only 128-bit and 256-bit AES keys are supported";
                    oA0 = api.java.lang.String.format(o1, oA0);
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Locale.US;
                    o0 = ((api.java.lang.String) arg2).toLowerCase(o0);
                    i0 = ((api.java.lang.String) o0).startsWith(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.java.lang.String) arg2).substring(iA0);
                    return arg1;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "key URI must start with %s";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(II)V */
    public static void c(int arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 > arg2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA1};
                    oA1 = "key has version %d; only keys with version in range [0..%d] are supported";
                    oA0 = api.java.lang.String.format(oA1, oA0);
                    ((api.java.security.GeneralSecurityException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }
}
