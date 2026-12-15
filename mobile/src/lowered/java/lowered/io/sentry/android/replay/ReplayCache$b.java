package lowered.io.sentry.android.replay;

/** ReplayCache.kt (io.sentry.android.replay.h$b) */
public final class ReplayCache$b {
    /** Lio/sentry/android/replay/h; */
    public Object e;

    /** <init>(Lio/sentry/android/replay/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.io.sentry.android.replay.ReplayCache$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/io/File; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayCache$b) self).e;
                    o0 = ((api.io.sentry.android.replay.ReplayCache$h) o0).getReplayCacheDir();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.android.replay.ReplayCache$b) self).e;
                    o1 = ((api.io.sentry.android.replay.ReplayCache$h) o1).getReplayCacheDir();
                    o2 = ".ongoing_segment";
                    ((api.java.io.File) o0).$init(o1, o2);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.io.File) o0).createNewFile();
                case 4:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayCache$b) self).a();
        return o0;
    }
}
