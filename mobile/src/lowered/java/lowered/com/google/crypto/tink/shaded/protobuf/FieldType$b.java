package lowered.com.google.crypto.tink.shaded.protobuf;

/** FieldType.java (com.google.crypto.tink.shaded.protobuf.v$b) */
public final class FieldType$b {
    /** [Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object[] $VALUES;
    /** Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object MAP;
    /** Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object PACKED_VECTOR;
    /** Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object SCALAR;
    /** Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object VECTOR;
    public boolean isList;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$allocate();
        o1 = "SCALAR";
        i2 = 0;
        o2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o0).$init(o1, i2, i2);
        api.com.google.crypto.tink.shaded.protobuf.FieldType$b.SCALAR = o0;
        o1 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$allocate();
        o3 = "VECTOR";
        i4 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o1).$init(o3, i4, i4);
        api.com.google.crypto.tink.shaded.protobuf.FieldType$b.VECTOR = o1;
        o3 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$allocate();
        o5 = "PACKED_VECTOR";
        i6 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o3).$init(o5, i6, i4);
        api.com.google.crypto.tink.shaded.protobuf.FieldType$b.PACKED_VECTOR = o3;
        o4 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$allocate();
        o5 = "MAP";
        i6 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o4).$init(o5, i6, i2);
        api.com.google.crypto.tink.shaded.protobuf.FieldType$b.MAP = o4;
        o0 = new api.com.google.crypto.tink.shaded.protobuf.FieldType$b[] {(api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o0, (api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o1, (api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o3, (api.com.google.crypto.tink.shaded.protobuf.FieldType$b) o4};
        api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) self).isList = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FieldType$b.class);
        return arg1;
    }

    /** values()[Lcom/google/crypto/tink/shaded/protobuf/v$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldType$b.$VALUES;
        o0 = ((api.arrays.api_com_google_crypto_tink_shaded_protobuf_v$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.FieldType$b[].class);
        return o0;
    }

    /** isList()Z */
    public static int isList(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldType$b) self).isList;
        return i0;
    }
}
