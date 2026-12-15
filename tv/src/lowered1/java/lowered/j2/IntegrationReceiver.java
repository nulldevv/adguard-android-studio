package lowered.j2;

/** IntegrationReceiver.kt (j2.e) */
public final class IntegrationReceiver {
    /** Lj2/e$a; */
    public static Object c;
    /** LF2/a; */
    public static Object d;
    /** Lp2/e; */
    public Object bus;
    /** Lp2/K; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.j2.IntegrationReceiver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j2.IntegrationReceiver$a) o0).$init(o1);
        api.j2.IntegrationReceiver.c = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.j2.IntegrationReceiver.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.j2.IntegrationReceiver.d = o0;
        return;
    }

    /** <init>(Lp2/e;Lp2/K;)V */
    public static void initialize(Object self, Object bus, Object singleThread) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.j2.IntegrationReceiver) self).bus = bus;
        ((api.j2.IntegrationReceiver) self).singleThread = singleThread;
        return;
    }

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize$2(Object self, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "integration-sync-receiver";
        threading = ((api.p2.Threading) threading).b(o0);
        ((api.j2.IntegrationReceiver) self).$init(bus, threading);
        return;
    }

    /** a(Lj2/e;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.j2.IntegrationReceiver) arg1).bus;
        return arg1;
    }

    /** b()LF2/a; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.j2.IntegrationReceiver.d;
        return o0;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object context, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.j2.IntegrationReceiver.d;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Intent received: [";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(intent);
        o2 = "]";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.j2.IntegrationReceiver) self).singleThread;
        o1 = api.j2.IntegrationReceiver$b.$allocate();
        ((api.j2.IntegrationReceiver$b) o1).$init(context, intent, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }
}
