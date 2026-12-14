package lowered.f4;

/** f4.b */
public final class b {
    /** Ln4/h; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;

    /** <init>(Ln4/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "migrationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.f4.b) self).a = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.f4.b) self).b = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f4.b) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.f4.b) self).a;
                        ((api.n4.h) o1).a();
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
