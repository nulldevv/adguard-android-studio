package lowered.F2;

/** F2.s */
public final class s {
    /** LF2/s; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object b;
    /** LB6/a; */
    public static volatile Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.F2.s.$allocate();
        ((api.F2.s) o0).$init();
        api.F2.s.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.F2.s.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LB6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F2.s.c;
        return o0;
    }

    /** b(LB6/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.F2.s.b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.F2.s.c;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.F2.s.c = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 9; continue;
                case 5:
                    if (o1 != arg1) { block = 8; continue; }
                case 6:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    try {
                        arg1 = "A logging dispatcher source is already installed; the kit installs one source per process";
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                        ((api.java.lang.IllegalStateException) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
