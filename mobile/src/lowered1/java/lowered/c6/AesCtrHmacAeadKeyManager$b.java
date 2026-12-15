package lowered.c6;

/** AesCtrHmacAeadKeyManager.java (c6.e$b) */
public final class AesCtrHmacAeadKeyManager$b {
    /** Lc6/e; */
    public Object b;

    /** <init>(Lc6/e;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.AesCtrHmacAeadKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrHmacAeadKeyFormat.class);
        arg1 = ((api.c6.AesCtrHmacAeadKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o7 = api.o6.HashType.SHA256;
        o8 = api.b6.KeyTemplate$b.TINK;
        i1 = 16;
        i2 = 16;
        i3 = 32;
        i4 = 16;
        o5 = o7;
        o6 = o8;
        o1 = api.c6.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES128_CTR_HMAC_SHA256";
        ((api.java.util.Map) o0).put(o2, o1);
        o9 = api.b6.KeyTemplate$b.RAW;
        i1 = 16;
        i2 = 16;
        o6 = o9;
        o1 = api.c6.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES128_CTR_HMAC_SHA256_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        i4 = 32;
        i1 = 32;
        i2 = 16;
        o6 = o8;
        o1 = api.c6.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES256_CTR_HMAC_SHA256";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 32;
        i2 = 16;
        o6 = o9;
        o1 = api.c6.AesCtrHmacAeadKeyManager.k(i1, i2, i3, i4, o5, o6);
        o2 = "AES256_CTR_HMAC_SHA256_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.AesCtrHmacAeadKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrHmacAeadKeyFormat.class);
        ((api.c6.AesCtrHmacAeadKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/e;)Lo6/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.c6.AesCtrKeyManager.$allocate();
        ((api.c6.AesCtrKeyManager) o0).$init();
        o0 = ((api.c6.AesCtrKeyManager) o0).f();
        o1 = ((api.o6.AesCtrHmacAeadKeyFormat) arg1).Y();
        o0 = ((api.j6.KeyTypeManager$a) o0).a(o1);
        o0 = bridge.Runtime.cast(o0, api.o6.AesCtrKey.class);
        o1 = api.k6.HmacKeyManager.$allocate();
        ((api.k6.HmacKeyManager) o1).$init();
        o1 = ((api.k6.HmacKeyManager) o1).f();
        arg1 = ((api.o6.AesCtrHmacAeadKeyFormat) arg1).Z();
        arg1 = ((api.j6.KeyTypeManager$a) o1).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.o6.HmacKey.class);
        o1 = api.o6.AesCtrHmacAeadKey.c0();
        o0 = ((api.o6.AesCtrHmacAeadKey$b) o1).y(o0);
        arg1 = ((api.o6.AesCtrHmacAeadKey$b) o0).z(arg1);
        o0 = ((api.c6.AesCtrHmacAeadKeyManager$b) self).b;
        i0 = ((api.c6.AesCtrHmacAeadKeyManager) o0).n();
        arg1 = ((api.o6.AesCtrHmacAeadKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrHmacAeadKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCtrHmacAeadKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.c6.AesCtrKeyManager.$allocate();
        ((api.c6.AesCtrKeyManager) o0).$init();
        o0 = ((api.c6.AesCtrKeyManager) o0).f();
        o1 = ((api.o6.AesCtrHmacAeadKeyFormat) arg1).Y();
        ((api.j6.KeyTypeManager$a) o0).e(o1);
        o0 = api.k6.HmacKeyManager.$allocate();
        ((api.k6.HmacKeyManager) o0).$init();
        o0 = ((api.k6.HmacKeyManager) o0).f();
        o1 = ((api.o6.AesCtrHmacAeadKeyFormat) arg1).Z();
        ((api.j6.KeyTypeManager$a) o0).e(o1);
        arg1 = ((api.o6.AesCtrHmacAeadKeyFormat) arg1).Y();
        iA1 = ((api.o6.AesCtrKeyFormat) arg1).Z();
        api.q6.Validators.a(iA1);
        return;
    }
}
