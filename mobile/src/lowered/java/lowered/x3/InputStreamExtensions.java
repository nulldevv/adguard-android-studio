package lowered.x3;

/** InputStreamExtensions.kt (x3.m) */
public final class InputStreamExtensions {

    /** a(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "encoding";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                case 1:
                    try {
                        o0 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o0).$init(arg1, arg2);
                        arg1 = api.q7.ReadWrite$o.f(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.x3.Commons.a();
                    o0 = "The error occurred while reading the input stream";
                    ((api.C3.Logger) arg2).error(o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
