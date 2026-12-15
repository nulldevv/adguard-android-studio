package lowered.S4;

/** BaseNotificationCancelledReceiver.kt (S4.a) */
public final class BaseNotificationCancelledReceiver {
    /** LS4/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** LS4/b; */
    public Object notificationManager;
    /** Lm3/L; */
    public Object executor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S4.BaseNotificationCancelledReceiver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S4.BaseNotificationCancelledReceiver$a) o0).$init(o1);
        api.S4.BaseNotificationCancelledReceiver.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.S4.BaseNotificationCancelledReceiver.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.S4.BaseNotificationCancelledReceiver.d = o0;
        return;
    }

    /** <init>(LS4/b;Lm3/L;)V */
    public static void initialize(Object self, Object notificationManager, Object executor) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.S4.BaseNotificationCancelledReceiver) self).notificationManager = notificationManager;
        ((api.S4.BaseNotificationCancelledReceiver) self).executor = executor;
        return;
    }

    /** <init>(LS4/b;Lm3/N;)V */
    public static void initialize$2(Object self, Object notificationManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(notificationManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "base-notification-cancelled-receiver";
        threading = ((api.m3.Threading) threading).b(o0);
        ((api.S4.BaseNotificationCancelledReceiver) self).$init(notificationManager, threading);
        return;
    }

    /** b()LC3/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.S4.BaseNotificationCancelledReceiver.d;
        return o0;
    }

    /** c(LS4/a;)LS4/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.S4.BaseNotificationCancelledReceiver) arg1).notificationManager;
        return arg1;
    }

    /** a(Landroid/content/Context;Landroid/content/Intent;I)V */
    public static void a(Object self, Object context, Object intent, int notificationId) throws Throwable {
        Object oA3 = null;
        oA3 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, oA3);
        context = "intent";
        api.kotlin.jvm.internal.Intrinsics.g(intent, context);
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
                    o0 = ((api.S4.BaseNotificationCancelledReceiver) self).executor;
                    o1 = api.S4.BaseNotificationCancelledReceiver$b.$allocate();
                    ((api.S4.BaseNotificationCancelledReceiver$b) o1).$init(intent, self, context);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                case 4:
                    return;
            }
        }
    }
}
