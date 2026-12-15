package lowered.com.google.crypto.tink.shaded.protobuf;

/** ByteString.java (com.google.crypto.tink.shaded.protobuf.h$c) */
public final class ByteString$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/Byte; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$g) self).nextByte();
        o0 = api.java.lang.Byte.valueOf(i0);
        return o0;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$c) self).a();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}
