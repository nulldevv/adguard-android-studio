package lowered.com.google.crypto.tink.shaded.protobuf;

/** Writer.java (com.google.crypto.tink.shaded.protobuf.v0$a) */
public final class Writer$a {
    /** [Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object[] $VALUES;
    /** Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object ASCENDING;
    /** Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object DESCENDING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.$allocate();
        o1 = "ASCENDING";
        i2 = 0;
        o2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.Writer$a) o0).$init(o1, i2);
        api.com.google.crypto.tink.shaded.protobuf.Writer$a.ASCENDING = o0;
        o1 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.$allocate();
        o2 = "DESCENDING";
        i3 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.Writer$a) o1).$init(o2, i3);
        api.com.google.crypto.tink.shaded.protobuf.Writer$a.DESCENDING = o1;
        o0 = new api.com.google.crypto.tink.shaded.protobuf.Writer$a[] {(api.com.google.crypto.tink.shaded.protobuf.Writer$a) o0, (api.com.google.crypto.tink.shaded.protobuf.Writer$a) o1};
        api.com.google.crypto.tink.shaded.protobuf.Writer$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.Writer$a.class);
        return arg1;
    }

    /** values()[Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.$VALUES;
        o0 = ((api.arrays.api_com_google_crypto_tink_shaded_protobuf_v0$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Writer$a[].class);
        return o0;
    }
}
