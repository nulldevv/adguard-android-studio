package lowered.d4;

/** AbstractServiceCompanion.kt (d4.a) */
public final class AbstractServiceCompanion {
    /** Lkotlin/reflect/KClass; */
    public Object serviceClass;
    /** LC3/a; */
    public Object LOG;
    public String ACTION_START;
    public String ACTION_STOP;

    /** <init>(Lkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object serviceClass) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "serviceClass";
        api.kotlin.jvm.internal.Intrinsics.g(serviceClass, o0);
        ((api.java.lang.Object) self).$init();
        ((api.d4.AbstractServiceCompanion) self).serviceClass = serviceClass;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        serviceClass = ((api.C3.LoggerFactory) o1).b(serviceClass);
        ((api.C3.AsyncLoggerDecorator) o0).$init(serviceClass);
        ((api.d4.AbstractServiceCompanion) self).LOG = o0;
        serviceClass = "Start";
        ((api.d4.AbstractServiceCompanion) self).ACTION_START = serviceClass;
        serviceClass = "Stop";
        ((api.d4.AbstractServiceCompanion) self).ACTION_STOP = serviceClass;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getACTION_START(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d4.AbstractServiceCompanion) self).ACTION_START;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getACTION_STOP(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d4.AbstractServiceCompanion) self).ACTION_STOP;
        return o0;
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object c(Object self, Object context, Object action) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.d4.AbstractServiceCompanion) self).serviceClass;
        o1 = api.s7.JvmClassMapping.b(o1);
        ((api.android.content.Intent) o0).$init(context, o1);
        context = ((api.android.content.Intent) o0).setAction(action);
        action = "setAction(...)";
        api.kotlin.jvm.internal.Intrinsics.f(context, action);
        return context;
    }

    /** d()LC3/a; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d4.AbstractServiceCompanion) self).LOG;
        return o0;
    }

    /** e(Landroid/content/Context;)V */
    public static void e(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.d4.AbstractServiceCompanion) self).ACTION_START;
        ((api.d4.AbstractServiceCompanion) self).g(context, o0);
        return;
    }

    /** f(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void f(Object self, Object context, Object intent) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.g(intent, o0);
                case 1:
                    try {
                        ((api.android.content.Context) context).startService(intent);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    intent = ((api.d4.AbstractServiceCompanion) self).LOG;
                    o0 = "Error occurred while service starting";
                    ((api.C3.AsyncLoggerDecorator) intent).error(o0, context);
                case 4:
                    return;
            }
        }
    }

    /** g(Landroid/content/Context;Ljava/lang/String;)V */
    public static void g(Object self, Object context, Object action) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        action = ((api.d4.AbstractServiceCompanion) self).c(context, action);
        ((api.d4.AbstractServiceCompanion) self).f(context, action);
        return;
    }

    /** h(Landroid/content/Context;)V */
    public static void h(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.d4.AbstractServiceCompanion) self).ACTION_START;
        ((api.d4.AbstractServiceCompanion) self).j(context, o0);
        return;
    }

    /** i(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void i(Object self, Object context, Object intent) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.g(intent, o0);
                case 1:
                    try {
                        ((api.android.content.Context) context).startForegroundService(intent);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    intent = ((api.d4.AbstractServiceCompanion) self).LOG;
                    o0 = "Error occurred while service starting";
                    ((api.C3.AsyncLoggerDecorator) intent).error(o0, context);
                case 4:
                    return;
            }
        }
    }

    /** j(Landroid/content/Context;Ljava/lang/String;)V */
    public static void j(Object self, Object context, Object action) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        action = ((api.d4.AbstractServiceCompanion) self).c(context, action);
        ((api.d4.AbstractServiceCompanion) self).i(context, action);
        return;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                case 1:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        o1 = ((api.d4.AbstractServiceCompanion) self).serviceClass;
                        o1 = api.s7.JvmClassMapping.b(o1);
                        ((api.android.content.Intent) o0).$init(context, o1);
                        ((api.android.content.Context) context).stopService(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o0 = ((api.d4.AbstractServiceCompanion) self).LOG;
                    o1 = "Error occurred while service stopping";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, context);
                case 4:
                    return;
            }
        }
    }
}
