package lowered.x3;

/** x3.s */
public final class s {

    /** a(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "encoding";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.String) arg2).getBytes(arg3);
                    arg3 = "getBytes(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    ((api.java.io.OutputStream) arg1).write(arg2);
                case 2:
                    return;
            }
        }
    }
}
