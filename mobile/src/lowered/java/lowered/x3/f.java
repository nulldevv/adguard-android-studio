package lowered.x3;

/** x3.f */
public final class f {

    /** a(Ljava/io/Closeable;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.x3.h.a();
                    o1 = "Suppressing an error while closing a Closeable\n";
                    ((api.C3.n) o0).debug(o1, arg1);
                case 4:
                    return;
            }
        }
    }
}
