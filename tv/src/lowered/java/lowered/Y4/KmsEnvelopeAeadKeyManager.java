package lowered.Y4;

/** KmsEnvelopeAeadKeyManager.java (Y4.F) */
public final class KmsEnvelopeAeadKeyManager {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.KmsEnvelopeAeadKeyManager$a.$allocate();
        o1 = api.X4.Aead.class;
        ((api.Y4.KmsEnvelopeAeadKeyManager$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.PrimitiveFactory[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.KmsEnvelopeAeadKey.class;
        ((api.f5.KeyTypeManager) self).$init(o0, o1);
        return;
    }

    /** m(Z)V */
    public static void m(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.KmsEnvelopeAeadKeyManager.$allocate();
        ((api.Y4.KmsEnvelopeAeadKeyManager) o0).$init();
        api.X4.Registry.l(o0, arg1);
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.KmsEnvelopeAeadKeyManager$b.$allocate();
        o1 = api.k5.KmsEnvelopeAeadKeyFormat.class;
        ((api.Y4.KmsEnvelopeAeadKeyManager$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lk5/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.REMOTE;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.KmsEnvelopeAeadKeyManager) self).l(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.KmsEnvelopeAeadKey.class);
        ((api.Y4.KmsEnvelopeAeadKeyManager) self).n(arg1);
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

    /** l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/M; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.k5.KmsEnvelopeAeadKey.b0(arg1, o0);
        return arg1;
    }

    /** n(Lk5/M;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.k5.KmsEnvelopeAeadKey) arg1).Z();
        i0 = ((api.Y4.KmsEnvelopeAeadKeyManager) self).k();
        api.m5.Validators.c(iA1, i0);
        return;
    }
}
