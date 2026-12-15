package lowered.k6;

/** AesCmacKey.java (k6.a$b) */
public final class AesCmacKey$b {
    /** Lk6/d; */
    public Object a;
    /** Lr6/b; */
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
        ((api.k6.AesCmacKey$b) self).a = o0;
        ((api.k6.AesCmacKey$b) self).b = o0;
        ((api.k6.AesCmacKey$b) self).c = o0;
        return;
    }

    /** <init>(Lk6/a$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k6.AesCmacKey$b) self).$init();
        return;
    }

    /** a()Lk6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o1 = ((api.k6.AesCmacKey$b) self).b;
                    if (o1 == null) { block = 13; continue; }
                case 2:
                    i0 = ((api.k6.AesCmacParameters) o0).c();
                    o1 = ((api.k6.AesCmacKey$b) self).b;
                    i1 = ((api.r6.SecretBytes) o1).b();
                    if (i0 != i1) { block = 12; continue; }
                case 3:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    i0 = ((api.k6.AesCmacParameters) o0).f();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.k6.AesCmacKey$b) self).c;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key without ID requirement with parameters with ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    i0 = ((api.k6.AesCmacParameters) o0).f();
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.k6.AesCmacKey$b) self).c;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key with ID requirement with parameters without ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    o5 = ((api.k6.AesCmacKey$b) self).b();
                    o0 = api.k6.AesCmacKey.$allocate();
                    o3 = ((api.k6.AesCmacKey$b) self).a;
                    o4 = ((api.k6.AesCmacKey$b) self).b;
                    o6 = ((api.k6.AesCmacKey$b) self).c;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    ((api.k6.AesCmacKey) o2).$init(o3, o4, o5, o6, o7);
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

    /** b()Lr6/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    o0 = ((api.k6.AesCmacParameters) o0).e();
                    o1 = api.k6.AesCmacParameters$c.e;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = new byte[i2];
                    o0 = api.r6.Bytes.a(o0);
                    return o0;
                case 2:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    o0 = ((api.k6.AesCmacParameters) o0).e();
                    o1 = api.k6.AesCmacParameters$c.d;
                    i3 = 5;
                    if (o0 == o1) { block = 8; continue; }
                case 3:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    o0 = ((api.k6.AesCmacParameters) o0).e();
                    o1 = api.k6.AesCmacParameters$c.c;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = ((api.k6.AesCmacKey$b) self).a;
                    o0 = ((api.k6.AesCmacParameters) o0).e();
                    o1 = api.k6.AesCmacParameters$c.b;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    i1 = 1;
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i1);
                    o1 = ((api.k6.AesCmacKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.r6.Bytes.a(o0);
                    return o0;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown AesCmacParametersParameters.Variant: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.k6.AesCmacKey$b) self).a;
                    o2 = ((api.k6.AesCmacParameters) o2).e();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i2);
                    o1 = ((api.k6.AesCmacKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.r6.Bytes.a(o0);
                    return o0;
            }
        }
    }

    /** c(Lr6/b;)Lk6/a$b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.k6.AesCmacKey$b) self).b = arg1;
        return self;
    }

    /** d(Ljava/lang/Integer;)Lk6/a$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        ((api.k6.AesCmacKey$b) self).c = arg1;
        return self;
    }

    /** e(Lk6/d;)Lk6/a$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        ((api.k6.AesCmacKey$b) self).a = arg1;
        return self;
    }
}
