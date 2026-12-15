package lowered.p2;

/** ReportedFailures.kt (p2.E$a) */
public final class ReportedFailures$a {
    /** LB6/a; */
    public Object e;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.p2.ReportedFailures$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ReportedFailures$a) self).e;
                case 1:
                    try {
                        o0 = ((api.B6.Functions$a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    api.p2.ReportedFailures$F.d(o0);
                    o0 = api.p2.ReportedFailures$F.b(o0);
                    throw (Throwable) o0;
            }
        }
    }
}
