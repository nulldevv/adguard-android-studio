package lowered.g3;

/** g3.a */
public final class a {
    /** Lkotlin/reflect/KClass; */
    public Object a;
    /** LF2/a; */
    public Object b;
    public String c;
    public String d;

    /** <init>(Lkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "serviceClass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.g3.a) self).a = arg1;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        arg1 = ((api.F2.q) o1).b(arg1);
        ((api.F2.a) o0).$init(arg1);
        ((api.g3.a) self).b = o0;
        arg1 = "Start";
        ((api.g3.a) self).c = arg1;
        arg1 = "Stop";
        ((api.g3.a) self).d = arg1;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.a) self).c;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.a) self).d;
        return o0;
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.g3.a) self).a;
        o1 = api.A6.a.b(o1);
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = ((api.android.content.Intent) o0).setAction(arg2);
        arg2 = "setAction(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        return arg1;
    }

    /** d()LF2/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.a) self).b;
        return o0;
    }

    /** e(Landroid/content/Context;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.g3.a) self).c;
        ((api.g3.a) self).g(arg1, o0);
        return;
    }

    /** f(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "intent";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        ((api.android.content.Context) arg1).startService(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.g3.a) self).b;
                    o0 = "Error occurred while service starting";
                    ((api.F2.a) arg2).error(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** g(Landroid/content/Context;Ljava/lang/String;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = ((api.g3.a) self).c(arg1, arg2);
        ((api.g3.a) self).f(arg1, arg2);
        return;
    }

    /** h(Landroid/content/Context;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.g3.a) self).c;
        ((api.g3.a) self).j(arg1, o0);
        return;
    }

    /** i(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "intent";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        ((api.android.content.Context) arg1).startForegroundService(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.g3.a) self).b;
                    o0 = "Error occurred while service starting";
                    ((api.F2.a) arg2).error(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** j(Landroid/content/Context;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = ((api.g3.a) self).c(arg1, arg2);
        ((api.g3.a) self).i(arg1, arg2);
        return;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = ((api.g3.a) self).a;
                        o1 = api.A6.a.b(o1);
                        ((api.android.content.Intent) o0).$init(arg1, o1);
                        ((api.android.content.Context) arg1).stopService(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.g3.a) self).b;
                    o1 = "Error occurred while service stopping";
                    ((api.F2.a) o0).error(o1, arg1);
                case 4:
                    return;
            }
        }
    }
}
