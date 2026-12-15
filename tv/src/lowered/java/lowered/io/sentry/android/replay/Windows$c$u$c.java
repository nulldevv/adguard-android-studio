package lowered.io.sentry.android.replay;

/** Windows.kt (io.sentry.android.replay.u$c) */
public final class Windows$c$u$c {
    /** Lio/sentry/android/replay/u$c; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.Windows$c$u$c.$allocate();
        ((api.io.sentry.android.replay.Windows$c$u$c) o0).$init();
        api.io.sentry.android.replay.Windows$c$u$c.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.replay.Windows$u.a;
                    o0 = api.io.sentry.android.replay.Windows$u.a(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = "getInstance";
                    o0 = ((api.java.lang.Class) o0).getMethod(o2, o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.lang.reflect.Method) o0).invoke(o1, o1);
                case 3:
                    return o1;
            }
        }
    }
}
