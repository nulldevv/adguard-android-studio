package lowered.c6;

/** AesCtrKeyManager.java (c6.f$b) */
public final class AesCtrKeyManager$b {
    /** Lc6/f; */
    public Object b;

    /** <init>(Lc6/f;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.AesCtrKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrKeyFormat.class);
        arg1 = ((api.c6.AesCtrKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.AesCtrKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrKeyFormat.class);
        ((api.c6.AesCtrKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/j;)Lo6/i; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.o6.AesCtrKey.d0();
        o1 = ((api.o6.AesCtrKeyFormat) arg1).a0();
        o0 = ((api.o6.AesCtrKey$b) o0).z(o1);
        iA1 = ((api.o6.AesCtrKeyFormat) arg1).Z();
        arg1 = api.q6.Random.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg1);
        arg1 = ((api.o6.AesCtrKey$b) o0).y(arg1);
        o0 = ((api.c6.AesCtrKeyManager$b) self).b;
        i0 = ((api.c6.AesCtrKeyManager) o0).l();
        arg1 = ((api.o6.AesCtrKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/j; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCtrKeyFormat.c0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/j;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.o6.AesCtrKeyFormat) arg1).Z();
        api.q6.Validators.a(i0);
        o0 = ((api.c6.AesCtrKeyManager$b) self).b;
        arg1 = ((api.o6.AesCtrKeyFormat) arg1).a0();
        api.c6.AesCtrKeyManager.k(o0, arg1);
        return;
    }
}
