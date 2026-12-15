package lowered.C3;

/** LogFailures.android.kt (C3.h) */
public final class LogFailures$h {

    /** a(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    o0 = "getStackTrace(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.java.lang.StackTraceElement) o3).$toString();
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object line) throws Throwable {
        Object o0 = null;
        o0 = "line";
        api.kotlin.jvm.internal.Intrinsics.g(line, o0);
        o0 = "MultiKitLogging";
        api.io.sentry.android.core.SentryLogcatAdapter.d(o0, line);
        return;
    }
}
