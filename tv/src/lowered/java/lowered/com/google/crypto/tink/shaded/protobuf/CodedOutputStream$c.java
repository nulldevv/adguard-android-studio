package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedOutputStream.java (com.google.crypto.tink.shaded.protobuf.k$c) */
public final class CodedOutputStream$c {

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.io.IOException) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        ((api.java.io.IOException) self).$init(o0, arg1);
        return;
    }
}
