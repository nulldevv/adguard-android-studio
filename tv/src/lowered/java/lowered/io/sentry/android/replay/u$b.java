package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.u$b */
public final class u$b {
    /** Lio/sentry/android/replay/u$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.u$b.$allocate();
        ((api.io.sentry.android.replay.u$b) o0).$init();
        api.io.sentry.android.replay.u$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a()Ljava/lang/Class; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.view.WindowManagerGlobal";
                case 1:
                    try {
                        o0 = api.java.lang.Class.forName(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "WindowManagerSpy";
                    api.android.util.Log.w(o1, o0);
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.u$b) self).a();
        return o0;
    }
}
