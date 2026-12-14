package lowered.r8;

/** r8.g */
public final class g {
    /** Lr8/b; */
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
                        o0 = api.r8.g.a();
                        api.r8.g.a = o0;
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
                    api.t8.l.d(o1, o0);
                    block = 4; continue;
                case 3:
                    o0 = api.t8.b.$allocate();
                    ((api.t8.b) o0).$init();
                    api.r8.g.a = o0;
                case 4:
                    return;
            }
        }
    }

    /** a()Lr8/b; */
    public static Object a() throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.u8.c.b();
                        o0 = ((api.u8.c) o0).a();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.u8.c.b;
                    o0 = ((api.u8.c) o0).a();
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Lr8/f; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.r8.g.a;
        arg1 = ((api.r8.b) o0).a(arg1);
        return arg1;
    }
}
