package lowered.k6;

/** HmacParameters.java (k6.l$b) */
public final class HmacParameters$b {
    /** Ljava/lang/Integer; */
    public Object a;
    /** Ljava/lang/Integer; */
    public Object b;
    /** Lk6/l$c; */
    public Object c;
    /** Lk6/l$d; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.k6.HmacParameters$b) self).a = o0;
        ((api.k6.HmacParameters$b) self).b = o0;
        ((api.k6.HmacParameters$b) self).c = o0;
        o0 = api.k6.HmacParameters$d.e;
        ((api.k6.HmacParameters$b) self).d = o0;
        return;
    }

    /** <init>(Lk6/l$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k6.HmacParameters$b) self).$init();
        return;
    }

    /** f(ILk6/l$c;)V */
    public static void f(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10;
                    if (arg1 < i0) { block = 22; continue; }
                case 1:
                    o0 = api.k6.HmacParameters$c.b;
                    if (arg2 != o0) { block = 5; continue; }
                case 2:
                    iA1 = 20;
                    if (arg1 > iA1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; can be at most 20 bytes for SHA1";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
                case 5:
                    o0 = api.k6.HmacParameters$c.c;
                    if (arg2 != o0) { block = 9; continue; }
                case 6:
                    iA1 = 28;
                    if (arg1 > iA1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; can be at most 28 bytes for SHA224";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
                case 9:
                    o0 = api.k6.HmacParameters$c.d;
                    if (arg2 != o0) { block = 13; continue; }
                case 10:
                    iA1 = 32;
                    if (arg1 > iA1) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; can be at most 32 bytes for SHA256";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
                case 13:
                    o0 = api.k6.HmacParameters$c.e;
                    if (arg2 != o0) { block = 17; continue; }
                case 14:
                    iA1 = 48;
                    if (arg1 > iA1) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; can be at most 48 bytes for SHA384";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
                case 17:
                    o0 = api.k6.HmacParameters$c.f;
                    if (arg2 != o0) { block = 21; continue; }
                case 18:
                    iA1 = 64;
                    if (arg1 > iA1) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; can be at most 64 bytes for SHA512";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
                case 21:
                    oA0 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "unknown hash type; must be SHA256, SHA384 or SHA512";
                    ((api.java.security.GeneralSecurityException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 22:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                    o0 = "Invalid tag size in bytes %d; must be at least 10 bytes";
                    oA0 = api.java.lang.String.format(o0, oA0);
                    ((api.java.security.GeneralSecurityException) arg2).$init(oA0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a()Lk6/l; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k6.HmacParameters$b) self).a;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o1 = ((api.k6.HmacParameters$b) self).b;
                    if (o1 == null) { block = 9; continue; }
                case 2:
                    o1 = ((api.k6.HmacParameters$b) self).c;
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.k6.HmacParameters$b) self).d;
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i1 = 16;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.k6.HmacParameters$b) self).b;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.k6.HmacParameters$b) self).c;
                    api.k6.HmacParameters$b.f(i0, o1);
                    o0 = api.k6.HmacParameters.$allocate();
                    o1 = ((api.k6.HmacParameters$b) self).a;
                    i3 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.k6.HmacParameters$b) self).b;
                    i4 = ((api.java.lang.Integer) o1).intValue();
                    o5 = ((api.k6.HmacParameters$b) self).d;
                    o6 = ((api.k6.HmacParameters$b) self).c;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    ((api.k6.HmacParameters) o2).$init(i3, i4, o5, o6, o7);
                    return o0;
                case 6:
                    o0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    o1 = ((api.k6.HmacParameters$b) self).a;
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Invalid key size in bytes %d; must be at least 16 bytes";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "variant is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "hash type is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "tag size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "key size is not set";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Lk6/l$c;)Lk6/l$b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        ((api.k6.HmacParameters$b) self).c = arg1;
        return self;
    }

    /** c(I)Lk6/l$b; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.k6.HmacParameters$b) self).a = oA1;
        return self;
    }

    /** d(I)Lk6/l$b; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.k6.HmacParameters$b) self).b = oA1;
        return self;
    }

    /** e(Lk6/l$d;)Lk6/l$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        ((api.k6.HmacParameters$b) self).d = arg1;
        return self;
    }
}
