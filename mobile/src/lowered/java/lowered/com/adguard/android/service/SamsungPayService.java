package lowered.com.adguard.android.service;

/** SamsungPayService.kt (com.adguard.android.service.SamsungPayService) */
public final class SamsungPayService {
    /** Lcom/adguard/android/service/SamsungPayService$b; */
    public static Object m;
    /** Ljava/lang/Object; */
    public Object sync;
    public boolean started;
    /** Le7/g; */
    public Object protectionManager;
    /** Le7/g; */
    public Object processManager;
    /** Le7/g; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.SamsungPayService$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.SamsungPayService$b) o0).$init(o1);
        api.com.adguard.android.service.SamsungPayService.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.android.app.Service) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.android.service.SamsungPayService) self).sync = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.SamsungPayService$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.SamsungPayService$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).protectionManager = o0;
        o0 = api.com.adguard.android.service.SamsungPayService$f.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).processManager = o0;
        o0 = api.com.adguard.android.service.SamsungPayService$g.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).threading = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/SamsungPayService;)LT0/g; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.SamsungPayService) arg1).getProtectionManager();
        return arg1;
    }

    /** b(Lcom/adguard/android/service/SamsungPayService;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.SamsungPayService) arg1).started;
        return iA0;
    }

    /** c(Lcom/adguard/android/service/SamsungPayService;)Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.SamsungPayService) arg1).sync;
        return arg1;
    }

    /** d(Lcom/adguard/android/service/SamsungPayService;)Z */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.SamsungPayService) arg1).isSamsungPayForeground();
        return iA0;
    }

    /** e(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService) arg1).m(arg2);
        return;
    }

    /** f(Lcom/adguard/android/service/SamsungPayService;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService) arg1).started = arg2;
        return;
    }

    /** g(Landroid/content/Context;)V */
    public static void g(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.service.SamsungPayService$c.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$c) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h()LQ0/a; */
    public static Object getProcessManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).processManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Q0.ProcessManager.class);
        return o0;
    }

    /** i()LT0/g; */
    public static Object getProtectionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).protectionManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T0.ProtectionManager.class);
        return o0;
    }

    /** j()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** k()Z */
    public static int isSamsungPayForeground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z0.SamsungPayManager.a;
                    o0 = ((api.Z0.SamsungPayManager$a) o0).getSAMSUNG_PAY_PACKAGE_NAMES();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.com.adguard.android.service.SamsungPayService) self).getProcessManager();
                    i1 = ((api.Q0.ProcessManager) o3).a(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** l(Landroid/content/Context;)V */
    public static void l(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.service.SamsungPayService$d.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$d) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Landroid/content/Context;)V */
    public static void m(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.SamsungPayService) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.android.service.SamsungPayService.m;
                        o2 = api.com.adguard.android.service.SamsungPayService$b.n(o1);
                        o3 = "Stopping SamsungPayService";
                        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                        api.com.adguard.android.service.SamsungPayService$b.l(o1, context);
                        iA1 = 0;
                        context = null;
                        ((api.com.adguard.android.service.SamsungPayService) self).started = iA1;
                        ((api.android.app.Service) self).stopSelf();
                        context = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    context = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) context;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object intent) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        intent = null;
        return intent;
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object intent, int flags, int startId) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (intent == null) { block = 2; continue; }
                case 1:
                    intent = ((api.android.content.Intent) intent).getAction();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    intent = null;
                case 3:
                    oA2 = api.com.adguard.android.service.SamsungPayService.m;
                    oA3 = api.com.adguard.android.service.SamsungPayService$b.m(oA2);
                    startId = api.kotlin.jvm.internal.Intrinsics.b(intent, oA3);
                    o0 = "getApplicationContext(...)";
                    if (startId == 0) { block = 5; continue; }
                case 4:
                    intent = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(intent, o0);
                    ((api.com.adguard.android.service.SamsungPayService) self).l(intent);
                    block = 8; continue;
                case 5:
                    oA3 = "Check Samsung Pay foreground state";
                    startId = api.kotlin.jvm.internal.Intrinsics.b(intent, oA3);
                    if (startId == 0) { block = 7; continue; }
                case 6:
                    intent = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(intent, o0);
                    ((api.com.adguard.android.service.SamsungPayService) self).g(intent);
                    block = 8; continue;
                case 7:
                    oA2 = api.com.adguard.android.service.SamsungPayService$b.n(oA2);
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Invalid action received: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(intent);
                    intent = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).warn(intent);
                    ((api.android.app.Service) self).stopSelf();
                case 8:
                    iA1 = 2;
                    return iA1;
            }
        }
    }
}
