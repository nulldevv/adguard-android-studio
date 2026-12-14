package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.x */
public final class x {
    /** Lio/sentry/android/replay/x; */
    public static Object a;
    /** Lm6/g; */
    public static Object b;
    /** Lm6/g; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.replay.x.$allocate();
        ((api.io.sentry.android.replay.x) o0).$init();
        api.io.sentry.android.replay.x.a = o0;
        o0 = api.m6.k.NONE;
        o1 = api.io.sentry.android.replay.x$a.e;
        o1 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.x.b = o1;
        o1 = api.io.sentry.android.replay.x$b.e;
        o0 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.x.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/android/replay/x;)Ljava/lang/Class; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.x) arg1).b();
        return arg1;
    }

    /** b()Ljava/lang/Class; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.x.b;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
        return o0;
    }

    /** c()Ljava/lang/reflect/Field; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.x.c;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        return o0;
    }

    /** d(Landroid/view/View;)Landroid/view/Window; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "maybeDecorView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.x) self).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) o0).isInstance(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.io.sentry.android.replay.x.a;
                    o0 = ((api.io.sentry.android.replay.x) o0).c();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    o0 = "null cannot be cast to non-null type android.view.Window";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.view.Window.class);
                case 4:
                    return o1;
            }
        }
    }
}
