package lowered.q1;

/** q1.f$a */
public final class f$a {
    /** Lq1/f; */
    public Object e;

    /** <init>(Lq1/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.q1.f$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.q1.f$a) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.q1.f.S();
                        o1 = "Initializing database adapter...";
                        ((api.F2.n) o0).info(o1);
                        o0 = ((api.q1.f$a) self).e;
                        api.q1.f.J(o0);
                        o0 = ((api.q1.f$a) self).e;
                        api.q1.f.B(o0);
                        o0 = api.q1.f.S();
                        o1 = "Database adapter initialized";
                        ((api.F2.n) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.q1.f$a) self).e;
                    o0 = api.q1.f.T(o0);
                    ((api.p2.j) o0).c();
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                case 3:
                    try {
                        o1 = api.q1.f.S();
                        o2 = "Database adapter initialization failed";
                        ((api.F2.n) o1).error(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    return;
                case 6:
                    o0 = caughtError;
                    o1 = ((api.q1.f$a) self).e;
                    o1 = api.q1.f.T(o1);
                    ((api.p2.j) o1).c();
                    throw (Throwable) o0;
            }
        }
    }
}
