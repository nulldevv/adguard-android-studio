package lowered.com.google.crypto.tink.shaded.protobuf;

/** GeneratedMessageLite.java (com.google.crypto.tink.shaded.protobuf.y) */
public abstract class GeneratedMessageLite {
    public static final int MEMOIZED_SERIALIZED_SIZE_MASK = 2147483647;
    public static final int MUTABLE_FLAG_MASK = -2147483648;
    public static final int UNINITIALIZED_HASH_CODE = 0;
    public static final int UNINITIALIZED_SERIALIZED_SIZE = 2147483647;
    /** Ljava/util/Map; */
    public static Object defaultInstanceMap;
    public int memoizedSerializedSize;
    /** Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public Object unknownFields;

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object w(Object arg1, Object arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.defaultInstanceMap = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).$init();
        i0 = -1;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize = i0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.c();
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).unknownFields = o0;
        return;
    }

    /** C(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(arg2, arg3);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    iA1 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    iA1 = (arg1 instanceof api.java.lang.Error ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Error.class);
                    throw (Throwable) arg1;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Unexpected exception thrown by generated accessor method.";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = caughtError;
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Couldn\'t use Java reflection to implement protocol message reflection.";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** D(Lcom/google/crypto/tink/shaded/protobuf/y;Z)Z */
    public static int D(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.GET_MEMOIZED_IS_INITIALIZED;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).u(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Byte.class);
                    i0 = ((api.java.lang.Byte) o0).byteValue();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(arg1);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).c(arg1);
                    if (arg2 == 0) { block = 9; continue; }
                case 5:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.SET_MEMOIZED_IS_INITIALIZED;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o1 = arg1;
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).v(oA1, o1);
                case 9:
                    return i0;
            }
        }
    }

    /** H(Lcom/google/crypto/tink/shaded/protobuf/A$i;)Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object H(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    block = 3; continue;
                case 2:
                    i0 = i0 * 2;
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) arg1).B(i0);
                    return arg1;
            }
        }
    }

    /** J(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** L(Lcom/google/crypto/tink/shaded/protobuf/y;Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object L(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.P(arg1, arg2, arg3);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.o(arg1);
        return arg1;
    }

    /** M(Lcom/google/crypto/tink/shaded/protobuf/y;Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object M(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.f(arg2);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Q(arg1, arg2, arg3);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.o(arg1);
        return arg1;
    }

    /** O(Lcom/google/crypto/tink/shaded/protobuf/y;[BLcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object O(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg2);
        i1 = 0;
        o1 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.R(arg1, arg2, i1, i0, arg3);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.o(arg1);
        return arg1;
    }

    /** P(Lcom/google/crypto/tink/shaded/protobuf/y;Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object P(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg2).r();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Q(arg1, arg2, arg3);
                    iA2 = 0;
                    arg3 = null;
                case 1:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg2).a(iA2);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg2 = caughtError;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q(Lcom/google/crypto/tink/shaded/protobuf/y;Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).K();
                case 1:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(arg1);
                        arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.P(arg2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).f(arg1, arg2, arg3);
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).b(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg2 = caughtError;
                    block = 10; continue;
                case 5:
                    arg2 = caughtError;
                    block = 13; continue;
                case 6:
                    arg2 = caughtError;
                    block = 14; continue;
                case 7:
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    iA1 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.class);
                    throw (Throwable) arg1;
                case 9:
                    throw (Throwable) arg1;
                case 10:
                    arg3 = ((api.java.lang.Throwable) arg2).getCause();
                    iA2 = (arg3 instanceof api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.java.lang.Throwable) arg2).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.class);
                    throw (Throwable) arg1;
                case 12:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg3).$init$2(arg2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg3).k(arg1);
                    throw (Throwable) arg1;
                case 13:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) arg2).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
                case 14:
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).a();
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg3).$init$2(arg2);
                    arg2 = arg3;
                case 16:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** R(Lcom/google/crypto/tink/shaded/protobuf/y;[BIILcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object R(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).K();
                case 1:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                        o6 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(arg1);
                        i4 = arg3 + arg4;
                        o5 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b.$allocate();
                        ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o5).$init(arg5);
                        o0 = o6;
                        o1 = arg1;
                        o2 = arg2;
                        i3 = arg3;
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).d(o1, o2, i3, i4, o5);
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o6).b(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg2 = caughtError;
                    block = 7; continue;
                case 4:
                    arg2 = caughtError;
                    block = 10; continue;
                case 5:
                    arg2 = caughtError;
                    block = 11; continue;
                case 6:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
                case 7:
                    oA2 = ((api.java.lang.Throwable) arg2).getCause();
                    arg3 = (oA2 instanceof api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException ? 1 : 0);
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.java.lang.Throwable) arg2).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.class);
                    throw (Throwable) arg1;
                case 9:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) oA2).$init$2(arg2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) oA2).k(arg1);
                    throw (Throwable) arg1;
                case 10:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) arg2).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
                case 11:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).a();
                    if (arg3 == 0) { block = 13; continue; }
                case 12:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) oA2).$init$2(arg2);
                    arg2 = oA2;
                case 13:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) arg2).k(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** S(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/y;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg2).G();
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.defaultInstanceMap;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** o(Lcom/google/crypto/tink/shaded/protobuf/y;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).isInitialized();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).l();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) o0).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).k(arg1);
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** x()Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object x() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ProtobufArrayList.c();
        return o0;
    }

    /** y(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.defaultInstanceMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.java.lang.Class) arg1).getName();
                        o1 = ((api.java.lang.Class) arg1).getClassLoader();
                        i2 = 1;
                        api.java.lang.Class.forName(o0, i2, o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.defaultInstanceMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Class initialization cannot fail.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 4:
                    if (o0 != null) { block = 8; continue; }
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.k(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).z();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.defaultInstanceMap;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    return o0;
            }
        }
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).memoizedHashCode;
        return i0;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).A();
                    if (i0 != 0) { block = 2; continue; }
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

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize;
                    i1 = -2147483648;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 2; continue; }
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

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(self);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).b(self);
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).G();
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize;
        i1 = 0x7fffffff;
        i0 = i0 & i1;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize = i0;
        return;
    }

    /** I()Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.NEW_BUILDER;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a.class);
        return o0;
    }

    /** K()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.NEW_MUTABLE_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
        return o0;
    }

    /** T(I)V */
    public static void T(Object self, int arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).memoizedHashCode = arg1;
        return;
    }

    /** U()Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.NEW_BUILDER;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a.class);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o0).v(self);
        return o0;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).z();
        return o0;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).U();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).j(o0);
        return i0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).I();
        return o0;
    }

    /** e()Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.GET_PARSER;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Parser.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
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
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    if (o1 == o2) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(self);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).g(self, arg1);
                    return iA1;
            }
        }
    }

    /** f(Lcom/google/crypto/tink/shaded/protobuf/k;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(self);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter.P(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).e(self, arg1);
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).r();
                    return i0;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).B();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).r();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).T(i0);
                case 4:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).A();
                    return i0;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize;
        i1 = 0x7fffffff;
        i0 = i0 & i1;
        return i0;
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        i0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.D(self, i0);
        return i0;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).E();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).s(arg1);
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    return iA1;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "serialized size must be non-negative, was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).i();
                    i1 = 0x7fffffff;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).i();
                    return iA1;
                case 6:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).s(arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).m(iA1);
                    return iA1;
            }
        }
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize;
                    i1 = -2147483648;
                    i0 = i0 & i1;
                    i1 = 0x7fffffff;
                    arg1 = arg1 & i1;
                    arg1 = arg1 | i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).memoizedSerializedSize = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "serialized size must be non-negative, was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n()Ljava/lang/Object; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.BUILD_MESSAGE_INFO;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        return o0;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).memoizedHashCode = i0;
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x7fffffff;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).m(i0);
        return;
    }

    /** r()I */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(self);
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).j(self);
        return i0;
    }

    /** s(Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int s(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) arg1).d(self);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).h(self);
                    return iA1;
                case 2:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).h(self);
                    return iA1;
            }
        }
    }

    /** t()Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.NEW_BUILDER;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a.class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Object) self).$parent$$toString();
        o0 = api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.f(self, o0);
        return o0;
    }

    /** u(Lcom/google/crypto/tink/shaded/protobuf/y$f;)Ljava/lang/Object; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).w(arg1, o0, o0);
        return arg1;
    }

    /** v(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).w(arg1, arg2, o0);
        return arg1;
    }

    /** z()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$f.GET_DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).u(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
        return o0;
    }
}
