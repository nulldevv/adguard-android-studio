package lowered.h6;

/** AesSivKeyManager.java (h6.a) */
public final class AesSivKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.h6.AesSivKeyManager$a.$allocate();
        o1 = api.b6.DeterministicAead.class;
        ((api.h6.AesSivKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.AesSivKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** m(Z)V */
    public static void m(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.h6.AesSivKeyManager.$allocate();
        ((api.h6.AesSivKeyManager) o0).$init();
        api.b6.Registry.l(o0, arg1);
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesSivKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.h6.AesSivKeyManager$b.$allocate();
        o1 = api.o6.AesSivKeyFormat.class;
        ((api.h6.AesSivKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lo6/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o6.KeyData$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.h6.AesSivKeyManager) self).l(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesSivKey.class);
        ((api.h6.AesSivKeyManager) self).n(arg1);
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

    /** l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/v; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesSivKey.b0(arg1, o0);
        return arg1;
    }

    /** n(Lo6/v;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.AesSivKey) arg1).Z();
                    i1 = ((api.h6.AesSivKeyManager) self).k();
                    api.q6.Validators.c(i0, i1);
                    o0 = ((api.o6.AesSivKey) arg1).Y();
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
                    arg1 = ((api.o6.AesSivKey) arg1).Y();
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
