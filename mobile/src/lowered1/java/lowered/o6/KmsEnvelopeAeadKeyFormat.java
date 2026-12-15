package lowered.o6;

/** KmsEnvelopeAeadKeyFormat.java (o6.N) */
public final class KmsEnvelopeAeadKeyFormat {
    /** Lo6/N; */
    public static Object DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    /** Lo6/G; */
    public Object dekTemplate_;
    public String kekUri_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o6.KmsEnvelopeAeadKeyFormat.$allocate();
        ((api.o6.KmsEnvelopeAeadKeyFormat) o0).$init();
        api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE = o0;
        o1 = api.o6.KmsEnvelopeAeadKeyFormat.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = "";
        ((api.o6.KmsEnvelopeAeadKeyFormat) self).kekUri_ = o0;
        return;
    }

    /** V()Lo6/N; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
        return o0;
    }

    /** W()Lo6/N; */
    public static Object W() throws Throwable {
        Object o0 = null;
        o0 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
        return o0;
    }

    /** a0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/N; */
    public static Object a0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.L(o0, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.o6.KmsEnvelopeAeadKeyFormat.class);
        return arg1;
    }

    /** X()Lo6/G; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.KmsEnvelopeAeadKeyFormat) self).dekTemplate_;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.o6.KeyTemplate.Z();
                case 2:
                    return o0;
            }
        }
    }

    /** Y()Ljava/lang/String; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.KmsEnvelopeAeadKeyFormat) self).kekUri_;
        return o0;
    }

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.KmsEnvelopeAeadKeyFormat) self).dekTemplate_;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$z();
        return o0;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$U();
        return o0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.o6.KmsEnvelopeAeadKeyFormat$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 0;
                    arg2 = null;
                    switch (iA1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    return arg2;
                case 3:
                    iA1 = 1;
                    arg1 = api.java.lang.Byte.valueOf(iA1);
                    return arg1;
                case 4:
                    arg1 = api.o6.KmsEnvelopeAeadKeyFormat.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.o6.KmsEnvelopeAeadKeyFormat.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.o6.KmsEnvelopeAeadKeyFormat.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.o6.KmsEnvelopeAeadKeyFormat.PARSER = arg1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(arg2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "kekUri_";
                    arg2 = "dekTemplate_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\t";
                    arg3 = api.o6.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.o6.KmsEnvelopeAeadKeyFormat$b.$allocate();
                    ((api.o6.KmsEnvelopeAeadKeyFormat$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.o6.KmsEnvelopeAeadKeyFormat.$allocate();
                    ((api.o6.KmsEnvelopeAeadKeyFormat) arg1).$init();
                    return arg1;
            }
        }
    }
}
