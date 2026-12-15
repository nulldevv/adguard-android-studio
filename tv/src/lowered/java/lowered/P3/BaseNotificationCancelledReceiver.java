package lowered.P3;

/** BaseNotificationCancelledReceiver.kt (P3.a) */
public final class BaseNotificationCancelledReceiver {
    /** LP3/a$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** LP3/b; */
    public Object notificationManager;
    /** Lp2/K; */
    public Object executor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.BaseNotificationCancelledReceiver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.BaseNotificationCancelledReceiver$a) o0).$init(o1);
        api.P3.BaseNotificationCancelledReceiver.c = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.P3.BaseNotificationCancelledReceiver.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.P3.BaseNotificationCancelledReceiver.d = o0;
        return;
    }

    /** <init>(LP3/b;Lp2/K;)V */
    public static void initialize(Object self, Object notificationManager, Object executor) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.P3.BaseNotificationCancelledReceiver) self).notificationManager = notificationManager;
        ((api.P3.BaseNotificationCancelledReceiver) self).executor = executor;
        return;
    }

    /** <init>(LP3/b;Lp2/M;)V */
    public static void initialize$2(Object self, Object notificationManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(notificationManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "base-notification-cancelled-receiver";
        threading = ((api.p2.Threading) threading).b(o0);
        ((api.P3.BaseNotificationCancelledReceiver) self).$init(notificationManager, threading);
        return;
    }

    /** b()LF2/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.P3.BaseNotificationCancelledReceiver.d;
        return o0;
    }

    /** c(LP3/a;)LP3/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.P3.BaseNotificationCancelledReceiver) arg1).notificationManager;
        return arg1;
    }

    /** a(Landroid/content/Context;Landroid/content/Intent;I)V */
    public static void a(Object self, Object context, Object intent, int notificationId) throws Throwable {
        Object oA3 = null;
        oA3 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, oA3);
        context = "intent";
        api.kotlin.jvm.internal.Intrinsics.f(intent, context);
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object context, Object intent) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context == null) { block = 4; continue; }
                case 1:
                    if (intent != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.P3.BaseNotificationCancelledReceiver) self).executor;
                    o1 = api.P3.BaseNotificationCancelledReceiver$b.$allocate();
                    ((api.P3.BaseNotificationCancelledReceiver$b) o1).$init(intent, self, context);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                case 4:
                    return;
            }
        }
    }
}
