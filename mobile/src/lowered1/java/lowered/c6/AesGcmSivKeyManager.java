package lowered.c6;

/** AesGcmSivKeyManager.java (c6.u) */
public final class AesGcmSivKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.AesGcmSivKeyManager$a.$allocate();
        o1 = api.b6.Aead.class;
        ((api.c6.AesGcmSivKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.AesGcmSivKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(ILb6/l$b;)Lj6/d$a$a; */
    public static Object k(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.c6.AesGcmSivKeyManager.m(arg1, arg2);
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

    /** m(ILb6/l$b;)Lj6/d$a$a; */
    public static Object m(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.o6.AesGcmSivKeyFormat.Y();
        oA0 = ((api.o6.AesGcmSivKeyFormat$b) o0).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.AesGcmSivKeyFormat.class);
        o0 = api.j6.KeyTypeManager$a$a.$allocate();
        ((api.j6.KeyTypeManager$a$a) o0).$init(oA0, arg2);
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
                    i0 = api.c6.AesGcmSivKeyManager.l();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.c6.AesGcmSivKeyManager.$allocate();
                    ((api.c6.AesGcmSivKeyManager) o0).$init();
                    api.b6.Registry.l(o0, arg1);
                    api.c6.AesGcmSivProtoSerialization.c();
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

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.AesGcmSivKeyManager$b.$allocate();
        o1 = api.o6.AesGcmSivKeyFormat.class;
        ((api.c6.AesGcmSivKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lo6/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o6.KeyData$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.AesGcmSivKeyManager) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesGcmSivKey.class);
        ((api.c6.AesGcmSivKeyManager) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/t; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesGcmSivKey.b0(arg1, o0);
        return arg1;
    }

    /** q(Lo6/t;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.o6.AesGcmSivKey) arg1).Z();
        i1 = ((api.c6.AesGcmSivKeyManager) self).n();
        api.q6.Validators.c(i0, i1);
        arg1 = ((api.o6.AesGcmSivKey) arg1).Y();
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
        api.q6.Validators.a(iA1);
        return;
    }
}
