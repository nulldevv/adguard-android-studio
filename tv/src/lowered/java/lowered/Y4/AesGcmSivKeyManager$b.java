package lowered.Y4;

/** AesGcmSivKeyManager.java (Y4.u$b) */
public final class AesGcmSivKeyManager$b {
    /** LY4/u; */
    public Object b;

    /** <init>(LY4/u;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Y4.AesGcmSivKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmSivKeyFormat.class);
        arg1 = ((api.Y4.AesGcmSivKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.X4.KeyTemplate$b.TINK;
        i2 = 16;
        o3 = api.Y4.AesGcmSivKeyManager.k(i2, o1);
        o4 = "AES128_GCM_SIV";
        ((api.java.util.Map) o0).put(o4, o3);
        o3 = api.X4.KeyTemplate$b.RAW;
        o2 = api.Y4.AesGcmSivKeyManager.k(i2, o3);
        o4 = "AES128_GCM_SIV_RAW";
        ((api.java.util.Map) o0).put(o4, o2);
        i2 = 32;
        o1 = api.Y4.AesGcmSivKeyManager.k(i2, o1);
        o4 = "AES256_GCM_SIV";
        ((api.java.util.Map) o0).put(o4, o1);
        o1 = "AES256_GCM_SIV_RAW";
        o2 = api.Y4.AesGcmSivKeyManager.k(i2, o3);
        ((api.java.util.Map) o0).put(o1, o2);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.AesGcmSivKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmSivKeyFormat.class);
        ((api.Y4.AesGcmSivKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/u;)Lk5/t; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.k5.AesGcmSivKey.a0();
        iA1 = ((api.k5.AesGcmSivKeyFormat) arg1).X();
        arg1 = api.m5.Random.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg1);
        arg1 = ((api.k5.AesGcmSivKey$b) o0).y(arg1);
        o0 = ((api.Y4.AesGcmSivKeyManager$b) self).b;
        i0 = ((api.Y4.AesGcmSivKeyManager) o0).n();
        arg1 = ((api.k5.AesGcmSivKey$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmSivKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/u; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesGcmSivKeyFormat.Z(arg1, o0);
        return arg1;
    }

    /** h(Lk5/u;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k5.AesGcmSivKeyFormat) arg1).X();
        api.m5.Validators.a(iA1);
        return;
    }
}
