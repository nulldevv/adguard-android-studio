package lowered.q6;

/** PrfMac.java (q6.s) */
public final class PrfMac {
    /** Ln6/a; */
    public Object a;
    public int b;

    /** <init>(Ln6/a;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.q6.PrfMac) self).a = arg1;
                    ((api.q6.PrfMac) self).b = arg2;
                    i0 = 10;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                    ((api.n6.Prf) arg1).a(o0, arg2);
                    return;
                case 2:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA2 = "tag size too small, need at least 10 bytes";
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([B[B)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.q6.PrfMac) self).b(arg2);
                    iA1 = api.q6.Bytes.b(arg2, arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "invalid MAC";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)[B */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.q6.PrfMac) self).a;
        i1 = ((api.q6.PrfMac) self).b;
        arg1 = ((api.n6.Prf) o0).a(arg1, i1);
        return arg1;
    }
}
