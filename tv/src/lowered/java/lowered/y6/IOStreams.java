package lowered.y6;

/** IOStreams.kt (y6.b) */
public final class IOStreams {

    /** a(Ljava/io/InputStream;Ljava/io/OutputStream;I)J */
    public static long a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, oA2 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    oA2 = new byte[arg3];
                    i0 = ((api.java.io.InputStream) arg1).read(oA2);
                    l1 = 0L;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    i3 = 0;
                    o3 = null;
                    ((api.java.io.OutputStream) arg2).write(oA2, i3, i0);
                    l3 = (long) i0;
                    l1 = l1 + l3;
                    i0 = ((api.java.io.InputStream) arg1).read(oA2);
                    block = 1; continue;
                case 3:
                    return l1;
            }
        }
    }

    /** b(Ljava/io/InputStream;Ljava/io/OutputStream;IILjava/lang/Object;)J */
    public static long b(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 8192;
                case 2:
                    lA0 = api.y6.IOStreams.a(arg1, arg2, arg3);
                    return lA0;
            }
        }
    }

    /** c(Ljava/io/InputStream;)[B */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.io.ByteArrayOutputStream.$allocate();
        i1 = ((api.java.io.InputStream) arg1).available();
        i2 = 8192;
        i1 = api.java.lang.Math.max(i2, i1);
        ((api.java.io.ByteArrayOutputStream) o0).$init(i1);
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.y6.IOStreams.b(arg1, o0, i3, i1, o2);
        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
        o0 = "toByteArray(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }
}
