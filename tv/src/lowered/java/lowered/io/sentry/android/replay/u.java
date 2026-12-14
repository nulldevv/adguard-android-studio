package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.u */
public final class u {
    /** Lio/sentry/android/replay/u; */
    public static Object a;
    /** Lm6/g; */
    public static Object b;
    /** Lm6/g; */
    public static Object c;
    /** Lm6/g; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.replay.u.$allocate();
        ((api.io.sentry.android.replay.u) o0).$init();
        api.io.sentry.android.replay.u.a = o0;
        o0 = api.m6.k.NONE;
        o1 = api.io.sentry.android.replay.u$b.e;
        o1 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.u.b = o1;
        o1 = api.io.sentry.android.replay.u$c.e;
        o1 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.u.c = o1;
        o1 = api.io.sentry.android.replay.u$a.e;
        o0 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.u.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/android/replay/u;)Ljava/lang/Class; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.u) arg1).c();
        return arg1;
    }

    /** b()Ljava/lang/reflect/Field; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.u.d;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        return o0;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.u.b;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
        return o0;
    }

    /** d()Ljava/lang/Object; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.u.c;
        o0 = ((api.m6.g) o0).getValue();
        return o0;
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "swap";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.replay.u) self).d();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.io.sentry.android.replay.u.a;
                        o1 = ((api.io.sentry.android.replay.u) o1).b();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.lang.reflect.Field) o1).get(o0);
                        o3 = "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }";
                        api.kotlin.jvm.internal.p.d(o2, o3);
                        o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                        ((api.java.lang.reflect.Field) o1).set(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    o0 = "WindowManagerSpy";
                    api.android.util.Log.w(o0, arg1);
                case 6:
                    return;
            }
        }
    }
}
