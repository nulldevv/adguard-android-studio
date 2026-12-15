package lowered.c6;

/** AesGcmSivParameters.java (c6.v$b) */
public final class AesGcmSivParameters$b {
    /** Ljava/lang/Integer; */
    public Object a;
    /** Lc6/v$c; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.c6.AesGcmSivParameters$b) self).a = o0;
        o0 = api.c6.AesGcmSivParameters$c.d;
        ((api.c6.AesGcmSivParameters$b) self).b = o0;
        return;
    }

    /** <init>(Lc6/v$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.c6.AesGcmSivParameters$b) self).$init();
        return;
    }

    /** a()Lc6/v; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c6.AesGcmSivParameters$b) self).a;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.c6.AesGcmSivParameters$b) self).b;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = api.c6.AesGcmSivParameters.$allocate();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o2 = ((api.c6.AesGcmSivParameters$b) self).b;
                    i3 = 0;
                    o3 = null;
                    ((api.c6.AesGcmSivParameters) o1).$init(i0, o2, o3);
                    return o1;
                case 3:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Variant is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Key size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(I)Lc6/v$b; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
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
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o1 = "Invalid key size %d; only 16-byte and 32-byte AES keys are supported";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.c6.AesGcmSivParameters$b) self).a = oA1;
                    return self;
            }
        }
    }

    /** c(Lc6/v$c;)Lc6/v$b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.c6.AesGcmSivParameters$b) self).b = arg1;
        return self;
    }
}
