package lowered.Y4;

/** AesGcmSivKeyManager.java (Y4.u) */
public final class AesGcmSivKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.AesGcmSivKeyManager$a.$allocate();
        o1 = api.X4.Aead.class;
        ((api.Y4.AesGcmSivKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.AesGcmSivKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(ILX4/l$b;)Lf5/d$a$a; */
    public static Object k(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.Y4.AesGcmSivKeyManager.m(arg1, arg2);
        return oA0;
    }

    /** l()Z */
    public static int l() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "AES/GCM-SIV/NoPadding";
                        api.javax.crypto.Cipher.getInstance(o0);
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.javax.crypto.NoSuchPaddingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** m(ILX4/l$b;)Lf5/d$a$a; */
    public static Object m(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.k5.AesGcmSivKeyFormat.Y();
        oA0 = ((api.k5.AesGcmSivKeyFormat$b) o0).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.AesGcmSivKeyFormat.class);
        o0 = api.f5.KeyTypeManager$a$a.$allocate();
        ((api.f5.KeyTypeManager$a$a) o0).$init(oA0, arg2);
        return o0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.Y4.AesGcmSivKeyManager.l();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Y4.AesGcmSivKeyManager.$allocate();
                    ((api.Y4.AesGcmSivKeyManager) o0).$init();
                    api.X4.Registry.l(o0, arg1);
                    api.Y4.AesGcmSivProtoSerialization.c();
                case 2:
                    return;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.AesGcmSivKeyManager$b.$allocate();
        o1 = api.k5.AesGcmSivKeyFormat.class;
        ((api.Y4.AesGcmSivKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.Y4.AesGcmSivKeyManager) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmSivKey.class);
        ((api.Y4.AesGcmSivKeyManager) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/t; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesGcmSivKey.b0(arg1, o0);
        return arg1;
    }

    /** q(Lk5/t;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.k5.AesGcmSivKey) arg1).Z();
        i1 = ((api.Y4.AesGcmSivKeyManager) self).n();
        api.m5.Validators.c(i0, i1);
        arg1 = ((api.k5.AesGcmSivKey) arg1).Y();
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
        api.m5.Validators.a(iA1);
        return;
    }
}
