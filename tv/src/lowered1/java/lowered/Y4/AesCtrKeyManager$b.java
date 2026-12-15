package lowered.Y4;

/** AesCtrKeyManager.java (Y4.f$b) */
public final class AesCtrKeyManager$b {
    /** LY4/f; */
    public Object b;

    /** <init>(LY4/f;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Y4.AesCtrKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrKeyFormat.class);
        arg1 = ((api.Y4.AesCtrKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.AesCtrKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrKeyFormat.class);
        ((api.Y4.AesCtrKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/j;)Lk5/i; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.k5.AesCtrKey.d0();
        o1 = ((api.k5.AesCtrKeyFormat) arg1).a0();
        o0 = ((api.k5.AesCtrKey$b) o0).z(o1);
        iA1 = ((api.k5.AesCtrKeyFormat) arg1).Z();
        arg1 = api.m5.Random.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg1);
        arg1 = ((api.k5.AesCtrKey$b) o0).y(arg1);
        o0 = ((api.Y4.AesCtrKeyManager$b) self).b;
        i0 = ((api.Y4.AesCtrKeyManager) o0).l();
        arg1 = ((api.k5.AesCtrKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/j; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesCtrKeyFormat.c0(arg1, o0);
        return arg1;
    }

    /** h(Lk5/j;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.k5.AesCtrKeyFormat) arg1).Z();
        api.m5.Validators.a(i0);
        o0 = ((api.Y4.AesCtrKeyManager$b) self).b;
        arg1 = ((api.k5.AesCtrKeyFormat) arg1).a0();
        api.Y4.AesCtrKeyManager.k(o0, arg1);
        return;
    }
}
