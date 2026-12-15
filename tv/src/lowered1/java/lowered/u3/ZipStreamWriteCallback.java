package lowered.u3;

/** ZipStreamWriteCallback.kt (u3.g) */
public final class ZipStreamWriteCallback {
    /** Ljava/io/OutputStream; */
    public Object outputStream;
    public long totalBytesWritten;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object outputStream) throws Throwable {
        Object o0 = null;
        o0 = "outputStream";
        api.kotlin.jvm.internal.Intrinsics.f(outputStream, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u3.ZipStreamWriteCallback) self).outputStream = outputStream;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.u3.ZipStreamWriteCallback) self).totalBytesWritten;
        return l0;
    }

    /** write([BI)V */
    public static void write(Object self, Object data, int size) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L, lA1 = 0L;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        o0 = ((api.u3.ZipStreamWriteCallback) self).outputStream;
        i1 = 0;
        o1 = null;
        ((api.java.io.OutputStream) o0).write(data, i1, size);
        l0 = ((api.u3.ZipStreamWriteCallback) self).totalBytesWritten;
        lA1 = (long) size;
        l0 = l0 + lA1;
        ((api.u3.ZipStreamWriteCallback) self).totalBytesWritten = l0;
        return;
    }
}
