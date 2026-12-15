package lowered.c6;

/** AesCtrHmacAeadKeyManager.java (c6.e) */
public final class AesCtrHmacAeadKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.AesCtrHmacAeadKeyManager$a.$allocate();
        o1 = api.b6.Aead.class;
        ((api.c6.AesCtrHmacAeadKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.AesCtrHmacAeadKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(IIIILo6/A;Lb6/l$b;)Lj6/d$a$a; */
    public static Object k(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA0 = null;
        oA0 = api.c6.AesCtrHmacAeadKeyManager.l(arg1, arg2, arg3, arg4, arg5, arg6);
        return oA0;
    }

    /** l(IIIILo6/A;Lb6/l$b;)Lj6/d$a$a; */
    public static Object l(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.j6.KeyTypeManager$a$a.$allocate();
        oA0 = api.c6.AesCtrHmacAeadKeyManager.m(arg1, arg2, arg3, arg4, arg5);
        ((api.j6.KeyTypeManager$a$a) o0).$init(oA0, arg6);
        return o0;
    }

    /** m(IIIILo6/A;)Lo6/e; */
    public static Object m(int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null, oA3 = null;
        o0 = api.o6.AesCtrKeyFormat.b0();
        o1 = api.o6.AesCtrParams.Z();
        oA1 = ((api.o6.AesCtrParams$b) o1).y(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.o6.AesCtrParams.class);
        oA1 = ((api.o6.AesCtrKeyFormat$b) o0).z(oA1);
        oA0 = ((api.o6.AesCtrKeyFormat$b) oA1).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.AesCtrKeyFormat.class);
        oA1 = api.o6.HmacKeyFormat.b0();
        o0 = api.o6.HmacParams.b0();
        arg5 = ((api.o6.HmacParams$b) o0).y(arg5);
        oA3 = ((api.o6.HmacParams$b) arg5).z(arg4);
        oA3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA3).n();
        oA3 = bridge.Runtime.cast(oA3, api.o6.HmacParams.class);
        oA1 = ((api.o6.HmacKeyFormat$b) oA1).z(oA3);
        oA1 = ((api.o6.HmacKeyFormat$b) oA1).y(arg3);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.o6.HmacKeyFormat.class);
        oA2 = api.o6.AesCtrHmacAeadKeyFormat.a0();
        oA0 = ((api.o6.AesCtrHmacAeadKeyFormat$b) oA2).y(oA0);
        oA0 = ((api.o6.AesCtrHmacAeadKeyFormat$b) oA0).z(oA1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.AesCtrHmacAeadKeyFormat.class);
        return oA0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c6.AesCtrHmacAeadKeyManager.$allocate();
        ((api.c6.AesCtrHmacAeadKeyManager) o0).$init();
        api.b6.Registry.l(o0, arg1);
        return;
    }

    /** a()Lg6/b$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.AesCtrHmacAeadKeyManager$b.$allocate();
        o1 = api.o6.AesCtrHmacAeadKeyFormat.class;
        ((api.c6.AesCtrHmacAeadKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.c6.AesCtrHmacAeadKeyManager) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrHmacAeadKey.class);
        ((api.c6.AesCtrHmacAeadKeyManager) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/d; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCtrHmacAeadKey.d0(arg1, o0);
        return arg1;
    }

    /** q(Lo6/d;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o6.AesCtrHmacAeadKey) arg1).b0();
        i1 = ((api.c6.AesCtrHmacAeadKeyManager) self).n();
        api.q6.Validators.c(i0, i1);
        o0 = api.c6.AesCtrKeyManager.$allocate();
        ((api.c6.AesCtrKeyManager) o0).$init();
        o1 = ((api.o6.AesCtrHmacAeadKey) arg1).Z();
        ((api.c6.AesCtrKeyManager) o0).n(o1);
        o0 = api.k6.HmacKeyManager.$allocate();
        ((api.k6.HmacKeyManager) o0).$init();
        arg1 = ((api.o6.AesCtrHmacAeadKey) arg1).a0();
        ((api.k6.HmacKeyManager) o0).q(arg1);
        return;
    }
}
