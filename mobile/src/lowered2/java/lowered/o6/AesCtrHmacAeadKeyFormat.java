package lowered.o6;

/** AesCtrHmacAeadKeyFormat.java (o6.e) */
public final class AesCtrHmacAeadKeyFormat {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    /** Lo6/e; */
    public static Object DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    /** Lo6/j; */
    public Object aesCtrKeyFormat_;
    /** Lo6/C; */
    public Object hmacKeyFormat_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o6.AesCtrHmacAeadKeyFormat.$allocate();
        ((api.o6.AesCtrHmacAeadKeyFormat) o0).$init();
        api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE = o0;
        o1 = api.o6.AesCtrHmacAeadKeyFormat.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        return;
    }

    /** V()Lo6/e; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lo6/e;Lo6/j;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.o6.AesCtrHmacAeadKeyFormat) arg1).c0(arg2);
        return;
    }

    /** X(Lo6/e;Lo6/C;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.o6.AesCtrHmacAeadKeyFormat) arg1).d0(arg2);
        return;
    }

    /** a0()Lo6/e$b; */
    public static Object a0() throws Throwable {
        Object o0 = null;
        o0 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.o6.AesCtrHmacAeadKeyFormat$b.class);
        return o0;
    }

    /** b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/e; */
    public static Object b0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.L(o0, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.o6.AesCtrHmacAeadKeyFormat.class);
        return arg1;
    }

    /** Y()Lo6/j; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.AesCtrHmacAeadKeyFormat) self).aesCtrKeyFormat_;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.o6.AesCtrKeyFormat.Y();
                case 2:
                    return o0;
            }
        }
    }

    /** Z()Lo6/C; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.AesCtrHmacAeadKeyFormat) self).hmacKeyFormat_;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.o6.HmacKeyFormat.Y();
                case 2:
                    return o0;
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

    /** c0(Lo6/j;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.o6.AesCtrHmacAeadKeyFormat) self).aesCtrKeyFormat_ = arg1;
        return;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** d0(Lo6/C;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.o6.AesCtrHmacAeadKeyFormat) self).hmacKeyFormat_ = arg1;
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
                    arg2 = api.o6.AesCtrHmacAeadKeyFormat$a.a;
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
                    arg1 = api.o6.AesCtrHmacAeadKeyFormat.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.o6.AesCtrHmacAeadKeyFormat.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.o6.AesCtrHmacAeadKeyFormat.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.o6.AesCtrHmacAeadKeyFormat.PARSER = arg1;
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
                    arg1 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "aesCtrKeyFormat_";
                    arg2 = "hmacKeyFormat_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t";
                    arg3 = api.o6.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.o6.AesCtrHmacAeadKeyFormat$b.$allocate();
                    ((api.o6.AesCtrHmacAeadKeyFormat$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.o6.AesCtrHmacAeadKeyFormat.$allocate();
                    ((api.o6.AesCtrHmacAeadKeyFormat) arg1).$init();
                    return arg1;
            }
        }
    }
}
