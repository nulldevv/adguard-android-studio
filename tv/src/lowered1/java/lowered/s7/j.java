package lowered.s7;

/** s7.j */
public final class j {
    /** [B */
    public static byte[] a;
    /** Ljava/nio/ByteBuffer; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.s7.j.a = o0;
        o0 = api.java.nio.ByteBuffer.wrap(o0);
        api.s7.j.b = o0;
        return;
    }

    /** a([B)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.s7.y.e(arg1);
        return iA0;
    }

    /** b([B)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.String.$allocate();
                        o1 = "UTF-8";
                        ((api.java.lang.String) o0).$init$2(arg1, o1);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "UTF-8 not supported?";
                    ((api.java.lang.RuntimeException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
