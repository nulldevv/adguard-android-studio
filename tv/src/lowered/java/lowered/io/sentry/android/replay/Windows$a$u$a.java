package lowered.io.sentry.android.replay;

/** Windows.kt (io.sentry.android.replay.u$a) */
public final class Windows$a$u$a {
    /** Lio/sentry/android/replay/u$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.Windows$a$u$a.$allocate();
        ((api.io.sentry.android.replay.Windows$a$u$a) o0).$init();
        api.io.sentry.android.replay.Windows$a$u$a.e = o0;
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

    /** a()Ljava/lang/reflect/Field; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.replay.Windows$u.a;
                    o0 = api.io.sentry.android.replay.Windows$u.a(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "mViews";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.Windows$a$u$a) self).a();
        return o0;
    }
}
