package lowered.Y4;

/** AesCtrHmacAeadKeyManager.java (Y4.e$b) */
public final class AesCtrHmacAeadKeyManager$b {
    /** LY4/e; */
    public Object b;

    /** <init>(LY4/e;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Y4.AesCtrHmacAeadKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacAeadKeyFormat.class);
        arg1 = ((api.Y4.AesCtrHmacAeadKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o7 = api.k5.HashType.SHA256;
        o8 = api.X4.KeyTemplate$b.TINK;
        i1 = 16;
        i2 = 16;
        i3 = 32;
        i4 = 16;
        o5 = o7;
        o6 = o8;
        o1 = api.Y4.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES128_CTR_HMAC_SHA256";
        ((api.java.util.Map) o0).put(o2, o1);
        o9 = api.X4.KeyTemplate$b.RAW;
        i1 = 16;
        i2 = 16;
        o6 = o9;
        o1 = api.Y4.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES128_CTR_HMAC_SHA256_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        i4 = 32;
        i1 = 32;
        i2 = 16;
        o6 = o8;
        o1 = api.Y4.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES256_CTR_HMAC_SHA256";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 32;
        i2 = 16;
        o6 = o9;
        o1 = api.Y4.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES256_CTR_HMAC_SHA256_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.AesCtrHmacAeadKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacAeadKeyFormat.class);
        ((api.Y4.AesCtrHmacAeadKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/e;)Lk5/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.Y4.AesCtrKeyManager.$allocate();
        ((api.Y4.AesCtrKeyManager) o0).$init();
        o0 = ((api.Y4.AesCtrKeyManager) o0).f();
        o1 = ((api.k5.AesCtrHmacAeadKeyFormat) arg1).Y();
        o0 = ((api.f5.KeyTypeManager$a) o0).a(o1);
        o0 = bridge.Runtime.cast(o0, api.k5.AesCtrKey.class);
        o1 = api.g5.HmacKeyManager.$allocate();
        ((api.g5.HmacKeyManager) o1).$init();
        o1 = ((api.g5.HmacKeyManager) o1).f();
        arg1 = ((api.k5.AesCtrHmacAeadKeyFormat) arg1).Z();
        arg1 = ((api.f5.KeyTypeManager$a) o1).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k5.HmacKey.class);
        o1 = api.k5.AesCtrHmacAeadKey.c0();
        o0 = ((api.k5.AesCtrHmacAeadKey$b) o1).y(o0);
        arg1 = ((api.k5.AesCtrHmacAeadKey$b) o0).z(arg1);
        o0 = ((api.Y4.AesCtrHmacAeadKeyManager$b) self).b;
        i0 = ((api.Y4.AesCtrHmacAeadKeyManager) o0).n();
        arg1 = ((api.k5.AesCtrHmacAeadKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacAeadKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesCtrHmacAeadKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lk5/e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.Y4.AesCtrKeyManager.$allocate();
        ((api.Y4.AesCtrKeyManager) o0).$init();
        o0 = ((api.Y4.AesCtrKeyManager) o0).f();
        o1 = ((api.k5.AesCtrHmacAeadKeyFormat) arg1).Y();
        ((api.f5.KeyTypeManager$a) o0).e(o1);
        o0 = api.g5.HmacKeyManager.$allocate();
        ((api.g5.HmacKeyManager) o0).$init();
        o0 = ((api.g5.HmacKeyManager) o0).f();
        o1 = ((api.k5.AesCtrHmacAeadKeyFormat) arg1).Z();
        ((api.f5.KeyTypeManager$a) o0).e(o1);
        arg1 = ((api.k5.AesCtrHmacAeadKeyFormat) arg1).Y();
        iA1 = ((api.k5.AesCtrKeyFormat) arg1).Z();
        api.m5.Validators.a(iA1);
        return;
    }
}
