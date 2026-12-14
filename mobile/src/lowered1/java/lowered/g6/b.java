package lowered.g6;

/** g6.b */
public final class b {
    /** Ljava/util/logging/Logger; */
    public static Object a;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g6.b.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        api.g6.b.a = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        api.g6.b.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/Boolean; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "org.conscrypt.Conscrypt";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = "isBoringSslFIPSBuild";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o2, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.g6.b.a;
                    o1 = "Conscrypt is not available or does not support checking for FIPS build.";
                    ((api.java.util.logging.Logger) o0).info(o1);
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
            }
        }
    }

    /** b()Z */
    public static int b() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.g6.b.a();
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** c()Z */
    public static int c() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.g6.a.a();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.g6.b.b;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
