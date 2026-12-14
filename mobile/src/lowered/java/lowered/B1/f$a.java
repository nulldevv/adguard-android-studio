package lowered.B1;

/** B1.f$a */
public final class f$a {
    /** LB1/f; */
    public Object e;

    /** <init>(LB1/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.B1.f$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.B1.f$a) self).invoke();
        o0 = api.e7.E.a;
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
                        o0 = api.B1.f.R();
                        o1 = "Initializing database adapter...";
                        ((api.C3.n) o0).info(o1);
                        o0 = ((api.B1.f$a) self).e;
                        api.B1.f.K(o0);
                        o0 = ((api.B1.f$a) self).e;
                        api.B1.f.D(o0);
                        o0 = api.B1.f.R();
                        o1 = "Database adapter initialized";
                        ((api.C3.n) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.B1.f$a) self).e;
                    o0 = api.B1.f.X(o0);
                    ((api.m3.k) o0).c();
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                case 3:
                    try {
                        o1 = api.B1.f.R();
                        o2 = "Database adapter initialization failed";
                        ((api.C3.n) o1).error(o2, o0);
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
                    o1 = ((api.B1.f$a) self).e;
                    o1 = api.B1.f.X(o1);
                    ((api.m3.k) o1).c();
                    throw (Throwable) o0;
            }
        }
    }
}
