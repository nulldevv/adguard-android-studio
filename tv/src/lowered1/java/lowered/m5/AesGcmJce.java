package lowered.m5;

/** AesGcmJce.java (m5.e) */
public final class AesGcmJce {
    /** Lc5/b$b; */
    public static Object b;
    /** LZ4/b; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c5.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.m5.AesGcmJce.b = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.m5.AesGcmJce.b;
                    i0 = ((api.c5.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Z4.InsecureNonceAesGcmJce.$allocate();
                    i1 = 1;
                    ((api.Z4.InsecureNonceAesGcmJce) o0).$init(arg1, i1);
                    ((api.m5.AesGcmJce) self).a = o0;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 12;
        o0 = api.m5.Random.c(i0);
        o1 = ((api.m5.AesGcmJce) self).a;
        arg1 = ((api.Z4.InsecureNonceAesGcmJce) o1).b(o0, arg1, arg2);
        return arg1;
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 12;
        o0 = api.java.util.Arrays.copyOf$5(arg1, i0);
        o1 = ((api.m5.AesGcmJce) self).a;
        arg1 = ((api.Z4.InsecureNonceAesGcmJce) o1).a(o0, arg1, arg2);
        return arg1;
    }
}
