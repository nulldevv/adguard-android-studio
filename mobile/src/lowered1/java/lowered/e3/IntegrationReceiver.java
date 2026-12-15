package lowered.e3;

/** IntegrationReceiver.kt (e3.e) */
public final class IntegrationReceiver {
    /** Le3/e$a; */
    public static Object c;
    /** LC3/a; */
    public static Object d;
    /** Lm3/e; */
    public Object bus;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.e3.IntegrationReceiver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.IntegrationReceiver$a) o0).$init(o1);
        api.e3.IntegrationReceiver.c = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.e3.IntegrationReceiver.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.e3.IntegrationReceiver.d = o0;
        return;
    }

    /** <init>(Lm3/e;Lm3/L;)V */
    public static void initialize(Object self, Object bus, Object singleThread) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.e3.IntegrationReceiver) self).bus = bus;
        ((api.e3.IntegrationReceiver) self).singleThread = singleThread;
        return;
    }

    /** <init>(Lm3/e;Lm3/N;)V */
    public static void initialize$2(Object self, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "integration-sync-receiver";
        threading = ((api.m3.Threading) threading).b(o0);
        ((api.e3.IntegrationReceiver) self).$init(bus, threading);
        return;
    }

    /** a(Le3/e;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.e3.IntegrationReceiver) arg1).bus;
        return arg1;
    }

    /** b()LC3/a; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.e3.IntegrationReceiver.d;
        return o0;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object context, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.e3.IntegrationReceiver.d;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Intent received: [";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(intent);
        o2 = "]";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.e3.IntegrationReceiver) self).singleThread;
        o1 = api.e3.IntegrationReceiver$b.$allocate();
        ((api.e3.IntegrationReceiver$b) o1).$init(context, intent, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
