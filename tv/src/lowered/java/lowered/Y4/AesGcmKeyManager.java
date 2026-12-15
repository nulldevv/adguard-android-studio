package lowered.Y4;

/** AesGcmKeyManager.java (Y4.p) */
public final class AesGcmKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.AesGcmKeyManager$a.$allocate();
        o1 = api.X4.Aead.class;
        ((api.Y4.AesGcmKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.AesGcmKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(ILX4/l$b;)Lf5/d$a$a; */
    public static Object k(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.Y4.AesGcmKeyManager.l(arg1, arg2);
        return oA0;
    }

    /** l(ILX4/l$b;)Lf5/d$a$a; */
    public static Object l(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.k5.AesGcmKeyFormat.Y();
        oA0 = ((api.k5.AesGcmKeyFormat$b) o0).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.AesGcmKeyFormat.class);
        o0 = api.f5.KeyTypeManager$a$a.$allocate();
        ((api.f5.KeyTypeManager$a$a) o0).$init(oA0, arg2);
        return o0;
    }

    /** o(Z)V */
    public static void o(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.AesGcmKeyManager.$allocate();
        ((api.Y4.AesGcmKeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
        api.Y4.AesGcmProtoSerialization.c();
        return;
    }

    /** a()Lc5/b$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.c5.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.AesGcmKeyManager$b.$allocate();
        o1 = api.k5.AesGcmKeyFormat.class;
        ((api.Y4.AesGcmKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.Y4.AesGcmKeyManager) self).n(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesGcmKey.class);
        ((api.Y4.AesGcmKeyManager) self).p(arg1);
        return;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/r; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesGcmKey.b0(arg1, o0);
        return arg1;
    }

    /** p(Lk5/r;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.k5.AesGcmKey) arg1).Z();
        i1 = ((api.Y4.AesGcmKeyManager) self).m();
        api.m5.Validators.c(i0, i1);
        arg1 = ((api.k5.AesGcmKey) arg1).Y();
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
        api.m5.Validators.a(iA1);
        return;
    }
}
