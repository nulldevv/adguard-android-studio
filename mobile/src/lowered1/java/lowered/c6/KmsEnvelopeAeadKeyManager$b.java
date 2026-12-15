package lowered.c6;

/** KmsEnvelopeAeadKeyManager.java (c6.F$b) */
public final class KmsEnvelopeAeadKeyManager$b {
    /** Lc6/F; */
    public Object b;

    /** <init>(Lc6/F;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.KmsEnvelopeAeadKeyManager$b) self).b = arg1;
        ((api.j6.KeyTypeManager$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.KmsEnvelopeAeadKeyFormat.class);
        arg1 = ((api.c6.KmsEnvelopeAeadKeyManager$b) self).f(arg1);
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.KmsEnvelopeAeadKeyManager$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.KmsEnvelopeAeadKeyFormat.class);
        ((api.c6.KmsEnvelopeAeadKeyManager$b) self).h(arg1);
        return;
    }

    /** f(Lo6/N;)Lo6/M; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.o6.KmsEnvelopeAeadKey.a0();
        arg1 = ((api.o6.KmsEnvelopeAeadKey$b) o0).y(arg1);
        o0 = ((api.c6.KmsEnvelopeAeadKeyManager$b) self).b;
        i0 = ((api.c6.KmsEnvelopeAeadKeyManager) o0).k();
        arg1 = ((api.o6.KmsEnvelopeAeadKey$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.KmsEnvelopeAeadKey.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/N; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        arg1 = api.o6.KmsEnvelopeAeadKeyFormat.a0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/N;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.KmsEnvelopeAeadKeyFormat) arg1).Y();
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.o6.KmsEnvelopeAeadKeyFormat) arg1).Z();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "invalid key format: missing KEK URI or DEK template";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
