package lowered.com.google.crypto.tink.shaded.protobuf;

/** LazyField.java (com.google.crypto.tink.shaded.protobuf.D) */
public final class LazyField {
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public Object f;

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) self).f();
        iA1 = ((api.java.lang.Object) o0).$equals(arg1);
        return iA1;
    }

    /** f()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) self).f;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) self).c(o0);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) self).f();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) self).f();
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
