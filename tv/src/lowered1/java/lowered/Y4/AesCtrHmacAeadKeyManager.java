package lowered.Y4;

/** AesCtrHmacAeadKeyManager.java (Y4.e) */
public final class AesCtrHmacAeadKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.AesCtrHmacAeadKeyManager$a.$allocate();
        o1 = api.X4.Aead.class;
        ((api.Y4.AesCtrHmacAeadKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.AesCtrHmacAeadKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a; */
    public static Object k(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA0 = null;
        oA0 = api.Y4.AesCtrHmacAeadKeyManager.l(arg1, arg2, arg3, arg4, arg5, arg6);
        return oA0;
    }

    /** l(IIIILk5/A;LX4/l$b;)Lf5/d$a$a; */
    public static Object l(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.f5.KeyTypeManager$a$a.$allocate();
        oA0 = api.Y4.AesCtrHmacAeadKeyManager.m(arg1, arg2, arg3, arg4, arg5);
        ((api.f5.KeyTypeManager$a$a) o0).$init(oA0, arg6);
        return o0;
    }

    /** m(IIIILk5/A;)Lk5/e; */
    public static Object m(int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null, oA3 = null;
        o0 = api.k5.AesCtrKeyFormat.b0();
        o1 = api.k5.AesCtrParams.Z();
        oA1 = ((api.k5.AesCtrParams$b) o1).y(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.k5.AesCtrParams.class);
        oA1 = ((api.k5.AesCtrKeyFormat$b) o0).z(oA1);
        oA0 = ((api.k5.AesCtrKeyFormat$b) oA1).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.AesCtrKeyFormat.class);
        oA1 = api.k5.HmacKeyFormat.b0();
        o0 = api.k5.HmacParams.b0();
        arg5 = ((api.k5.HmacParams$b) o0).y(arg5);
        oA3 = ((api.k5.HmacParams$b) arg5).z(arg4);
        oA3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA3).n();
        oA3 = bridge.Runtime.cast(oA3, api.k5.HmacParams.class);
        oA1 = ((api.k5.HmacKeyFormat$b) oA1).z(oA3);
        oA1 = ((api.k5.HmacKeyFormat$b) oA1).y(arg3);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.k5.HmacKeyFormat.class);
        oA2 = api.k5.AesCtrHmacAeadKeyFormat.a0();
        oA0 = ((api.k5.AesCtrHmacAeadKeyFormat$b) oA2).y(oA0);
        oA0 = ((api.k5.AesCtrHmacAeadKeyFormat$b) oA0).z(oA1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.AesCtrHmacAeadKeyFormat.class);
        return oA0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.AesCtrHmacAeadKeyManager.$allocate();
        ((api.Y4.AesCtrHmacAeadKeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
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
        o0 = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.AesCtrHmacAeadKeyManager$b.$allocate();
        o1 = api.k5.AesCtrHmacAeadKeyFormat.class;
        ((api.Y4.AesCtrHmacAeadKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.Y4.AesCtrHmacAeadKeyManager) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.AesCtrHmacAeadKey.class);
        ((api.Y4.AesCtrHmacAeadKeyManager) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/d; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.AesCtrHmacAeadKey.d0(arg1, o0);
        return arg1;
    }

    /** q(Lk5/d;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.k5.AesCtrHmacAeadKey) arg1).b0();
        i1 = ((api.Y4.AesCtrHmacAeadKeyManager) self).n();
        api.m5.Validators.c(i0, i1);
        o0 = api.Y4.AesCtrKeyManager.$allocate();
        ((api.Y4.AesCtrKeyManager) o0).$init();
        o1 = ((api.k5.AesCtrHmacAeadKey) arg1).Z();
        ((api.Y4.AesCtrKeyManager) o0).n(o1);
        o0 = api.g5.HmacKeyManager.$allocate();
        ((api.g5.HmacKeyManager) o0).$init();
        arg1 = ((api.k5.AesCtrHmacAeadKey) arg1).a0();
        ((api.g5.HmacKeyManager) o0).q(arg1);
        return;
    }
}
