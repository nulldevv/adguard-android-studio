package lowered.Y4;

/** AesGcmKey.java (Y4.o$b) */
public final class AesGcmKey$b {
    /** LY4/q; */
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
        ((api.Y4.AesGcmKey$b) self).a = o0;
        ((api.Y4.AesGcmKey$b) self).b = o0;
        ((api.Y4.AesGcmKey$b) self).c = o0;
        return;
    }

    /** <init>(LY4/o$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.Y4.AesGcmKey$b) self).$init();
        return;
    }

    /** a()LY4/o; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o1 = ((api.Y4.AesGcmKey$b) self).b;
                    if (o1 == null) { block = 13; continue; }
                case 2:
                    i0 = ((api.Y4.AesGcmParameters) o0).c();
                    o1 = ((api.Y4.AesGcmKey$b) self).b;
                    i1 = ((api.n5.SecretBytes) o1).b();
                    if (i0 != i1) { block = 12; continue; }
                case 3:
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    i0 = ((api.Y4.AesGcmParameters) o0).f();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.Y4.AesGcmKey$b) self).c;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key without ID requirement with parameters with ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    i0 = ((api.Y4.AesGcmParameters) o0).f();
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.Y4.AesGcmKey$b) self).c;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Cannot create key with ID requirement with parameters without ID requirement";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    o5 = ((api.Y4.AesGcmKey$b) self).b();
                    o0 = api.Y4.AesGcmKey.$allocate();
                    o3 = ((api.Y4.AesGcmKey$b) self).a;
                    o4 = ((api.Y4.AesGcmKey$b) self).b;
                    o6 = ((api.Y4.AesGcmKey$b) self).c;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    ((api.Y4.AesGcmKey) o2).$init(o3, o4, o5, o6, o7);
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
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    o0 = ((api.Y4.AesGcmParameters) o0).e();
                    o1 = api.Y4.AesGcmParameters$c.d;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = new byte[i2];
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
                case 2:
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    o0 = ((api.Y4.AesGcmParameters) o0).e();
                    o1 = api.Y4.AesGcmParameters$c.c;
                    i3 = 5;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i2);
                    o1 = ((api.Y4.AesGcmKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
                case 4:
                    o0 = ((api.Y4.AesGcmKey$b) self).a;
                    o0 = ((api.Y4.AesGcmParameters) o0).e();
                    o1 = api.Y4.AesGcmParameters$c.b;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = api.java.nio.ByteBuffer.allocate(i3);
                    i1 = 1;
                    o0 = ((api.java.nio.ByteBuffer) o0).put(i1);
                    o1 = ((api.Y4.AesGcmKey$b) self).c;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
                    o0 = ((api.java.nio.ByteBuffer) o0).array();
                    o0 = api.n5.Bytes.a(o0);
                    return o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown AesGcmParameters.Variant: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.Y4.AesGcmKey$b) self).a;
                    o2 = ((api.Y4.AesGcmParameters) o2).e();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(Ljava/lang/Integer;)LY4/o$b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.Y4.AesGcmKey$b) self).c = arg1;
        return self;
    }

    /** d(Ln5/b;)LY4/o$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        ((api.Y4.AesGcmKey$b) self).b = arg1;
        return self;
    }

    /** e(LY4/q;)LY4/o$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        ((api.Y4.AesGcmKey$b) self).a = arg1;
        return self;
    }
}
