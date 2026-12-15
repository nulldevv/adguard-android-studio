package lowered.k5;

/** HmacParams.java (k5.D) */
public final class HmacParams {
    /** Lk5/D; */
    public static Object DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    public int hash_;
    public int tagSize_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k5.HmacParams.$allocate();
        ((api.k5.HmacParams) o0).$init();
        api.k5.HmacParams.DEFAULT_INSTANCE = o0;
        o1 = api.k5.HmacParams.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        return;
    }

    /** V()Lk5/D; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.k5.HmacParams.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lk5/D;Lk5/A;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.k5.HmacParams) arg1).c0(arg2);
        return;
    }

    /** X(Lk5/D;I)V */
    public static void X(Object arg1, int arg2) throws Throwable {
        ((api.k5.HmacParams) arg1).d0(arg2);
        return;
    }

    /** Y()Lk5/D; */
    public static Object Y() throws Throwable {
        Object o0 = null;
        o0 = api.k5.HmacParams.DEFAULT_INSTANCE;
        return o0;
    }

    /** b0()Lk5/D$b; */
    public static Object b0() throws Throwable {
        Object o0 = null;
        o0 = api.k5.HmacParams.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.k5.HmacParams$b.class);
        return o0;
    }

    /** d0(I)V */
    public static void d0(Object self, int arg1) throws Throwable {
        ((api.k5.HmacParams) self).tagSize_ = arg1;
        return;
    }

    /** Z()Lk5/A; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.HmacParams) self).hash_;
                    o0 = api.k5.HashType.forNumber(i0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.k5.HashType.UNRECOGNIZED;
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

    /** a0()I */
    public static int a0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k5.HmacParams) self).tagSize_;
        return i0;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$U();
        return o0;
    }

    /** c0(Lk5/A;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k5.HashType) arg1).getNumber();
        ((api.k5.HmacParams) self).hash_ = iA1;
        return;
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
                    arg2 = api.k5.HmacParams$a.a;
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
                    arg1 = api.k5.HmacParams.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.k5.HmacParams.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.k5.HmacParams.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.k5.HmacParams.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.k5.HmacParams.PARSER = arg1;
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
                    arg1 = api.k5.HmacParams.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "hash_";
                    arg2 = "tagSize_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000c\u0002\u000b";
                    arg3 = api.k5.HmacParams.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.k5.HmacParams$b.$allocate();
                    ((api.k5.HmacParams$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.k5.HmacParams.$allocate();
                    ((api.k5.HmacParams) arg1).$init();
                    return arg1;
            }
        }
    }
}
