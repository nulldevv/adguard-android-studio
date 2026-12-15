package lowered.g5;

/** HmacKey.java (g5.i$b) */
public final class HmacKey$b {
    /** Lg5/l; */
    public Object a;
    /** Ln5/b; */
    public Object b;
    /** Ljava/lang/Integer; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.g5.HmacKey$b) self).a = o0;
        ((api.g5.HmacKey$b) self).b = o0;
        ((api.g5.HmacKey$b) self).c = o0;
        return;
    }

    /** <init>(Lg5/i$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.g5.HmacKey$b) self).$init();
        return;
    }

    /** a()Lg5/i; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o1 = ((api.g5.HmacKey$b) self).b;
                    if (o1 == null) { block = 13; continue; }
                case 2:
                    i0 = ((api.g5.HmacParameters) o0).d();
                    o1 = ((api.g5.HmacKey$b) self).b;
                    i1 = ((api.n5.SecretBytes) o1).b();
                    if (i0 != i1) { block = 12; continue; }
                case 3:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    i0 = ((api.g5.HmacParameters) o0).g();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.g5.HmacKey$b) self).c;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key without ID requirement with parameters with ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    i0 = ((api.g5.HmacParameters) o0).g();
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.g5.HmacKey$b) self).c;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key with ID requirement with parameters without ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    o5 = ((api.g5.HmacKey$b) self).b();
                    o0 = api.g5.HmacKey.$allocate();
                    o3 = ((api.g5.HmacKey$b) self).a;
                    o4 = ((api.g5.HmacKey$b) self).b;
                    o6 = ((api.g5.HmacKey$b) self).c;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    ((api.g5.HmacKey) o2).$init(o3, o4, o5, o6, o7);
                    return o0;
                case 12:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Key size mismatch";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot build without parameters and/or key material";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Ln5/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    o0 = ((api.g5.HmacParameters) o0).f();
                    o1 = api.g5.HmacParameters$d.e;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = new byte[i2];
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
                case 2:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    o0 = ((api.g5.HmacParameters) o0).f();
                    o1 = api.g5.HmacParameters$d.d;
                    i3 = 5;
                    if (o0 == o1) { block = 8; continue; }
                case 3:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    o0 = ((api.g5.HmacParameters) o0).f();
                    o1 = api.g5.HmacParameters$d.c;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = ((api.g5.HmacKey$b) self).a;
                    o0 = ((api.g5.HmacParameters) o0).f();
                    o1 = api.g5.HmacParameters$d.b;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    i1 = 1;
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i1);
                    o1 = ((api.g5.HmacKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown HmacParameters.Variant: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.g5.HmacKey$b) self).a;
                    o2 = ((api.g5.HmacParameters) o2).f();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i2);
                    o1 = ((api.g5.HmacKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Integer;)Lg5/i$b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.g5.HmacKey$b) self).c = arg1;
        return self;
    }

    /** d(Ln5/b;)Lg5/i$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        ((api.g5.HmacKey$b) self).b = arg1;
        return self;
    }

    /** e(Lg5/l;)Lg5/i$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        ((api.g5.HmacKey$b) self).a = arg1;
        return self;
    }
}
