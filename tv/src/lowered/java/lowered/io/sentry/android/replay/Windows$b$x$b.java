package lowered.io.sentry.android.replay;

/** Windows.kt (io.sentry.android.replay.x$b) */
public final class Windows$b$x$b {
    /** Lio/sentry/android/replay/x$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.Windows$b$x$b.$allocate();
        ((api.io.sentry.android.replay.Windows$b$x$b) o0).$init();
        api.io.sentry.android.replay.Windows$b$x$b.e = o0;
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.replay.Windows$x.a;
                    o0 = api.io.sentry.android.replay.Windows$x.a(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    o3 = "mWindow";
                case 2:
                    try {
                        o4 = ((api.java.lang.Class) o0).getDeclaredField(o3);
                        i5 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i5);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o1 = o4;
                    block = 5; continue;
                case 4:
                    o4 = caughtError;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unexpected exception retrieving ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o0);
                    i0 = 35;
                    ((api.java.lang.StringBuilder) o5).append$2(i0);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o0 = " on API ";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = "WindowSpy";
                    api.android.util.Log.d(o2, o0, o4);
                case 5:
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.Windows$b$x$b) self).a();
        return o0;
    }
}
