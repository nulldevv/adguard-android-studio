package lowered.com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt (com.adguard.android.service.protectionstate.ProtectionStateForegroundService) */
public final class ProtectionStateForegroundService {
    /** Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a; */
    public static Object r;
    /** Lm6/g; */
    public static Object s;
    public boolean started;
    /** Lm6/g; */
    public Object notificationManager;
    /** Lm6/g; */
    public Object protectionManager;
    /** Lm6/g; */
    public Object outboundProxyManager;
    /** Lm6/g; */
    public Object distributionManager;
    /** Lm6/g; */
    public Object supporter;
    /** Lm6/g; */
    public Object localization;
    /** Lm6/g; */
    public Object notificationIntentFactory;
    /** Lm6/g; */
    public Object eventsManager;
    /** Lm6/g; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) o0).$init(o1);
        api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$o.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$o) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.android.app.Service) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$p) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).notificationManager = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$q.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$q) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).protectionManager = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$r.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$r) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).outboundProxyManager = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$s.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$s) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).distributionManager = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$t.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$t) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).supporter = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$u.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$u) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).localization = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$v.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$v) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).notificationIntentFactory = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$w.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$w) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).eventsManager = o0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$x.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$x) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).threading = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).k(arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lv/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).getDistributionManager();
        return arg1;
    }

    /** c()Lm6/g; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.s;
        return o0;
    }

    /** d(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)LQ1/h; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).getNotificationIntentFactory();
        return arg1;
    }

    /** e(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lcom/adguard/android/service/protectionstate/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).getSupporter();
        return arg1;
    }

    /** f(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;La1/a$a;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).w(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** g(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).x(arg2, arg3, arg4);
        return;
    }

    /** h(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).z(arg2, arg3, arg4, arg5);
        return;
    }

    /** i(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Le4/a;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).D(arg2, arg3);
        return;
    }

    /** j(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) arg1).H(arg2, arg3, arg4, arg5);
        return;
    }

    /** A(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void A(Object self, Object arg1, Object builder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'process the protection state service is starting\' received, the state: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).info(arg1);
                    arg1 = api.n2.AndroidVersion.a;
                    iA1 = ((api.n2.AndroidVersion) arg1).isAndroidUOrNewer();
                    i0 = 1;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0x40000000;
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    o1 = api.B0.NotificationManager$c.b;
                    i1 = ((api.P3.NotificationId) o1).a();
                    builder = ((api.androidx.core.app.NotificationCompat$Builder) builder).build();
                    o2 = "build(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(builder, o2);
                    api.com.adguard.mobile.multikit.common.ui.extension.ServiceExtensions.a(self, i1, builder, iA1);
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).started = i0;
                    return;
            }
        }
    }

    /** B(Lcom/adguard/android/service/protectionstate/c;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    o1 = "Request \'process the protection state service is stopping\' received";
                    ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).started;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.app.Service) self).stopForeground(i0);
                case 3:
                    o2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getNotificationManager();
                    o3 = api.B0.ChannelInfo.Protection;
                    o4 = api.B0.NotificationManager$c.b;
                    i1 = 0;
                    o1 = null;
                    o5 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$b.a;
                    o5 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).v(arg1, o1, o5);
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.P3.NotificationManager$a.c(o2, o3, o4, o5, o6, i7, o8);
                    block = 6; continue;
                case 4:
                    iA1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).started;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.app.Service) self).stopForeground(i0);
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getNotificationManager();
                    o1 = api.B0.NotificationManager$c.b;
                    ((api.P3.BaseNotificationManager) arg1).k(o1);
                case 6:
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).started = i0;
                    return;
            }
        }
    }

    /** C(Lx/d;)V */
    public static void C(Object self, Object eventName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getEventsManager();
        o1 = api.M2.EventEntity.$allocate();
        eventName = ((api.x.EventName) eventName).getTitle();
        o2 = api.x.EventRefererPage.ProtectionStateNotification;
        o2 = ((api.x.EventRefererPage) o2).getTitle();
        ((api.M2.EventEntity) o1).$init(eventName, o2);
        ((api.M2.EventsManager) o0).b(o1);
        return;
    }

