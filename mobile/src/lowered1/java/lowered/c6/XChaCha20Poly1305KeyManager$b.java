package lowered.c6;

/** XChaCha20Poly1305KeyManager.java (c6.H$b) */
public final class XChaCha20Poly1305KeyManager$b {
    /** Lc6/H; */
    public Object b;

    /** <init>(Lc6/H;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.XChaCha20Poly1305KeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.XChaCha20Poly1305KeyFormat.class);
        arg1 = ((api.c6.XChaCha20Poly1305KeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.XChaCha20Poly1305KeyFormat.W();
        o3 = api.b6.KeyTemplate$b.TINK;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o3);
        o2 = "XCHACHA20_POLY1305";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.KeyTypeManager$a$a.$allocate();
        o2 = api.o6.XChaCha20Poly1305KeyFormat.W();
        o3 = api.b6.KeyTemplate$b.RAW;
        ((api.j6.KeyTypeManager$a$a) o1).$init(o2, o3);
        o2 = "XCHACHA20_POLY1305_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.XChaCha20Poly1305KeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.XChaCha20Poly1305KeyFormat.class);
        ((api.c6.XChaCha20Poly1305KeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/S;)Lo6/Q; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = api.o6.XChaCha20Poly1305Key.a0();
        o0 = ((api.c6.XChaCha20Poly1305KeyManager$b) self).b;
        i0 = ((api.c6.XChaCha20Poly1305KeyManager) o0).k();
        arg1 = ((api.o6.XChaCha20Poly1305Key$b) arg1).z(i0);
        i0 = 32;
        o0 = api.q6.Random.c(i0);
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o0);
        arg1 = ((api.o6.XChaCha20Poly1305Key$b) arg1).y(o0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.XChaCha20Poly1305Key.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/S; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.XChaCha20Poly1305KeyFormat.X(arg1, o0);
        return arg1;
    }

    /** h(Lo6/S;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        return;
    }
}
