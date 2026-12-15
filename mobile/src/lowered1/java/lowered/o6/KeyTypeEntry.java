package lowered.o6;

/** KeyTypeEntry.java (o6.H) */
public final class KeyTypeEntry {
    public static final int CATALOGUE_NAME_FIELD_NUMBER = 5;
    /** Lo6/H; */
    public static Object DEFAULT_INSTANCE;
    public static final int KEY_MANAGER_VERSION_FIELD_NUMBER = 3;
    public static final int NEW_KEY_ALLOWED_FIELD_NUMBER = 4;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int PRIMITIVE_NAME_FIELD_NUMBER = 1;
    public static final int TYPE_URL_FIELD_NUMBER = 2;
    public String catalogueName_;
    public int keyManagerVersion_;
    public boolean newKeyAllowed_;
    public String primitiveName_;
    public String typeUrl_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o6.KeyTypeEntry.$allocate();
        ((api.o6.KeyTypeEntry) o0).$init();
        api.o6.KeyTypeEntry.DEFAULT_INSTANCE = o0;
        o1 = api.o6.KeyTypeEntry.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = "";
        ((api.o6.KeyTypeEntry) self).primitiveName_ = o0;
        ((api.o6.KeyTypeEntry) self).typeUrl_ = o0;
        ((api.o6.KeyTypeEntry) self).catalogueName_ = o0;
        return;
    }

    /** V()Lo6/H; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.o6.KeyTypeEntry.DEFAULT_INSTANCE;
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

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.o6.KeyTypeEntry$a.a;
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
                    arg1 = api.o6.KeyTypeEntry.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.o6.KeyTypeEntry.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.o6.KeyTypeEntry.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.o6.KeyTypeEntry.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.o6.KeyTypeEntry.PARSER = arg1;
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
                    arg1 = api.o6.KeyTypeEntry.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "primitiveName_";
                    arg2 = "typeUrl_";
                    arg3 = "keyManagerVersion_";
                    o0 = "newKeyAllowed_";
                    o1 = "catalogueName_";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    arg2 = "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u000b\u0004\u0007\u0005\u0208";
                    arg3 = api.o6.KeyTypeEntry.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.o6.KeyTypeEntry$b.$allocate();
                    ((api.o6.KeyTypeEntry$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.o6.KeyTypeEntry.$allocate();
                    ((api.o6.KeyTypeEntry) arg1).$init();
                    return arg1;
            }
        }
    }
}
