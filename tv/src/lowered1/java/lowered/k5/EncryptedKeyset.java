package lowered.k5;

/** EncryptedKeyset.java (k5.z) */
public final class EncryptedKeyset {
    /** Lk5/z; */
    public static Object DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public Object encryptedKeyset_;
    /** Lk5/J; */
    public Object keysetInfo_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k5.EncryptedKeyset.$allocate();
        ((api.k5.EncryptedKeyset) o0).$init();
        api.k5.EncryptedKeyset.DEFAULT_INSTANCE = o0;
        o1 = api.k5.EncryptedKeyset.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
        ((api.k5.EncryptedKeyset) self).encryptedKeyset_ = o0;
        return;
    }

    /** V()Lk5/z; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lk5/z;Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.k5.EncryptedKeyset) arg1).b0(arg2);
        return;
    }

    /** X(Lk5/z;Lk5/J;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.k5.EncryptedKeyset) arg1).c0(arg2);
        return;
    }

    /** Z()Lk5/z$b; */
    public static Object Z() throws Throwable {
        Object o0 = null;
        o0 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.k5.EncryptedKeyset$b.class);
        return o0;
    }

    /** a0(Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/z; */
    public static Object a0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.M(o0, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.k5.EncryptedKeyset.class);
        return arg1;
    }

    /** Y()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k5.EncryptedKeyset) self).encryptedKeyset_;
        return o0;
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

    /** b0(Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.EncryptedKeyset) self).encryptedKeyset_ = arg1;
        return;
    }

    /** c0(Lk5/J;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.EncryptedKeyset) self).keysetInfo_ = arg1;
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
                    arg2 = api.k5.EncryptedKeyset$a.a;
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
                    arg1 = api.k5.EncryptedKeyset.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.k5.EncryptedKeyset.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.k5.EncryptedKeyset.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.k5.EncryptedKeyset.PARSER = arg1;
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
                    arg1 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "encryptedKeyset_";
                    arg2 = "keysetInfo_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t";
                    arg3 = api.k5.EncryptedKeyset.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.k5.EncryptedKeyset$b.$allocate();
                    ((api.k5.EncryptedKeyset$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.k5.EncryptedKeyset.$allocate();
                    ((api.k5.EncryptedKeyset) arg1).$init();
                    return arg1;
            }
        }
    }
}
