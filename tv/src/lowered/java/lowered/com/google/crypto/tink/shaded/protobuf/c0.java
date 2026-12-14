package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.c0 */
public final class c0 {
    /** [Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object[] $VALUES;
    /** Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object PROTO2;
    /** Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object PROTO3;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.c0.$allocate();
        o1 = "PROTO2";
        i2 = 0;
        o2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.c0) o0).$init(o1, i2);
        api.com.google.crypto.tink.shaded.protobuf.c0.PROTO2 = o0;
        o1 = api.com.google.crypto.tink.shaded.protobuf.c0.$allocate();
        o2 = "PROTO3";
        i3 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.c0) o1).$init(o2, i3);
        api.com.google.crypto.tink.shaded.protobuf.c0.PROTO3 = o1;
        o0 = new api.com.google.crypto.tink.shaded.protobuf.c0[] {(api.com.google.crypto.tink.shaded.protobuf.c0) o0, (api.com.google.crypto.tink.shaded.protobuf.c0) o1};
        api.com.google.crypto.tink.shaded.protobuf.c0.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.c0.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.c0.class);
        return arg1;
    }

    /** values()[Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.c0.$VALUES;
        o0 = ((api.arrays.api_com_google_crypto_tink_shaded_protobuf_c0$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.c0[].class);
        return o0;
    }
}
