package lowered.Y4;

/** KmsAeadKeyManager.java (Y4.D$b) */
public final class KmsAeadKeyManager$b {
    /** LY4/D; */
    public Object b;

    /** <init>(LY4/D;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Y4.KmsAeadKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.KmsAeadKeyFormat.class);
        arg1 = ((api.Y4.KmsAeadKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.KmsAeadKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.KmsAeadKeyFormat.class);
        ((api.Y4.KmsAeadKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/L;)Lk5/K; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.k5.KmsAeadKey.a0();
        arg1 = ((api.k5.KmsAeadKey$b) o0).y(arg1);
        o0 = ((api.Y4.KmsAeadKeyManager$b) self).b;
        i0 = ((api.Y4.KmsAeadKeyManager) o0).k();
        arg1 = ((api.k5.KmsAeadKey$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.KmsAeadKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/L; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.KmsAeadKeyFormat.Y(arg1, o0);
        return arg1;
    }

    /** h(Lk5/L;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        return;
    }
}
