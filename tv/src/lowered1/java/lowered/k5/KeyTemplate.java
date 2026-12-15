package lowered.k5;

/** KeyTemplate.java (k5.G) */
public final class KeyTemplate {
    /** Lk5/G; */
    public static Object DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    public int outputPrefixType_;
    public String typeUrl_;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public Object value_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k5.KeyTemplate.$allocate();
        ((api.k5.KeyTemplate) o0).$init();
        api.k5.KeyTemplate.DEFAULT_INSTANCE = o0;
        o1 = api.k5.KeyTemplate.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = "";
        ((api.k5.KeyTemplate) self).typeUrl_ = o0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
        ((api.k5.KeyTemplate) self).value_ = o0;
        return;
    }

    /** V()Lk5/G; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lk5/G;Ljava/lang/String;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeyTemplate) arg1).f0(arg2);
        return;
    }

    /** X(Lk5/G;Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeyTemplate) arg1).h0(arg2);
        return;
    }

    /** Y(Lk5/G;Lk5/O;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeyTemplate) arg1).e0(arg2);
        return;
    }

    /** Z()Lk5/G; */
    public static Object Z() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
        return o0;
    }

    /** d0()Lk5/G$b; */
    public static Object d0() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.k5.KeyTemplate$b.class);
        return o0;
    }

    /** f0(Ljava/lang/String;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.KeyTemplate) self).typeUrl_ = arg1;
        return;
    }

    /** h0(Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.KeyTemplate) self).value_ = arg1;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$z();
        return o0;
    }

    /** a0()Lk5/O; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.KeyTemplate) self).outputPrefixType_;
                    o0 = api.k5.OutputPrefixType.forNumber(i0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.k5.OutputPrefixType.UNRECOGNIZED;
                case 2:
                    return o0;
            }
        }
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$U();
        return o0;
    }

    /** b0()Ljava/lang/String; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k5.KeyTemplate) self).typeUrl_;
        return o0;
    }

    /** c0()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k5.KeyTemplate) self).value_;
        return o0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** e0(Lk5/O;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k5.OutputPrefixType) arg1).getNumber();
        ((api.k5.KeyTemplate) self).outputPrefixType_ = iA1;
        return;
    }

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.k5.KeyTemplate$a.a;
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
                    arg1 = api.k5.KeyTemplate.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.k5.KeyTemplate.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.k5.KeyTemplate.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.k5.KeyTemplate.PARSER = arg1;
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
                    arg1 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "typeUrl_";
                    arg2 = "value_";
                    arg3 = "outputPrefixType_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    arg2 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\n\u0003\u000c";
                    arg3 = api.k5.KeyTemplate.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.k5.KeyTemplate$b.$allocate();
                    ((api.k5.KeyTemplate$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.k5.KeyTemplate.$allocate();
                    ((api.k5.KeyTemplate) arg1).$init();
                    return arg1;
            }
        }
    }
}
