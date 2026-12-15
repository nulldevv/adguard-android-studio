package lowered.Q3;

/** OutputStreamHttpResponseSink.kt (Q3.s) */
public final class OutputStreamHttpResponseSink {
    /** Ljava/io/OutputStream; */
    public Object out;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object out) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.Intrinsics.g(out, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q3.OutputStreamHttpResponseSink) self).out = out;
        return;
    }

    /** a([BII)V */
    public static void a(Object self, Object buffer, int offset, int length) throws Throwable {
        Object o0 = null;
        o0 = "buffer";
        api.kotlin.jvm.internal.Intrinsics.g(buffer, o0);
        o0 = ((api.Q3.OutputStreamHttpResponseSink) self).out;
        ((api.java.io.OutputStream) o0).write(buffer, offset, length);
        return;
    }
}
