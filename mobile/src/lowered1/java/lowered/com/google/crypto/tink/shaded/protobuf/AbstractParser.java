package lowered.com.google.crypto.tink.shaded.protobuf;

/** AbstractParser.java (com.google.crypto.tink.shaded.protobuf.b) */
public final class AbstractParser {
    /** Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        api.com.google.crypto.tink.shaded.protobuf.AbstractParser.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractParser) self).e(arg1, arg2);
        return arg1;
    }

    /** c(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) arg1).isInitialized();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractParser) self).d(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) o0).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).k(arg1);
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/n0; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).l();
                    return arg1;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractParser) self).f(arg1, arg2);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractParser) self).c(arg1);
        return arg1;
    }

    /** f(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).q();
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.Parser) self).b(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).a(i0);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg1).k(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
