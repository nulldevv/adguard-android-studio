package lowered.com.google.crypto.tink.shaded.protobuf;

/** LazyFieldLite.java (com.google.crypto.tink.shaded.protobuf.E) */
public final class LazyFieldLite {
    /** Lcom/google/crypto/tink/shaded/protobuf/p; */
    public static Object e;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public Object a;
    /** Lcom/google/crypto/tink/shaded/protobuf/p; */
    public Object b;
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public volatile Object c;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public volatile Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
        api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    block = 13; continue;
                case 7:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a;
                        if (o0 == null) { block = 9; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).e();
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a;
                        o2 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).b;
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Parser) o0).a(o1, o2);
                        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c = o0;
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a;
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = o0;
                        block = 12; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c = arg1;
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = o0;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c = arg1;
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
                    return i0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).size();
                    return i0;
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o0).c();
                    return i0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** c(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object c(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
        i1 = 0;
        o1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a = o1;
        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = o1;
        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c = arg1;
        return o0;
    }

    /** e()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                    return o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).a;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    bridge.Runtime.lock(self);
                case 5:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                        if (o0 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = o0;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o0).g();
                        ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).d;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) arg1).c;
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).e();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) arg1).e();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).$equals(arg1);
                    return iA1;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    iA1 = ((api.java.lang.Object) o0).$equals(o1);
                    return iA1;
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) o0).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) arg1).c(o1);
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    return iA1;
                case 12:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) o1).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c(arg1);
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
