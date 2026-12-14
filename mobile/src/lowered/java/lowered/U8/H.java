package lowered.U8;

/** U8.H */
public final class H {
    public static int a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.lang.Runtime.getRuntime();
        i0 = ((api.java.lang.Runtime) o0).availableProcessors();
        api.U8.H.a = i0;
        return;
    }

    /** a()I */
    public static int a() throws Throwable {
        int i0 = 0;
        i0 = api.U8.H.a;
        return i0;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.System.getProperty(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
