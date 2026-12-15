package lowered.l5;

/** AesCtrHmacStreamingKeyManager.java (l5.a) */
public final class AesCtrHmacStreamingKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.l5.AesCtrHmacStreamingKeyManager$a.$allocate();
        o1 = api.X4.StreamingAead.class;
        ((api.l5.AesCtrHmacStreamingKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.AesCtrHmacStreamingKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(Lk5/h;)V */
    public static void k(Object arg1) throws Throwable {
        api.l5.AesCtrHmacStreamingKeyManager.s(arg1);
        return;
    }

    /** l(ILk5/A;ILk5/A;II)Lk5/g; */
    public static Object l(int arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object oA0 = null;
        oA0 = api.l5.AesCtrHmacStreamingKeyManager.m(arg1, arg2, arg3, arg4, arg5, arg6);
        return oA0;
    }

    /** m(ILk5/A;ILk5/A;II)Lk5/g; */
    public static Object m(int arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, oA0 = null, oA2 = null, oA4 = null;
        o0 = api.k5.HmacParams.b0();
        arg4 = ((api.k5.HmacParams$b) o0).y(arg4);
        arg4 = ((api.k5.HmacParams$b) arg4).z(arg5);
        arg4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg4).n();
        arg4 = bridge.Runtime.cast(arg4, api.k5.HmacParams.class);
        oA4 = api.k5.AesCtrHmacStreamingParams.f0();
        oA4 = ((api.k5.AesCtrHmacStreamingParams$b) oA4).y(arg6);
        oA2 = ((api.k5.AesCtrHmacStreamingParams$b) oA4).z(arg3);
        arg2 = ((api.k5.AesCtrHmacStreamingParams$b) oA2).A(arg2);
        arg2 = ((api.k5.AesCtrHmacStreamingParams$b) arg2).B(arg4);
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg2).n();
        arg2 = bridge.Runtime.cast(arg2, api.k5.AesCtrHmacStreamingParams.class);
        oA2 = api.k5.AesCtrHmacStreamingKeyFormat.a0();
        arg2 = ((api.k5.AesCtrHmacStreamingKeyFormat$b) oA2).z(arg2);
        oA0 = ((api.k5.AesCtrHmacStreamingKeyFormat$b) arg2).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.AesCtrHmacStreamingKeyFormat.class);
        return oA0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l5.AesCtrHmacStreamingKeyManager.$allocate();
        ((api.l5.AesCtrHmacStreamingKeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
        return;
    }

    /** q(Lk5/D;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.HmacParams) arg1).a0();
                    i1 = 10;
                    if (i0 < i1) { block = 14; continue; }
                case 1:
                    o0 = api.l5.AesCtrHmacStreamingKeyManager$c.a;
                    o1 = ((api.k5.HmacParams) arg1).Z();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    o2 = "tag size too big";
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 3;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    iA0 = ((api.k5.HmacParams) arg1).a0();
                    i0 = 64;
                    if (iA0 > i0) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown hash type";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    iA0 = ((api.k5.HmacParams) arg1).a0();
                    i0 = 32;
                    if (iA0 > i0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 11:
                    iA0 = ((api.k5.HmacParams) arg1).a0();
                    i0 = 20;
                    if (iA0 > i0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "tag size too small";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** s(Lk5/h;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.AesCtrHmacStreamingParams) arg1).c0();
                    api.m5.Validators.a(i0);
                    o0 = ((api.k5.AesCtrHmacStreamingParams) arg1).d0();
                    o1 = api.k5.HashType.SHA1;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o0 = ((api.k5.AesCtrHmacStreamingParams) arg1).d0();
                    o1 = api.k5.HashType.SHA256;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o0 = ((api.k5.AesCtrHmacStreamingParams) arg1).d0();
                    o1 = api.k5.HashType.SHA512;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid HKDF hash type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.k5.AesCtrHmacStreamingParams) arg1).d0();
                    iA0 = ((api.k5.HashType) arg1).getNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.k5.AesCtrHmacStreamingParams) arg1).e0();
                    o0 = ((api.k5.HmacParams) o0).Z();
                    o1 = api.k5.HashType.UNKNOWN_HASH;
                    if (o0 == o1) { block = 9; continue; }
                case 6:
                    o0 = ((api.k5.AesCtrHmacStreamingParams) arg1).e0();
                    api.l5.AesCtrHmacStreamingKeyManager.q(o0);
                    i0 = ((api.k5.AesCtrHmacStreamingParams) arg1).a0();
                    i1 = ((api.k5.AesCtrHmacStreamingParams) arg1).c0();
                    arg1 = ((api.k5.AesCtrHmacStreamingParams) arg1).e0();
                    iA0 = ((api.k5.HmacParams) arg1).a0();
                    i1 = i1 + iA0;
                    i1 = i1 + 9;
                    if (i0 < i1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "ciphertext_segment_size must be at least (derived_key_size + tag_size + NONCE_PREFIX_IN_BYTES + 2)";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown HMAC hash type";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l5.AesCtrHmacStreamingKeyManager$b.$allocate();
        o1 = api.k5.AesCtrHmacStreamingKeyFormat.class;
        ((api.l5.AesCtrHmacStreamingKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lk5/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l5.AesCtrHmacStreamingKeyManager) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacStreamingKey.class);
        ((api.l5.AesCtrHmacStreamingKeyManager) self).r(arg1);
        return;
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/f; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesCtrHmacStreamingKey.d0(arg1, o0);
        return arg1;
    }

    /** r(Lk5/f;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.AesCtrHmacStreamingKey) arg1).b0();
                    i1 = ((api.l5.AesCtrHmacStreamingKeyManager) self).n();
                    api.m5.Validators.c(i0, i1);
                    o0 = ((api.k5.AesCtrHmacStreamingKey) arg1).Z();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
                    i1 = 16;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.k5.AesCtrHmacStreamingKey) arg1).Z();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
                    o1 = ((api.k5.AesCtrHmacStreamingKey) arg1).a0();
                    i1 = ((api.k5.AesCtrHmacStreamingParams) o1).c0();
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.k5.AesCtrHmacStreamingKey) arg1).a0();
                    api.l5.AesCtrHmacStreamingKeyManager.s(arg1);
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "key_value must have at least as many bits as derived keys";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "key_value must have at least 16 bytes";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
