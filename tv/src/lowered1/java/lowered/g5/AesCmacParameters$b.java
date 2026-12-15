package lowered.g5;

/** AesCmacParameters.java (g5.d$b) */
public final class AesCmacParameters$b {
    /** Ljava/lang/Integer; */
    public Object a;
    /** Ljava/lang/Integer; */
    public Object b;
    /** Lg5/d$c; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.g5.AesCmacParameters$b) self).a = o0;
        ((api.g5.AesCmacParameters$b) self).b = o0;
        o0 = api.g5.AesCmacParameters$c.e;
        ((api.g5.AesCmacParameters$b) self).c = o0;
        return;
    }

    /** <init>(Lg5/d$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.g5.AesCmacParameters$b) self).$init();
        return;
    }

    /** a()Lg5/d; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.AesCmacParameters$b) self).a;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.g5.AesCmacParameters$b) self).b;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.g5.AesCmacParameters$b) self).c;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.g5.AesCmacParameters.$allocate();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o2 = ((api.g5.AesCmacParameters$b) self).b;
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o3 = ((api.g5.AesCmacParameters$b) self).c;
                    i4 = 0;
                    o4 = null;
                    ((api.g5.AesCmacParameters) o1).$init(i0, i2, o3, o4);
                    return o1;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "variant not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "tag size not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "key size not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(I)Lg5/d$b; */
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
                    arg1 = arg1 * 8;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o1 = "Invalid key size %d; only 128-bit and 256-bit AES keys are supported";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.g5.AesCmacParameters$b) self).a = oA1;
                    return self;
            }
        }
    }

    /** c(I)Lg5/d$b; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 16;
                    if (i0 < arg1) { block = 3; continue; }
                case 2:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.g5.AesCmacParameters$b) self).b = oA1;
                    return self;
                case 3:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid tag size for AesCmacParameters: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Lg5/d$c;)Lg5/d$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        ((api.g5.AesCmacParameters$b) self).c = arg1;
        return self;
    }
}
