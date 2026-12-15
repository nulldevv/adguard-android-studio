package lowered.Y4;

/** XChaCha20Poly1305KeyManager.java (Y4.H) */
public final class XChaCha20Poly1305KeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.XChaCha20Poly1305KeyManager$a.$allocate();
        o1 = api.X4.Aead.class;
        ((api.Y4.XChaCha20Poly1305KeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.XChaCha20Poly1305Key.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** m(Z)V */
    public static void m(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.XChaCha20Poly1305KeyManager.$allocate();
        ((api.Y4.XChaCha20Poly1305KeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
        api.Y4.XChaCha20Poly1305ProtoSerialization.c();
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.XChaCha20Poly1305KeyManager$b.$allocate();
        o1 = api.k5.XChaCha20Poly1305KeyFormat.class;
        ((api.Y4.XChaCha20Poly1305KeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.Y4.XChaCha20Poly1305KeyManager) self).l(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.XChaCha20Poly1305Key.class);
        ((api.Y4.XChaCha20Poly1305KeyManager) self).n(arg1);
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

    /** l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/Q; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.XChaCha20Poly1305Key.b0(arg1, o0);
        return arg1;
    }

    /** n(Lk5/Q;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.XChaCha20Poly1305Key) arg1).Z();
                    i1 = ((api.Y4.XChaCha20Poly1305KeyManager) self).k();
                    api.m5.Validators.c(i0, i1);
                    arg1 = ((api.k5.XChaCha20Poly1305Key) arg1).Y();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    i0 = 32;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "invalid XChaCha20Poly1305Key: incorrect key length";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
