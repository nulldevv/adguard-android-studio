package lowered.c6;

/** AesCtrKeyManager.java (c6.f) */
public final class AesCtrKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.AesCtrKeyManager$a.$allocate();
        o1 = api.q6.IndCpaCipher.class;
        ((api.c6.AesCtrKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.AesCtrKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(Lc6/f;Lo6/k;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.c6.AesCtrKeyManager) arg1).o(arg2);
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCtrKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.AesCtrKeyManager$b.$allocate();
        o1 = api.o6.AesCtrKeyFormat.class;
        ((api.c6.AesCtrKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.c6.AesCtrKeyManager) self).m(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrKey.class);
        ((api.c6.AesCtrKeyManager) self).n(arg1);
        return;
    }

    /** l()I */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** m(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/i; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCtrKey.e0(arg1, o0);
        return arg1;
    }

    /** n(Lo6/i;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o6.AesCtrKey) arg1).c0();
        i1 = ((api.c6.AesCtrKeyManager) self).l();
        api.q6.Validators.c(i0, i1);
        o0 = ((api.o6.AesCtrKey) arg1).a0();
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
        api.q6.Validators.a(i0);
        arg1 = ((api.o6.AesCtrKey) arg1).b0();
        ((api.c6.AesCtrKeyManager) self).o(arg1);
        return;
    }

    /** o(Lo6/k;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.AesCtrParams) arg1).Y();
                    i1 = 12;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    iA1 = ((api.o6.AesCtrParams) arg1).Y();
                    i0 = 16;
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "invalid IV size";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
