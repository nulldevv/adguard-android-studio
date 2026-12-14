package lowered.com.adguard.android.service;

/** com.adguard.android.service.SamsungPayService */
public final class SamsungPayService {
    /** Lcom/adguard/android/service/SamsungPayService$b; */
    public static Object m;
    /** Ljava/lang/Object; */
    public Object e;
    public boolean i;
    /** Le7/g; */
    public Object j;
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;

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
        ((api.com.adguard.android.service.SamsungPayService) self).e = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.SamsungPayService$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.SamsungPayService$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).j = o0;
        o0 = api.com.adguard.android.service.SamsungPayService$f.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).k = o0;
        o0 = api.com.adguard.android.service.SamsungPayService$g.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.SamsungPayService) self).l = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/SamsungPayService;)LT0/g; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.SamsungPayService) arg1).i();
        return arg1;
    }

    /** b(Lcom/adguard/android/service/SamsungPayService;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.SamsungPayService) arg1).i;
        return iA0;
    }

    /** c(Lcom/adguard/android/service/SamsungPayService;)Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.SamsungPayService) arg1).e;
        return arg1;
    }

    /** d(Lcom/adguard/android/service/SamsungPayService;)Z */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.SamsungPayService) arg1).k();
        return iA0;
    }

    /** e(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService) arg1).m(arg2);
        return;
    }

    /** f(Lcom/adguard/android/service/SamsungPayService;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.service.SamsungPayService) arg1).i = arg2;
        return;
    }

    /** g(Landroid/content/Context;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).j();
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.service.SamsungPayService$c.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h()LQ0/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Q0.a.class);
        return o0;
    }

    /** i()LT0/g; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T0.g.class);
        return o0;
    }

    /** j()Lm3/N; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.N.class);
        return o0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z0.a.a;
                    o0 = ((api.Z0.a$a) o0).a();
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
                    o3 = ((api.com.adguard.android.service.SamsungPayService) self).h();
                    i1 = ((api.Q0.a) o3).a(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** l(Landroid/content/Context;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.SamsungPayService) self).j();
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.service.SamsungPayService$d.$allocate();
        ((api.com.adguard.android.service.SamsungPayService$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Landroid/content/Context;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.SamsungPayService) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.com.adguard.android.service.SamsungPayService.m;
                        o2 = api.com.adguard.android.service.SamsungPayService$b.n(o1);
                        o3 = "Stopping SamsungPayService";
                        ((api.C3.a) o2).info(o3);
                        api.com.adguard.android.service.SamsungPayService$b.l(o1, arg1);
                        iA1 = 0;
                        arg1 = null;
                        ((api.com.adguard.android.service.SamsungPayService) self).i = iA1;
                        ((api.android.app.Service) self).stopSelf();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.Intent) arg1).getAction();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    oA2 = api.com.adguard.android.service.SamsungPayService.m;
                    oA3 = api.com.adguard.android.service.SamsungPayService$b.m(oA2);
                    arg3 = api.kotlin.jvm.internal.p.b(arg1, oA3);
                    o0 = "getApplicationContext(...)";
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.com.adguard.android.service.SamsungPayService) self).l(arg1);
                    block = 8; continue;
                case 5:
                    oA3 = "Check Samsung Pay foreground state";
                    arg3 = api.kotlin.jvm.internal.p.b(arg1, oA3);
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.com.adguard.android.service.SamsungPayService) self).g(arg1);
                    block = 8; continue;
                case 7:
                    oA2 = api.com.adguard.android.service.SamsungPayService$b.n(oA2);
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Invalid action received: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.a) oA2).warn(arg1);
                    ((api.android.app.Service) self).stopSelf();
                case 8:
                    iA1 = 2;
                    return iA1;
            }
        }
    }
}
