package lowered.c6;

/** AesGcmParameters.java (c6.q$b) */
public final class AesGcmParameters$b {
    /** Ljava/lang/Integer; */
    public Object a;
    /** Ljava/lang/Integer; */
    public Object b;
    /** Ljava/lang/Integer; */
    public Object c;
    /** Lc6/q$c; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.c6.AesGcmParameters$b) self).a = o0;
        ((api.c6.AesGcmParameters$b) self).b = o0;
        ((api.c6.AesGcmParameters$b) self).c = o0;
        o0 = api.c6.AesGcmParameters$c.d;
        ((api.c6.AesGcmParameters$b) self).d = o0;
        return;
    }

    /** <init>(Lc6/q$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.c6.AesGcmParameters$b) self).$init();
        return;
    }

    /** a()Lc6/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c6.AesGcmParameters$b) self).a;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o1 = ((api.c6.AesGcmParameters$b) self).d;
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    o1 = ((api.c6.AesGcmParameters$b) self).b;
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.c6.AesGcmParameters$b) self).c;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.c6.AesGcmParameters.$allocate();
                    i3 = ((api.java.lang.Integer) o0).intValue();
                    o0 = ((api.c6.AesGcmParameters$b) self).b;
                    i4 = ((api.java.lang.Integer) o0).intValue();
                    o0 = ((api.c6.AesGcmParameters$b) self).c;
                    i5 = ((api.java.lang.Integer) o0).intValue();
                    o6 = ((api.c6.AesGcmParameters$b) self).d;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    ((api.c6.AesGcmParameters) o2).$init(i3, i4, i5, o6, o7);
                    return o1;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Tag size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "IV size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Variant is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Key size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(I)Lc6/q$b; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.c6.AesGcmParameters$b) self).b = oA1;
                    return self;
                case 2:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o1 = "Invalid IV size in bytes %d; IV size must be positive";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.security.GeneralSecurityException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(I)Lc6/q$b; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    i0 = 24;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 32;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o1 = "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 5:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.c6.AesGcmParameters$b) self).a = oA1;
                    return self;
            }
        }
    }

    /** d(I)Lc6/q$b; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 13;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 14;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 15;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 16;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o1 = "Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.security.GeneralSecurityException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 7:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.c6.AesGcmParameters$b) self).c = oA1;
                    return self;
            }
        }
    }

    /** e(Lc6/q$c;)Lc6/q$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        ((api.c6.AesGcmParameters$b) self).d = arg1;
        return self;
    }
}
