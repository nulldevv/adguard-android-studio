package lowered.q1;

/** DatabaseAdapterInitDecorator.kt (q1.f$a) */
public final class DatabaseAdapterInitDecorator$a {
    /** Lq1/f; */
    public Object e;

    /** <init>(Lq1/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.q1.DatabaseAdapterInitDecorator$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.q1.DatabaseAdapterInitDecorator$a) self).invoke();
        o0 = api.m6.Unit.a;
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
                        o0 = api.q1.DatabaseAdapterInitDecorator.S();
                        o1 = "Initializing database adapter...";
                        ((api.F2.Logger) o0).info(o1);
                        o0 = ((api.q1.DatabaseAdapterInitDecorator$a) self).e;
                        api.q1.DatabaseAdapterInitDecorator.J(o0);
                        o0 = ((api.q1.DatabaseAdapterInitDecorator$a) self).e;
                        api.q1.DatabaseAdapterInitDecorator.B(o0);
                        o0 = api.q1.DatabaseAdapterInitDecorator.S();
                        o1 = "Database adapter initialized";
                        ((api.F2.Logger) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.q1.DatabaseAdapterInitDecorator$a) self).e;
                    o0 = api.q1.DatabaseAdapterInitDecorator.T(o0);
                    ((api.p2.CountDownLatch) o0).c();
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                case 3:
                    try {
                        o1 = api.q1.DatabaseAdapterInitDecorator.S();
                        o2 = "Database adapter initialization failed";
                        ((api.F2.Logger) o1).error(o2, o0);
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
                    o1 = ((api.q1.DatabaseAdapterInitDecorator$a) self).e;
                    o1 = api.q1.DatabaseAdapterInitDecorator.T(o1);
                    ((api.p2.CountDownLatch) o1).c();
                    throw (Throwable) o0;
            }
        }
    }
}
