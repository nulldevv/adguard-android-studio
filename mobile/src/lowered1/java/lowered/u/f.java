package lowered.u;

/** u.f */
public final class f {
    /** Landroid/content/Context; */
    public Object a;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u.f) self).a = arg1;
        return;
    }

    /** c(Ljava/util/Map;Ljava/util/Map;Lio/sentry/V;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.u.f.f(arg1, arg2, arg3);
        return;
    }

    /** d(Lt7/a;Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.u.f.h(arg1, arg2, arg3);
        return arg1;
    }

    /** e(Lkotlin/jvm/functions/Function1;Lt7/a;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.u.f.g(arg1, arg2, arg3);
        return;
    }

    /** f(Ljava/util/Map;Ljava/util/Map;Lio/sentry/V;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$tags";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$extras";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "scope";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.io.sentry.V) arg3).b(o1, o0);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.util.Map) arg2).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg2).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    ((api.io.sentry.V) arg3).a(o0, arg2);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** g(Lkotlin/jvm/functions/Function1;Lt7/a;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$configure";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$beforeSendCallback";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.u.h.$allocate();
        ((api.u.h) o0).$init(arg3);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = api.u.e.$allocate();
        ((api.u.e) arg1).$init(arg2);
        ((api.io.sentry.q2) arg3).setBeforeSend(arg1);
        return;
    }

    /** h(Lt7/a;Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object h(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$beforeSendCallback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.t3.a.class);
                    arg3 = ((api.t3.a) arg1).b();
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.io.sentry.u1) arg2).d0(o1, o0);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.t3.a) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg3).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    arg3 = ((api.java.util.Map$Entry) arg3).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.io.sentry.u1) arg2).W(o0, arg3);
                    block = 4; continue;
                case 6:
                    return arg2;
            }
        }
    }

    /** a(Ljava/util/Map;Ljava/util/Map;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "tags";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "extras";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.u.c.$allocate();
        ((api.u.c) o0).$init(arg1, arg2);
        api.io.sentry.r1.l(o0);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "configure";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "beforeSendCallback";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.u.f) self).a;
        o1 = api.u.d.$allocate();
        ((api.u.d) o1).$init(arg1, arg2);
        api.io.sentry.android.core.t0.g(o0, o1);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        api.io.sentry.r1.k();
        return;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.io.sentry.r1.v();
        return i0;
    }
}
