package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.k0$c */
public final class k0$c {
    /** Lcom/google/crypto/tink/shaded/protobuf/k0; */
    public Object i;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.k0$c) self).i = arg1;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.k0$g) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;Lcom/google/crypto/tink/shaded/protobuf/k0$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.k0$c) self).$init(arg1);
        return;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.k0$b.$allocate();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0$c) self).i;
        i2 = 0;
        o2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.k0$b) o0).$init(o1, o2);
        return o0;
    }
}
