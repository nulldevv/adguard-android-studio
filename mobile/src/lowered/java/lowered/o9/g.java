package lowered.o9;

/** o9.g */
public final class g {
    /** Lo9/b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.o9.g.a();
                        api.o9.g.a = o0;
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 4; continue;
                case 2:
                    o0 = caughtError;
                    o1 = "Unexpected failure while binding MarkerFactory";
                    api.q9.l.d(o1, o0);
                    block = 4; continue;
                case 3:
                    o0 = api.q9.b.$allocate();
                    ((api.q9.b) o0).$init();
                    api.o9.g.a = o0;
                case 4:
                    return;
            }
        }
    }

    /** a()Lo9/b; */
    public static Object a() throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.r9.c.b();
                        o0 = ((api.r9.c) o0).a();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.r9.c.b;
                    o0 = ((api.r9.c) o0).a();
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Lo9/f; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o9.g.a;
        arg1 = ((api.o9.b) o0).a(arg1);
        return arg1;
    }
}
