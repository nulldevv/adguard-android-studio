package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.n0 */
public final class n0 {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing).";
        ((api.java.lang.RuntimeException) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.n0) self).e = arg1;
        return;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.B.$allocate();
        o1 = ((api.java.lang.Throwable) self).getMessage();
        ((api.com.google.crypto.tink.shaded.protobuf.B) o0).$init(o1);
        return o0;
    }
}
