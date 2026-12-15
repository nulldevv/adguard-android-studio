package lowered.p2;

/** ReportedFailures.android.kt (p2.D) */
public final class ReportedFailures$D {
    /** Ljava/util/List; */
    public Object suppressedAtReport;

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object cause) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cause";
                    api.kotlin.jvm.internal.Intrinsics.f(cause, o0);
                    ((api.java.util.concurrent.ExecutionException) self).$init(cause);
                case 1:
                    try {
                        o0 = api.m6.Result$o.e;
                        cause = api.p2.ReportedFailures$F.a(cause);
                        cause = api.m6.Result$o.a(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    cause = caughtError;
                    o0 = api.m6.Result$o.e;
                    cause = api.m6.Result$p.a(cause);
                    cause = api.m6.Result$o.a(cause);
                case 4:
                    i0 = api.m6.Result$o.c(cause);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    cause = null;
                case 6:
                    cause = bridge.Runtime.cast(cause, api.java.util.List.class);
                    ((api.p2.ReportedFailures$D) self).suppressedAtReport = cause;
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ReportedFailures$D) self).suppressedAtReport;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) self).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.p2.ReportedFailures$F.a(o0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = ((api.p2.ReportedFailures$D) self).suppressedAtReport;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 7:
                    i0 = 1;
                case 8:
                    return i0;
            }
        }
    }
}
