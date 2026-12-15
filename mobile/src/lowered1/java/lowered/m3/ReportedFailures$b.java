package lowered.m3;

/** ReportedFailures.kt (m3.F$b) */
public final class ReportedFailures$b {
    /** Lt7/a; */
    public Object e;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.m3.ReportedFailures$b) self).e = arg1;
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
                    o0 = ((api.m3.ReportedFailures$b) self).e;
                case 1:
                    try {
                        o0 = ((api.t7.Functions$a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    api.m3.ReportedFailures$G.d(o0);
                    o0 = api.m3.ReportedFailures$G.b(o0);
                    throw (Throwable) o0;
            }
        }
    }
}
