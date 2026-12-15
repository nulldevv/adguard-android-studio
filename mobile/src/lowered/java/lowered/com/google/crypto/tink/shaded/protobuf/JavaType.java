package lowered.com.google.crypto.tink.shaded.protobuf;

/** JavaType.java (com.google.crypto.tink.shaded.protobuf.C) */
public final class JavaType {
    /** [Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object[] $VALUES;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object BOOLEAN;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object BYTE_STRING;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object DOUBLE;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object ENUM;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object FLOAT;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object INT;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object LONG;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object MESSAGE;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object STRING;
    /** Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object VOID;
    /** Ljava/lang/Class; */
    public Object boxedType;
    /** Ljava/lang/Object; */
    public Object defaultDefault;
    /** Ljava/lang/Class; */
    public Object type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null, o24 = null, o25 = null;
        int i2 = 0, i4 = 0, i5 = 0, i9 = 0, i12 = 0, i15 = 0, i22 = 0, i25 = 0;
        long l3 = 0L, l7 = 0L;
        o6 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o4 = api.java.lang.Void.class;
        i5 = 0;
        o5 = null;
        o1 = "VOID";
        i2 = 0;
        o2 = null;
        o3 = api.java.lang.Void.class;
        o0 = o6;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o0).$init(o1, i2, o3, o4, o5);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.VOID = o6;
        o1 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o0 = api.java.lang.Integer.TYPE;
        o12 = api.java.lang.Integer.valueOf(i2);
        o8 = "INT";
        i9 = 1;
        o11 = api.java.lang.Integer.class;
        o7 = o1;
        o10 = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o7).$init(o8, i9, o10, o11, o12);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.INT = o1;
        o2 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o16 = api.java.lang.Long.TYPE;
        l3 = 0L;
        o18 = api.java.lang.Long.valueOf(l3);
        o14 = "LONG";
        i15 = 2;
        o17 = api.java.lang.Long.class;
        o13 = o2;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o13).$init(o14, i15, o16, o17, o18);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.LONG = o2;
        o3 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o10 = api.java.lang.Float.TYPE;
        i4 = 0;
        o4 = null;
        o12 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
        o8 = "FLOAT";
        i9 = 3;
        o11 = api.java.lang.Float.class;
        o7 = o3;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o7).$init(o8, i9, o10, o11, o12);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.FLOAT = o3;
        o4 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o16 = api.java.lang.Double.TYPE;
        l7 = 0L;
        o18 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
        o14 = "DOUBLE";
        i15 = 4;
        o17 = api.java.lang.Double.class;
        o13 = o4;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o13).$init(o14, i15, o16, o17, o18);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.DOUBLE = o4;
        o5 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o10 = api.java.lang.Boolean.TYPE;
        o12 = api.java.lang.Boolean.FALSE;
        o8 = "BOOLEAN";
        i9 = 5;
        o11 = api.java.lang.Boolean.class;
        o7 = o5;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o7).$init(o8, i9, o10, o11, o12);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.BOOLEAN = o5;
        o19 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o17 = api.java.lang.String.class;
        o18 = "";
        o14 = "STRING";
        i15 = 6;
        o16 = api.java.lang.String.class;
        o13 = o19;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o13).$init(o14, i15, o16, o17, o18);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.STRING = o19;
        o13 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o11 = api.com.google.crypto.tink.shaded.protobuf.ByteString.class;
        o12 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
        o8 = "BYTE_STRING";
        i9 = 7;
        o10 = api.com.google.crypto.tink.shaded.protobuf.ByteString.class;
        o7 = o13;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o7).$init(o8, i9, o10, o11, o12);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.BYTE_STRING = o13;
        o14 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o11 = api.java.lang.Integer.class;
        i12 = 0;
        o12 = null;
        o8 = "ENUM";
        i9 = 8;
        o7 = o14;
        o10 = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o7).$init(o8, i9, o10, o11, o12);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.ENUM = o14;
        o9 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$allocate();
        o24 = api.java.lang.Object.class;
        i25 = 0;
        o25 = null;
        o21 = "MESSAGE";
        i22 = 9;
        o23 = api.java.lang.Object.class;
        o20 = o9;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) o20).$init(o21, i22, o23, o24, o25);
        api.com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE = o9;
        o0 = o6;
        o6 = o19;
        o7 = o13;
        o8 = o14;
        o0 = new api.com.google.crypto.tink.shaded.protobuf.JavaType[] {(api.com.google.crypto.tink.shaded.protobuf.JavaType) o0, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o1, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o2, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o3, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o4, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o5, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o6, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o7, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o8, (api.com.google.crypto.tink.shaded.protobuf.JavaType) o9};
        api.com.google.crypto.tink.shaded.protobuf.JavaType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).type = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).boxedType = arg4;
        ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).defaultDefault = arg5;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.JavaType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.JavaType.class);
        return arg1;
    }

    /** values()[Lcom/google/crypto/tink/shaded/protobuf/C; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.JavaType.$VALUES;
        o0 = ((api.arrays.api_com_google_crypto_tink_shaded_protobuf_C$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.JavaType[].class);
        return o0;
    }

    /** getBoxedType()Ljava/lang/Class; */
    public static Object getBoxedType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).boxedType;
        return o0;
    }

    /** getDefaultDefault()Ljava/lang/Object; */
    public static Object getDefaultDefault(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).defaultDefault;
        return o0;
    }

    /** getType()Ljava/lang/Class; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).type;
        return o0;
    }

    /** isValidType(Ljava/lang/Class;)Z */
    public static int isValidType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.JavaType) self).type;
        iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA1;
    }
}
