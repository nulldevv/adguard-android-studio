package lowered.l5;

/** AesGcmHkdfStreamingKeyManager.java (l5.b$b) */
public final class AesGcmHkdfStreamingKeyManager$b {
    /** Ll5/b; */
    public Object b;

    /** <init>(Ll5/b;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l5.AesGcmHkdfStreamingKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmHkdfStreamingKeyFormat.class);
        arg1 = ((api.l5.AesGcmHkdfStreamingKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        o2 = api.k5.HashType.SHA256;
        i3 = 16;
        i4 = 4096;
        o5 = api.l5.AesGcmHkdfStreamingKeyManager.l(i3, o2, i3, i4);
        o6 = api.X4.KeyTemplate$b.RAW;
        ((api.f5.KeyTypeManager$a$a) o1).$init(o5, o6);
        o5 = "AES128_GCM_HKDF_4KB";
        ((api.java.util.Map) o0).put(o5, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        i5 = 0x100000;
        o3 = api.l5.AesGcmHkdfStreamingKeyManager.l(i3, o2, i3, i5);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o3, o6);
        o3 = "AES128_GCM_HKDF_1MB";
        ((api.java.util.Map) o0).put(o3, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        i3 = 32;
        o4 = api.l5.AesGcmHkdfStreamingKeyManager.l(i3, o2, i3, i4);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o4, o6);
        o4 = "AES256_GCM_HKDF_4KB";
        ((api.java.util.Map) o0).put(o4, o1);
        o1 = api.f5.KeyTypeManager$a$a.$allocate();
        o2 = api.l5.AesGcmHkdfStreamingKeyManager.l(i3, o2, i3, i5);
        ((api.f5.KeyTypeManager$a$a) o1).$init(o2, o6);
        o2 = "AES256_GCM_HKDF_1MB";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l5.AesGcmHkdfStreamingKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmHkdfStreamingKeyFormat.class);
        ((api.l5.AesGcmHkdfStreamingKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/p;)Lk5/o; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.k5.AesGcmHkdfStreamingKey.c0();
        i1 = ((api.k5.AesGcmHkdfStreamingKeyFormat) arg1).Y();
        o1 = api.m5.Random.c(i1);
        o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o1);
        o0 = ((api.k5.AesGcmHkdfStreamingKey$b) o0).y(o1);
        arg1 = ((api.k5.AesGcmHkdfStreamingKeyFormat) arg1).Z();
        arg1 = ((api.k5.AesGcmHkdfStreamingKey$b) o0).z(arg1);
        o0 = ((api.l5.AesGcmHkdfStreamingKeyManager$b) self).b;
        i0 = ((api.l5.AesGcmHkdfStreamingKeyManager) o0).n();
        arg1 = ((api.k5.AesGcmHkdfStreamingKey$b) arg1).A(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmHkdfStreamingKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/p; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesGcmHkdfStreamingKeyFormat.b0(arg1, o0);
        return arg1;
    }

    /** h(Lk5/p;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.AesGcmHkdfStreamingKeyFormat) arg1).Y();
                    i1 = 16;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k5.AesGcmHkdfStreamingKeyFormat) arg1).Z();
                    api.l5.AesGcmHkdfStreamingKeyManager.k(arg1);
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