    /** D(Lcom/adguard/android/service/protectionstate/c;Le4/a;)V */
    public static void D(Object self, Object state, Object color) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.State$i.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    o1 = "getApplicationContext(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = api.com.adguard.android.service.protectionstate.State$c.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = (state instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    state = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.e(state, o1);
                    i0 = api.e.b.c;
                    iA1 = api.B2.ColorExtensions.a(state, i0);
                    state = api.java.lang.Integer.valueOf(iA1);
                    ((api.y4.OptionalHolder) color).d(state);
                    block = 11; continue;
                case 6:
                    o0 = api.com.adguard.android.service.protectionstate.State$d.e;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    state = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.e(state, o1);
                    i0 = api.e.b.a;
                    iA1 = api.B2.ColorExtensions.a(state, i0);
                    state = api.java.lang.Integer.valueOf(iA1);
                    ((api.y4.OptionalHolder) color).d(state);
                    block = 11; continue;
                case 8:
                    state = api.n2.AndroidVersion.a;
                    iA1 = ((api.n2.AndroidVersion) state).isAndroidSOrNewer();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.y4.OptionalHolder) color).c();
                    block = 11; continue;
                case 10:
                    state = ((api.android.content.Context) self).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.e(state, o1);
                    i0 = api.e.b.b;
                    iA1 = api.B2.ColorExtensions.a(state, i0);
                    state = api.java.lang.Integer.valueOf(iA1);
                    ((api.y4.OptionalHolder) color).d(state);
                case 11:
                    return;
            }
        }
    }

    /** E(LJ3/a;Landroid/content/Context;)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.K3.PendingIntentReceiver.Service;
        o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$m.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$m) o1).$init(arg2, self);
        ((api.J3.NotificationBuilderPackager) arg1).e(o0, o1);
        return;
    }

    /** F(LJ3/a;Landroid/content/Context;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.K3.PendingIntentReceiver.Service;
        o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$n.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$n) o1).$init(arg2, self);
        ((api.J3.NotificationBuilderPackager) arg1).e(o0, o1);
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
        o1 = "A user is starting the Protection from the notification";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        o0 = api.m6.Unit.a;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getProtectionManager();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.N0.ProtectionStarter$a.a(o0, o1, i2, o1);
        return;
    }

    /** H(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void H(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = (arg4 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d ? 1 : 0);
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    iA4 = api.e.j.q0;
                    block = 3; continue;
                case 2:
                    iA4 = api.e.j.p0;
                case 3:
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    o0 = api.com.adguard.android.service.protectionstate.State$h.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA3 = api.e.j.r0;
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                    block = 24; continue;
                case 5:
                    o0 = api.com.adguard.android.service.protectionstate.State$g.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.android.content.Context) arg2).getString(iA4);
                    block = 24; continue;
                case 7:
                    arg4 = api.com.adguard.android.service.protectionstate.State$f.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 9; continue; }
                case 8:
                    iA3 = api.e.j.o0;
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                    block = 24; continue;
                case 9:
                    arg4 = api.com.adguard.android.service.protectionstate.State$i.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 11; continue; }
                case 10:
                    iA3 = api.e.j.s0;
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                    block = 24; continue;
                case 11:
                    iA4 = (arg3 instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (iA4 == 0) { block = 20; continue; }
                case 12:
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.android.service.protectionstate.State$e.class);
                    arg3 = ((api.com.adguard.android.service.protectionstate.State$e) arg3).a();
                    arg4 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$c.a;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) arg4)[iA3];
                    iA4 = 1;
                    if (iA3 == iA4) { block = 18; continue; }
                case 13:
                    iA4 = 2;
                    if (iA3 == iA4) { block = 17; continue; }
                case 14:
                    iA4 = 3;
                    if (iA3 != iA4) { block = 16; continue; }
                case 15:
                    iA3 = api.e.j.n0;
                    block = 19; continue;
                case 16:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 17:
                    iA3 = api.e.j.l0;
                    block = 19; continue;
                case 18:
                    iA3 = api.e.j.m0;
                case 19:
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                    block = 24; continue;
                case 20:
                    arg4 = api.com.adguard.android.service.protectionstate.State$c.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    arg4 = api.com.adguard.android.service.protectionstate.State$d.e;
                    iA3 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA3 == 0) { block = 25; continue; }
                case 23:
                    iA3 = api.e.j.k0;
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                case 24:
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    ((api.e4.TextHolder) arg1).g(arg2);
                    return;
                case 25:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.State$g.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg3 = api.K3.PendingIntentReceiver.Service;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$d.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$d) o0).$init(arg2, self);
                    ((api.J3.NotificationBuilderPackager) arg1).e(arg3, o0);
                    iA3 = (arg4 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d ? 1 : 0);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).E(arg1, arg2);
                    block = 7; continue;
                case 3:
                    iA3 = (arg4 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$c ? 1 : 0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).F(arg1, arg2);
                    block = 7; continue;
                case 5:
                    iA3 = (arg4 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$a ? 1 : 0);
                    if (iA3 != 0) { block = 7; continue; }
                case 6:
                    iA3 = (arg4 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$b ? 1 : 0);
                case 7:
                    arg3 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getNotificationIntentFactory();
                    arg4 = api.Q1.NotificationRoute.Assistant;
                    arg3 = ((api.Q1.NotificationIntentFactory) arg3).b(arg2, arg4);
                    if (arg3 == null) { block = 20; continue; }
                case 8:
                    arg4 = api.K3.PendingIntentReceiver.Activity;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$e.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$e) o0).$init(arg2, arg3);
                    ((api.J3.NotificationBuilderPackager) arg1).e(arg4, o0);
                    block = 20; continue;
                case 9:
                    arg4 = api.com.adguard.android.service.protectionstate.State$h.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 11; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    arg4 = api.com.adguard.android.service.protectionstate.State$i.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 13; continue; }
                case 12:
                    block = 20; continue;
                case 13:
                    arg4 = api.com.adguard.android.service.protectionstate.State$c.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    arg4 = api.com.adguard.android.service.protectionstate.State$f.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 == 0) { block = 17; continue; }
                case 16:
                    block = 20; continue;
                case 17:
                    arg4 = api.com.adguard.android.service.protectionstate.State$d.e;
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(arg3, arg4);
                    if (iA4 != 0) { block = 20; continue; }
                case 18:
                    iA3 = (arg3 instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (iA3 == 0) { block = 20; continue; }
                case 19:
                    arg3 = api.K3.PendingIntentReceiver.Service;
                    arg4 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$f.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$f) arg4).$init(arg2, self);
                    ((api.J3.NotificationBuilderPackager) arg1).e(arg3, arg4);
                    arg4 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$g.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$g) arg4).$init(arg2, self);
                    ((api.J3.NotificationBuilderPackager) arg1).e(arg3, arg4);
                case 20:
                    return;
            }
        }
    }

    /** l(Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object l(Object self, Object state, Object dataChanged, Object proxyState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getNotificationManager();
        o1 = api.B0.ChannelInfo.Protection;
        o2 = api.B0.NotificationManager$c.b;
        o3 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).v(state, dataChanged, proxyState);
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        state = api.P3.NotificationManager$a.a(o0, o1, o2, o3, o4, i5, o6);
        return state;
    }

    /** m()Lv/a; */
    public static Object getDistributionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).distributionManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.v.DistributionManager.class);
        return o0;
    }

    /** n()LM2/s; */
    public static Object getEventsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).eventsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M2.EventsManager.class);
        return o0;
    }

    /** o()LB4/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).localization;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.Localization.class);
        return o0;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object intent) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        intent = null;
        return intent;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
        o1 = "Foreground service is creating...";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        ((api.android.app.Service) self).$parent$onCreate();
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.app.Service) self).$parent$onDestroy();
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getNotificationManager();
        o1 = api.B0.NotificationManager$c.b;
        ((api.P3.BaseNotificationManager) o0).k(o1);
        return;
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object intent, int flags, int startId) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        oA2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getThreading();
        oA2 = ((api.p2.Threading) oA2).getBackground();
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l) o0).$init(self, intent, startId);
        ((api.p2.WorkExecutor$O) oA2).a(o0);
        iA1 = 2;
        return iA1;
    }

    /** p()LQ1/h; */
    public static Object getNotificationIntentFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).notificationIntentFactory;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Q1.NotificationIntentFactory.class);
        return o0;
    }

    /** q()LB0/c; */
    public static Object getNotificationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).notificationManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B0.NotificationManager.class);
        return o0;
    }

    /** r()LC0/d; */
    public static Object getOutboundProxyManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).outboundProxyManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C0.OutboundProxyManager.class);
        return o0;
    }

    /** s()LN0/g; */
    public static Object getProtectionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).protectionManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.N0.ProtectionManager.class);
        return o0;
    }

    /** t()Lcom/adguard/android/service/protectionstate/b; */
    public static Object getSupporter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).supporter;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.service.protectionstate.ProtectionStateServiceSupporter.class);
        return o0;
    }

    /** u()Lp2/M; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).threading;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Threading.class);
        return o0;
    }

    /** v(Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2; */
    public static Object v(Object self, Object state, Object dataChanged, Object proxyState) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h.$allocate();
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h) o0).$init(self, state, proxyState, dataChanged);
        return o0;
    }

    /** w(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;La1/a$a;)V */
    public static void w(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o13 = null, o14 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l7 = 0L, l8 = 0L, l9 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    o4 = api.com.adguard.android.service.protectionstate.State$h.e;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o1, o4);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o4 = api.com.adguard.android.service.protectionstate.State$f.e;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o1, o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i1 = api.e.j.z0;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    block = 30; continue;
                case 4:
                    o4 = api.com.adguard.android.service.protectionstate.State$g.e;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o1, o4);
                    if (i4 == 0) { block = 22; continue; }
                case 5:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    o4 = "append(...)";
                    i5 = 10;
                    i6 = 0;
                    o6 = null;
                    if (arg5 == null) { block = 15; continue; }
                case 6:
                    l7 = ((api.a1.CurrentProtectionSessionStrategy$a) arg5).d();
                    l9 = 0L;
                    i7 = Long.compare(l7, l9);
                    if (i7 == 0) { block = 11; continue; }
                case 7:
                    l7 = ((api.a1.CurrentProtectionSessionStrategy$a) arg5).a();
                    i7 = Long.compare(l7, l9);
                    if (i7 != 0) { block = 10; continue; }
                case 8:
                    l7 = ((api.a1.CurrentProtectionSessionStrategy$a) arg5).c();
                    i7 = Long.compare(l7, l9);
                    if (i7 != 0) { block = 10; continue; }
                case 9:
                    l7 = ((api.a1.CurrentProtectionSessionStrategy$a) arg5).b();
                    i7 = Long.compare(l7, l9);
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o7 = arg5;
                    block = 12; continue;
                case 11:
                    o7 = o6;
                case 12:
                    if (o7 == null) { block = 15; continue; }
                case 13:
                    o8 = api.e2.DataConverters.a;
                    o9 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getLocalization();
                    i10 = 2;
                    o11 = api.e2.DataConverters.b(o8, o9, o6, i10, o6);
                    l8 = ((api.a1.CurrentProtectionSessionStrategy$a) o7).a();
                    l12 = ((api.a1.CurrentProtectionSessionStrategy$a) o7).c();
                    l8 = l8 + l12;
                    l12 = ((api.a1.CurrentProtectionSessionStrategy$a) o7).b();
                    l12 = l12 + l8;
                    i15 = 2;
                    i16 = 0;
                    o16 = null;
                    i14 = 0;
                    o14 = null;
                    o7 = api.u4.DataConverter.b(o11, l12, i14, i15, o16);
                    o7 = api.g.TupleDoubleDataUnitExtensions.e(o7, o0);
                    o8 = api.v4.InformationQuantityConverter.$allocate();
                    ((api.v4.InformationQuantityConverter) o8).$init();
                    l9 = ((api.a1.CurrentProtectionSessionStrategy$a) arg5).d();
                    i12 = 2;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    o8 = api.u4.DataConverter.b(o8, l9, i11, i12, o13);
                    o8 = api.g.TupleDoubleDataUnitExtensions.a(o8, o0);
                    o7 = api.m6.Tuples$t.a(o7, o8);
                    if (o7 == null) { block = 15; continue; }
                case 14:
                    o8 = ((api.m6.Tuples$n) o7).a();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o7 = ((api.m6.Tuples$n) o7).b();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i9 = api.e.j.B0;
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    o8 = ((api.android.content.Context) o0).getString(i9, o8);
                    ((api.android.text.SpannableStringBuilder) o1).append(o8);
                    o8 = ((api.java.lang.Appendable) o1).append(i5);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    i8 = api.e.j.C0;
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                    o7 = ((api.android.content.Context) o0).getString(i8, o7);
                    ((api.android.text.SpannableStringBuilder) o1).append(o7);
                    block = 16; continue;
                case 15:
                    i7 = api.e.j.w0;
                    o7 = ((api.android.content.Context) o0).getString(i7);
                    ((api.android.text.SpannableStringBuilder) o1).append(o7);
                case 16:
                    i7 = (o2 instanceof api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d ? 1 : 0);
                    if (i7 == 0) { block = 21; continue; }
                case 17:
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d.class);
                    o2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d) o2).a();
                    o7 = ((api.java.lang.Appendable) o1).append(i5);
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o5 = ((api.java.lang.Appendable) o1).append(i5);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o4);
                    i4 = api.e.j.x0;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i5 = 1;
                    o2 = api.java.util.Arrays.copyOf$2(o2, i5);
                    o0 = ((api.android.content.Context) o0).getString(i4, o2);
                    i2 = 63;
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i2);
                case 20:
                    ((api.android.text.SpannableStringBuilder) o1).append(o6);
                case 21:
                    i0 = 0;
                    o0 = null;
                    i2 = ((api.android.text.SpannableStringBuilder) o1).length();
                    o0 = ((api.android.text.SpannableStringBuilder) o1).subSequence(i0, i2);
                    block = 30; continue;
                case 22:
                    i2 = (o1 instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o0 = "";
                    block = 30; continue;
                case 24:
                    o2 = api.com.adguard.android.service.protectionstate.State$d.e;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    i1 = api.e.j.y0;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    block = 30; continue;
                case 26:
                    o2 = api.com.adguard.android.service.protectionstate.State$i.e;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o2 = api.com.adguard.android.service.protectionstate.State$c.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 31; continue; }
                case 29:
                    i1 = api.e.j.A0;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                case 30:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.e4.TextHolder) o3).g(o0);
                    return;
                case 31:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** x(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V */
    public static void x(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.State$h.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = api.com.adguard.android.service.protectionstate.State$g.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.com.adguard.android.service.protectionstate.State$f.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.K3.PendingIntentReceiver.Activity;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$i.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$i) o0).$init(self, arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(arg3, o0);
                    block = 16; continue;
                case 6:
                    o0 = api.com.adguard.android.service.protectionstate.State$c.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = (arg3 instanceof api.com.adguard.android.service.protectionstate.State$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o0 = api.com.adguard.android.service.protectionstate.State$i.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = api.com.adguard.android.service.protectionstate.State$d.e;
                    iA3 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (iA3 == 0) { block = 16; continue; }
                case 13:
                    arg3 = api.n2.AndroidVersion.a;
                    iA3 = ((api.n2.AndroidVersion) arg3).isAndroidSOrNewer();
                    if (iA3 == 0) { block = 15; continue; }
                case 14:
                    arg3 = api.K3.PendingIntentReceiver.Activity;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$j.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$j) o0).$init(arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(arg3, o0);
                    block = 16; continue;
                case 15:
                    arg3 = api.K3.PendingIntentReceiver.Service;
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$k.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$k) o0).$init(arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(arg3, o0);
                case 16:
                    return;
            }
        }
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
        o1 = "A user is pausing the Protection from the notification";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        o0 = api.m6.Unit.a;
        o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getProtectionManager();
        o1 = api.N0.StateInfo$c$b.a;
        ((api.N0.ProtectionManager) o0).I0(o1);
        return;
    }

    /** z(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V */
    public static void z(Object self, Object arg1, Object arg2, Object dataChanged, Object proxyState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.l(o0);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).l(arg2, dataChanged, proxyState);
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).A(arg2, arg1);
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getSupporter();
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateServiceSupporter) arg1).l();
                    iA1 = ((api.com.adguard.android.service.protectionstate.PausedTimerEventTracker) arg1).a(arg2);
                    if (iA1 == 0) { block = 26; continue; }
                case 3:
                    arg1 = api.x.EventName.ForegroundServiceProtectionStateTitlePausedTimer;
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).C(arg1);
                    block = 26; continue;
                case 4:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "Do nothing, state is null";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(arg2);
                    block = 26; continue;
                case 5:
                    dataChanged = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.m(o0);
                    iA3 = api.kotlin.jvm.internal.Intrinsics.a(arg1, dataChanged);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getSupporter();
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateServiceSupporter) arg1).l();
                    ((api.com.adguard.android.service.protectionstate.PausedTimerEventTracker) arg1).b();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).B(arg2);
                    block = 26; continue;
                case 7:
                    arg2 = "Start protection";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).G();
                    block = 26; continue;
                case 9:
                    arg2 = "Pause protection";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).y();
                    block = 26; continue;
                case 11:
                    arg2 = "Enable protection now from pause";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = api.x.EventName.NotificationEnableNowClick;
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).C(arg1);
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).G();
                    block = 26; continue;
                case 13:
                    arg2 = "Disable protection from pause";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg1 = api.x.EventName.NotificationDisableClick;
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).C(arg1);
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).y();
                    block = 26; continue;
                case 15:
                    arg2 = "Pause protection with timer";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 19; continue; }
                case 16:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "A user is pausing the Protection with a timer from the notification";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(arg2);
                    arg1 = api.m6.Unit.a;
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getDistributionManager();
                    iA1 = ((api.v.DistributionManager) arg1).b();
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "The pause feature is disabled by distribution settings, pausing without a timer";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(arg2);
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getProtectionManager();
                    arg2 = api.N0.StateInfo$c$b.a;
                    ((api.N0.ProtectionManager) arg1).I0(arg2);
                    block = 26; continue;
                case 18:
                    arg1 = api.x.EventName.NotificationPauseTimerClick;
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).C(arg1);
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getProtectionManager();
                    ((api.N0.ProtectionManager) arg1).K0();
                    block = 26; continue;
                case 19:
                    arg2 = "Disable outbound proxy";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "A user is disabling the outbound proxy from the notification";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(arg2);
                    arg1 = api.m6.Unit.a;
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getOutboundProxyManager();
                    iA2 = 0;
                    arg2 = null;
                    ((api.C0.OutboundProxyManager) arg1).s1(iA2);
                    block = 26; continue;
                case 21:
                    arg2 = "Enable outbound proxy";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA2 == 0) { block = 25; continue; }
                case 22:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "A user is enabling the outbound proxy from the notification";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(arg2);
                    arg1 = api.m6.Unit.a;
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getOutboundProxyManager();
                    arg1 = ((api.C0.OutboundProxyManager) arg1).E0();
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService) self).getOutboundProxyManager();
                    iA2 = 1;
                    ((api.C0.OutboundProxyManager) arg1).s1(iA2);
                    block = 26; continue;
                case 24:
                    arg1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    arg2 = "Cannot enable outbound proxy: no proxy selected";
                    ((api.F2.AsyncLoggerDecorator) arg1).warn(arg2);
                    block = 26; continue;
                case 25:
                    arg2 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o0);
                    dataChanged = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) dataChanged).$init();
                    proxyState = "Do nothing, unknown action: ";
                    ((api.java.lang.StringBuilder) dataChanged).append(proxyState);
                    ((api.java.lang.StringBuilder) dataChanged).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) dataChanged).$toString();
                    ((api.F2.AsyncLoggerDecorator) arg2).info(arg1);
                case 26:
                    return;
            }
        }
    }
}
