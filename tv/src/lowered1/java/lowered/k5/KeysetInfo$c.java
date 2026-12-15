package lowered.k5;

/** KeysetInfo.java (k5.J$c) */
public final class KeysetInfo$c {
    /** Lk5/J$c; */
    public static Object DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public int keyId_;
    public int outputPrefixType_;
    public int status_;
    public String typeUrl_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k5.KeysetInfo$c.$allocate();
        ((api.k5.KeysetInfo$c) o0).$init();
        api.k5.KeysetInfo$c.DEFAULT_INSTANCE = o0;
        o1 = api.k5.KeysetInfo$c.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = "";
        ((api.k5.KeysetInfo$c) self).typeUrl_ = o0;
        return;
    }

    /** V()Lk5/J$c; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeysetInfo$c.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lk5/J$c;Ljava/lang/String;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeysetInfo$c) arg1).f0(arg2);
        return;
    }

    /** X(Lk5/J$c;Lk5/O;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeysetInfo$c) arg1).d0(arg2);
        return;
    }

    /** Y(Lk5/J$c;Lk5/F;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeysetInfo$c) arg1).e0(arg2);
        return;
    }

    /** Z(Lk5/J$c;I)V */
    public static void Z(Object arg1, int arg2) throws Throwable {
        ((api.k5.KeysetInfo$c) arg1).c0(arg2);
        return;
    }

    /** b0()Lk5/J$c$a; */
    public static Object b0() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeysetInfo$c.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.k5.KeysetInfo$c$a.class);
        return o0;
    }

    /** c0(I)V */
    public static void c0(Object self, int arg1) throws Throwable {
        ((api.k5.KeysetInfo$c) self).keyId_ = arg1;
        return;
    }

    /** d0(Lk5/O;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k5.OutputPrefixType) arg1).getNumber();
        ((api.k5.KeysetInfo$c) self).outputPrefixType_ = iA1;
        return;
    }

    /** e0(Lk5/F;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k5.KeyStatusType) arg1).getNumber();
        ((api.k5.KeysetInfo$c) self).status_ = iA1;
        return;
    }

    /** f0(Ljava/lang/String;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.KeysetInfo$c) self).typeUrl_ = arg1;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$z();
        return o0;
    }

    /** a0()I */
    public static int a0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k5.KeysetInfo$c) self).keyId_;
        return i0;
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
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.k5.KeysetInfo$a.a;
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
                    arg1 = api.k5.KeysetInfo$c.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.k5.KeysetInfo$c.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.k5.KeysetInfo$c.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.k5.KeysetInfo$c.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.k5.KeysetInfo$c.PARSER = arg1;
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
                    arg1 = api.k5.KeysetInfo$c.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "typeUrl_";
                    arg2 = "status_";
                    arg3 = "keyId_";
                    o0 = "outputPrefixType_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3, (api.java.lang.Object) o0};
                    arg2 = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u000c\u0003\u000b\u0004\u000c";
                    arg3 = api.k5.KeysetInfo$c.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.k5.KeysetInfo$c$a.$allocate();
                    ((api.k5.KeysetInfo$c$a) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.k5.KeysetInfo$c.$allocate();
                    ((api.k5.KeysetInfo$c) arg1).$init();
                    return arg1;
            }
        }
    }
}
