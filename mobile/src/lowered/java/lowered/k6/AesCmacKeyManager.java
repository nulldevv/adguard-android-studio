package lowered.k6;

/** AesCmacKeyManager.java (k6.c) */
public final class AesCmacKeyManager {
    /** Lj6/l; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.k6.b.$allocate();
        ((api.k6.b) o0).$init();
        o1 = api.k6.AesCmacKey.class;
        o2 = api.k6.ChunkedMac.class;
        o0 = api.j6.PrimitiveConstructor.b(o0, o1, o2);
        api.k6.AesCmacKeyManager.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.k6.AesCmacKeyManager$a.$allocate();
        o1 = api.b6.Mac.class;
        ((api.k6.AesCmacKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.AesCmacKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** k(Lo6/c;)V */
    public static void k(Object arg1) throws Throwable {
        api.k6.AesCmacKeyManager.q(arg1);
        return;
    }

    /** l(I)V */
    public static void l(int arg1) throws Throwable {
        api.k6.AesCmacKeyManager.r(arg1);
        return;
    }

    /** o(Z)V */
    public static void o(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.k6.AesCmacKeyManager.$allocate();
        ((api.k6.AesCmacKeyManager) o0).$init();
        api.b6.Registry.l(o0, arg1);
        api.k6.AesCmacProtoSerialization.c();
        oA0 = api.j6.MutablePrimitiveRegistry.c();
        o0 = api.k6.AesCmacKeyManager.d;
        ((api.j6.MutablePrimitiveRegistry) oA0).d(o0);
        return;
    }

    /** q(Lo6/c;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.AesCmacParams) arg1).Y();
                    i1 = 10;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    iA0 = ((api.o6.AesCmacParams) arg1).Y();
                    i0 = 16;
                    if (iA0 > i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "tag size too long";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "tag size too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** r(I)V */
    public static void r(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "AesCmacKey size wrong, must be 32 bytes";
                    ((api.java.security.GeneralSecurityException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCmacKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k6.AesCmacKeyManager$b.$allocate();
        o1 = api.o6.AesCmacKeyFormat.class;
        ((api.k6.AesCmacKeyManager$b) o0).$init(self, o1);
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
        arg1 = ((api.k6.AesCmacKeyManager) self).n(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCmacKey.class);
        ((api.k6.AesCmacKeyManager) self).p(arg1);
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

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/a; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.AesCmacKey.d0(arg1, o0);
        return arg1;
    }

    /** p(Lo6/a;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o6.AesCmacKey) arg1).b0();
        i1 = ((api.k6.AesCmacKeyManager) self).m();
        api.q6.Validators.c(i0, i1);
        o0 = ((api.o6.AesCmacKey) arg1).Z();
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
        api.k6.AesCmacKeyManager.r(i0);
        arg1 = ((api.o6.AesCmacKey) arg1).a0();
        api.k6.AesCmacKeyManager.q(arg1);
        return;
    }
}
