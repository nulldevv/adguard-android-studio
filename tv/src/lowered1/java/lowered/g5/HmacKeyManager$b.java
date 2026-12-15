package lowered.g5;

/** HmacKeyManager.java (g5.k$b) */
public final class HmacKeyManager$b {
    /** Lg5/k; */
    public Object b;

    /** <init>(Lg5/k;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.g5.HmacKeyManager$b) self).b = arg1;
        ((api.f5.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.HmacKeyFormat.class);
        arg1 = ((api.g5.HmacKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.k5.HashType.SHA256;
        o2 = api.X4.KeyTemplate$b.TINK;
        i3 = 32;
        i4 = 16;
        o5 = api.g5.HmacKeyManager.l(i3, i4, o1, o2);
        o6 = "HMAC_SHA256_128BITTAG";
        ((api.java.util.Map) o0).put(o6, o5);
        o5 = api.X4.KeyTemplate$b.RAW;
        o6 = api.g5.HmacKeyManager.l(i3, i4, o1, o5);
        o7 = "HMAC_SHA256_128BITTAG_RAW";
        ((api.java.util.Map) o0).put(o7, o6);
        o6 = "HMAC_SHA256_256BITTAG";
        o7 = api.g5.HmacKeyManager.l(i3, i3, o1, o2);
        ((api.java.util.Map) o0).put(o6, o7);
        o6 = "HMAC_SHA256_256BITTAG_RAW";
        o1 = api.g5.HmacKeyManager.l(i3, i3, o1, o5);
        ((api.java.util.Map) o0).put(o6, o1);
        o1 = api.k5.HashType.SHA512;
        i6 = 64;
        o7 = api.g5.HmacKeyManager.l(i6, i4, o1, o2);
        o8 = "HMAC_SHA512_128BITTAG";
        ((api.java.util.Map) o0).put(o8, o7);
        o7 = "HMAC_SHA512_128BITTAG_RAW";
        o4 = api.g5.HmacKeyManager.l(i6, i4, o1, o5);
        ((api.java.util.Map) o0).put(o7, o4);
        o4 = "HMAC_SHA512_256BITTAG";
        o7 = api.g5.HmacKeyManager.l(i6, i3, o1, o2);
        ((api.java.util.Map) o0).put(o4, o7);
        o4 = "HMAC_SHA512_256BITTAG_RAW";
        o3 = api.g5.HmacKeyManager.l(i6, i3, o1, o5);
        ((api.java.util.Map) o0).put(o4, o3);
        o3 = "HMAC_SHA512_512BITTAG";
        o2 = api.g5.HmacKeyManager.l(i6, i6, o1, o2);
        ((api.java.util.Map) o0).put(o3, o2);
        o2 = "HMAC_SHA512_512BITTAG_RAW";
        o1 = api.g5.HmacKeyManager.l(i6, i6, o1, o5);
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.g5.HmacKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.HmacKeyFormat.class);
        ((api.g5.HmacKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lk5/C;)Lk5/B; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.k5.HmacKey.d0();
        o1 = ((api.g5.HmacKeyManager$b) self).b;
        i1 = ((api.g5.HmacKeyManager) o1).n();
        o0 = ((api.k5.HmacKey$b) o0).A(i1);
        o1 = ((api.k5.HmacKeyFormat) arg1).a0();
        o0 = ((api.k5.HmacKey$b) o0).z(o1);
        iA1 = ((api.k5.HmacKeyFormat) arg1).Z();
        arg1 = api.m5.Random.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg1);
        arg1 = ((api.k5.HmacKey$b) o0).y(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.HmacKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/C; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.HmacKeyFormat.c0(arg1, o0);
        return arg1;
    }

    /** h(Lk5/C;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.HmacKeyFormat) arg1).Z();
                    i1 = 16;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k5.HmacKeyFormat) arg1).a0();
                    api.g5.HmacKeyManager.k(arg1);
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "key too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
