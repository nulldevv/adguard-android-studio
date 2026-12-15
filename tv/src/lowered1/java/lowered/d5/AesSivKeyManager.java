package lowered.d5;

/** AesSivKeyManager.java (d5.a) */
public final class AesSivKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.d5.AesSivKeyManager$a.$allocate();
        o1 = api.X4.DeterministicAead.class;
        ((api.d5.AesSivKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.AesSivKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** m(Z)V */
    public static void m(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d5.AesSivKeyManager.$allocate();
        ((api.d5.AesSivKeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesSivKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d5.AesSivKeyManager$b.$allocate();
        o1 = api.k5.AesSivKeyFormat.class;
        ((api.d5.AesSivKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lk5/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.d5.AesSivKeyManager) self).l(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesSivKey.class);
        ((api.d5.AesSivKeyManager) self).n(arg1);
        return;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/v; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesSivKey.b0(arg1, o0);
        return arg1;
    }

    /** n(Lk5/v;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.AesSivKey) arg1).Z();
                    i1 = ((api.d5.AesSivKeyManager) self).k();
                    api.m5.Validators.c(i0, i1);
                    o0 = ((api.k5.AesSivKey) arg1).Y();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
                    i1 = 64;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.security.InvalidKeyException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "invalid key size: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.k5.AesSivKey) arg1).Y();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ". Valid keys must have ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    arg1 = " bytes.";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.security.InvalidKeyException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
