package lowered.l5;

/** AesCtrHmacStreamingKeyManager.java (l5.a$b) */
public final class AesCtrHmacStreamingKeyManager$b {
    /** Ll5/a; */
    public Object b;

    /** <init>(Ll5/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l5.AesCtrHmacStreamingKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacStreamingKeyFormat.class);
        arg1 = ((api.l5.AesCtrHmacStreamingKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        o8 = api.k5.HashType.SHA256;
        i6 = 32;
        i7 = 4096;
        i2 = 16;
        i4 = 16;
        o3 = o8;
        o5 = o8;
        o2 = api.l5.AesCtrHmacStreamingKeyManager.l(i2, o3, i4, o5, i6, i7);
        o9 = api.X4.KeyTemplate$b.RAW;
        ((api.f5.KeyTypeManager$a$a) o1).$init(o2, o9);
        o2 = "AES128_CTR_HMAC_SHA256_4KB";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        i7 = 0x100000;
        i2 = 16;
        o2 = api.l5.AesCtrHmacStreamingKeyManager.l(i2, o3, i4, o5, i6, i7);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o2, o9);
        o2 = "AES128_CTR_HMAC_SHA256_1MB";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        i7 = 4096;
        i2 = 32;
        i4 = 32;
        o2 = api.l5.AesCtrHmacStreamingKeyManager.l(i2, o3, i4, o5, i6, i7);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o2, o9);
        o2 = "AES256_CTR_HMAC_SHA256_4KB";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        i7 = 0x100000;
        i2 = 32;
        o2 = api.l5.AesCtrHmacStreamingKeyManager.l(i2, o3, i4, o5, i6, i7);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o2, o9);
        o2 = "AES256_CTR_HMAC_SHA256_1MB";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l5.AesCtrHmacStreamingKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacStreamingKeyFormat.class);
        ((api.l5.AesCtrHmacStreamingKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/g;)Lk5/f; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.k5.AesCtrHmacStreamingKey.c0();
        i1 = ((api.k5.AesCtrHmacStreamingKeyFormat) arg1).Y();
        o1 = api.m5.Random.c(i1);
        o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o1);
        o0 = ((api.k5.AesCtrHmacStreamingKey$b) o0).y(o1);
        arg1 = ((api.k5.AesCtrHmacStreamingKeyFormat) arg1).Z();
        arg1 = ((api.k5.AesCtrHmacStreamingKey$b) o0).z(arg1);
        o0 = ((api.l5.AesCtrHmacStreamingKeyManager$b) self).b;
        i0 = ((api.l5.AesCtrHmacStreamingKeyManager) o0).n();
        arg1 = ((api.k5.AesCtrHmacStreamingKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacStreamingKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/g; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesCtrHmacStreamingKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lk5/g;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.AesCtrHmacStreamingKeyFormat) arg1).Y();
                    i1 = 16;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k5.AesCtrHmacStreamingKeyFormat) arg1).Z();
                    api.l5.AesCtrHmacStreamingKeyManager.k(arg1);
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "key_size must be at least 16 bytes";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
