package lowered.c6;

/** KmsEnvelopeAeadKeyManager.java (c6.F) */
public final class KmsEnvelopeAeadKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.KmsEnvelopeAeadKeyManager$a.$allocate();
        o1 = api.b6.Aead.class;
        ((api.c6.KmsEnvelopeAeadKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.KmsEnvelopeAeadKey.class;
        ((api.j6.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** m(Z)V */
    public static void m(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c6.KmsEnvelopeAeadKeyManager.$allocate();
        ((api.c6.KmsEnvelopeAeadKeyManager) o0).$init();
        api.b6.Registry.l(o0, arg1);
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.KmsEnvelopeAeadKeyManager$b.$allocate();
        o1 = api.o6.KmsEnvelopeAeadKeyFormat.class;
        ((api.c6.KmsEnvelopeAeadKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lo6/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o6.KeyData$c.REMOTE;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.KmsEnvelopeAeadKeyManager) self).l(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.KmsEnvelopeAeadKey.class);
        ((api.c6.KmsEnvelopeAeadKeyManager) self).n(arg1);
        return;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/M; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.KmsEnvelopeAeadKey.b0(arg1, o0);
        return arg1;
    }

    /** n(Lo6/M;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.o6.KmsEnvelopeAeadKey) arg1).Z();
        i0 = ((api.c6.KmsEnvelopeAeadKeyManager) self).k();
        api.q6.Validators.c(iA1, i0);
        return;
    }
}
