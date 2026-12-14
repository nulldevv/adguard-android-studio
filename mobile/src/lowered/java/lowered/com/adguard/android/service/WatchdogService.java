package lowered.com.adguard.android.service;

/** com.adguard.android.service.WatchdogService */
public final class WatchdogService {
    /** Lcom/adguard/android/service/WatchdogService$b; */
    public static Object o;
    /** Le7/g; */
    public Object e;
    /** Le7/g; */
    public Object i;
    /** Le7/g; */
    public Object j;
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    public boolean n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.WatchdogService$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.WatchdogService$b) o0).$init(o1);
        api.com.adguard.android.service.WatchdogService.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.android.app.Service) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.WatchdogService$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.WatchdogService$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).e = o0;
        o0 = api.com.adguard.android.service.WatchdogService$f.$allocate();
        ((api.com.adguard.android.service.WatchdogService$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).i = o0;
        o0 = api.com.adguard.android.service.WatchdogService$g.$allocate();
        ((api.com.adguard.android.service.WatchdogService$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).j = o0;
        o0 = api.com.adguard.android.service.WatchdogService$h.$allocate();
        ((api.com.adguard.android.service.WatchdogService$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).k = o0;
        o0 = api.com.adguard.android.service.WatchdogService$i.$allocate();
        ((api.com.adguard.android.service.WatchdogService$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).l = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.android.service.WatchdogService) self).m = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).k(arg2);
        return;
    }

    /** b(Lcom/adguard/android/service/WatchdogService;)J */
    public static long b(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.android.service.WatchdogService) arg1).m();
        return l0;
    }

    /** c(Lcom/adguard/android/service/WatchdogService;)LT0/g; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).n();
        return arg1;
    }

    /** d(Lcom/adguard/android/service/WatchdogService;)LY0/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).o();
        return arg1;
    }

    /** e(Lcom/adguard/android/service/WatchdogService;)La1/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).q();
        return arg1;
    }

    /** f(Lcom/adguard/android/service/WatchdogService;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.WatchdogService) arg1).n;
        return iA0;
    }

    /** g(Lcom/adguard/android/service/WatchdogService;)Ljava/lang/Object; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).m;
        return arg1;
    }

    /** h(Lcom/adguard/android/service/WatchdogService;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).t();
        return;
    }

    /** i(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;J)Z */
    public static int i(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.WatchdogService) arg1).u(arg2, arg3);
        return iA0;
    }

    /** j(Lcom/adguard/android/service/WatchdogService;Z)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).n = arg2;
        return;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.WatchdogService.o;
                    o1 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    i2 = ((api.com.adguard.android.service.WatchdogService) self).n;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Stopping watchdog, started by this instance: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o1).info(o2);
                    o1 = api.android.app.AlarmManager.class;
                    o1 = api.androidx.core.content.ContextCompat.getSystemService(arg1, o1);
                    o1 = bridge.Runtime.cast(o1, api.android.app.AlarmManager.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.service.WatchdogService) self).p(arg1);
                    ((api.android.app.AlarmManager) o1).cancel$2(arg1);
                    arg1 = api.e7.E.a;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    o0 = "Cannot get AlarmManager";
                    ((api.C3.a) arg1).warn(o0);
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.adguard.android.service.WatchdogService) self).n = iA1;
                    ((api.android.app.Service) self).stopSelf();
                    return;
            }
        }
    }

    /** l()Lo/a; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o.a.class);
        return o0;
    }

    /** m()J */
    public static long m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).q();
        i0 = ((api.a1.a) o0).I1();
        l0 = (long) i0;
        l2 = 1000L;
        l0 = l0 * l2;
        return l0;
    }

    /** n()LT0/g; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).e;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T0.g.class);
        return o0;
    }

    /** o()LY0/c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.c.class);
        return o0;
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
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA2 = "com.adguard.android.watchdog.CHECK_ALIVE";
                    arg2 = api.kotlin.jvm.internal.p.b(arg1, oA2);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.content.Context) self).getApplicationContext();
                    oA2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, oA2);
                    ((api.com.adguard.android.service.WatchdogService) self).s(arg1);
                    block = 12; continue;
                case 7:
                    oA2 = api.com.adguard.android.service.WatchdogService.o;
                    oA3 = api.com.adguard.android.service.WatchdogService$b.l(oA2);
                    arg3 = api.kotlin.jvm.internal.p.b(arg1, oA3);
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.service.WatchdogService) self).v(self);
                    block = 12; continue;
                case 9:
                    oA3 = api.com.adguard.android.service.WatchdogService$b.m(oA2);
                    arg3 = api.kotlin.jvm.internal.p.b(arg1, oA3);
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.service.WatchdogService) self).w(self);
                    block = 12; continue;
                case 11:
                    oA2 = api.com.adguard.android.service.WatchdogService$b.n(oA2);
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Invalid action received: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.a) oA2).warn(arg1);
                    ((api.android.app.Service) self).stopSelf();
                case 12:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** p(Landroid/content/Context;)Landroid/app/PendingIntent; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.android.content.Context) arg1).getApplicationContext();
        o2 = api.com.adguard.android.service.WatchdogService.class;
        ((api.android.content.Intent) o0).$init(o1, o2);
        o1 = "com.adguard.android.watchdog.CHECK_ALIVE";
        o0 = ((api.android.content.Intent) o0).setAction(o1);
        i1 = 0;
        o1 = null;
        i2 = api.x3.t.a(i1);
        arg1 = api.android.app.PendingIntent.getService(arg1, i1, o0, i2);
        o0 = "getService(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** q()La1/a; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).i;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.a.class);
        return o0;
    }

    /** r()Lm3/N; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.N.class);
        return o0;
    }

    /** s(Landroid/content/Context;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).r();
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$d.$allocate();
        ((api.com.adguard.android.service.WatchdogService$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).n();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.T0.h$a.a(o0, o1, i2, o1);
        o0 = api.com.adguard.android.service.WatchdogService.o;
        o0 = api.com.adguard.android.service.WatchdogService$b.n(o0);
        o1 = "ProtectionManager has processed the restoration of protection, do nothing";
        ((api.C3.a) o0).debug(o1);
        return;
    }

    /** u(Landroid/content/Context;J)Z */
    public static int u(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.WatchdogService) self).l();
                    i0 = ((api.o.a) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.com.adguard.android.service.WatchdogService.o;
                    o2 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Settings alarm with interval ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).debug(o3);
                    o2 = api.android.app.AlarmManager.class;
                    o2 = api.androidx.core.content.ContextCompat.getSystemService(arg1, o2);
                    o2 = bridge.Runtime.cast(o2, api.android.app.AlarmManager.class);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    oA2 = "Cannot get AlarmManager";
                    ((api.C3.a) arg1).warn(oA2);
                    return i1;
                case 3:
                    arg1 = ((api.com.adguard.android.service.WatchdogService) self).p(arg1);
                    l3 = api.java.lang.System.currentTimeMillis();
                    l3 = l3 + arg2;
                    ((api.android.app.AlarmManager) o2).setExactAndAllowWhileIdle(i1, l3, arg1);
                    iA1 = 1;
                    return iA1;
                case 4:
                    arg1 = api.com.adguard.android.service.WatchdogService.o;
                    arg1 = api.com.adguard.android.service.WatchdogService$b.n(arg1);
                    oA2 = "Cannot schedule exact alarm";
                    ((api.C3.a) arg1).debug(oA2);
                    return i1;
            }
        }
    }

    /** v(Landroid/content/Context;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).r();
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$j.$allocate();
        ((api.com.adguard.android.service.WatchdogService$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w(Landroid/content/Context;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).r();
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$k.$allocate();
        ((api.com.adguard.android.service.WatchdogService$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
