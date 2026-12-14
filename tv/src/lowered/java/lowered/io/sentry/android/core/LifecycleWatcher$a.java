package lowered.io.sentry.android.core;

/** io.sentry.android.core.LifecycleWatcher$a */
public final class LifecycleWatcher$a {
    /** Lio/sentry/android/core/LifecycleWatcher; */
    public Object e;

    /** <init>(Lio/sentry/android/core/LifecycleWatcher;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.LifecycleWatcher$a) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher$a) self).e;
                    i0 = api.io.sentry.android.core.LifecycleWatcher.b(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher$a) self).e;
                    o0 = api.io.sentry.android.core.LifecycleWatcher.c(o0);
                    ((api.io.sentry.O) o0).n();
                case 2:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher$a) self).e;
                    o0 = api.io.sentry.android.core.LifecycleWatcher.c(o0);
                    o0 = ((api.io.sentry.O) o0).v();
                    o0 = ((api.io.sentry.q2) o0).getReplayController();
                    ((api.io.sentry.Z0) o0).stop();
                    return;
            }
        }
    }
}
