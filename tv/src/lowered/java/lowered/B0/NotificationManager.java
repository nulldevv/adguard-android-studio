package lowered.B0;

/** NotificationManager.kt (B0.c) */
public final class NotificationManager {
    /** LB0/c$a; */
    public static Object r;
    /** LF2/a; */
    public static Object s;
    /** LR1/b; */
    public Object localeSwitchAssistant;
    /** Lp2/e; */
    public Object bus;
    /** Lp2/M; */
    public Object threading;
    public String notificationCancelledAction;
    public String notificationCancelledExtra;
    /** LP3/g; */
    public Object notificationSupportEmbryo;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.B0.NotificationManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B0.NotificationManager$a) o0).$init(o1);
        api.B0.NotificationManager.r = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.B0.NotificationManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.B0.NotificationManager.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LR1/b;Lp2/e;Lt4/t;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object localeSwitchAssistant, Object bus, Object threader, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "localeSwitchAssistant";
        api.kotlin.jvm.internal.Intrinsics.f(localeSwitchAssistant, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.f(threader, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.P3.BaseNotificationManager) self).$init(context, threader, threading);
        ((api.B0.NotificationManager) self).localeSwitchAssistant = localeSwitchAssistant;
        ((api.B0.NotificationManager) self).bus = bus;
        ((api.B0.NotificationManager) self).threading = threading;
        context = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        ((api.B0.NotificationManager) self).notificationCancelledAction = context;
        context = "notification_id_extra";
        ((api.B0.NotificationManager) self).notificationCancelledExtra = context;
        context = api.P3.NotificationSupportEmbryo.$allocate();
        localeSwitchAssistant = api.B0.ChannelInfo.values();
        localeSwitchAssistant = bridge.Runtime.cast(localeSwitchAssistant, api.P3.ChannelInfo[].class);
        ((api.P3.NotificationSupportEmbryo) context).$init(localeSwitchAssistant);
        ((api.B0.NotificationManager) self).notificationSupportEmbryo = context;
        ((api.P3.BaseNotificationManager) self).t();
        return;
    }

    /** B(LB0/c;LB6/a;)Ljava/lang/Object; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).j(arg2);
        return arg1;
    }

    /** C()LF2/a; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.B0.NotificationManager.s;
        return o0;
    }

    /** D(LB0/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).getLocalContext();
        return arg1;
    }

    /** E(LB0/c;Lh3/b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.B0.NotificationManager) arg1).I(arg2);
        return;
    }

    /** F(LB0/c;Ll1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.B0.NotificationManager) arg1).J(arg2);
        return;
    }

    /** G(LB0/c;LF2/n;LB6/a;LB6/a;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.B0.NotificationManager) arg1).K(arg2, arg3, arg4);
        return;
    }

    /** N(LB0/c;IZILjava/lang/Object;)V */
    public static void N(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.B0.NotificationManager) arg1).L(arg2, arg3);
                    return;
            }
        }
    }

    /** O(LB0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V */
    public static void O(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.B0.NotificationManager) arg1).M(arg2, arg3);
                    return;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.P3.NotificationId[i0];
                    o1 = api.B0.NotificationManager$d.b;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.B0.NotificationManager$e.b;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.B0.NotificationManager$c.b;
                    i2 = 2;
                    ((Object[]) o0)[i2] = o1;
                    o0 = api.n6.V.i(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.P3.NotificationId.class);
                    ((api.P3.BaseNotificationManager) self).k(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** I(Lh3/b;)V */
    public static void I(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.h3.StorageChanged) event).a();
                    o0 = api.o1.StorageKey.LanguageCode;
                    if (event != o0) { block = 2; continue; }
                case 1:
                    event = ((api.B0.NotificationManager) self).localeSwitchAssistant;
                    o0 = ((api.P3.BaseNotificationManager) self).getLocalContext();
                    event = ((api.R1.LocaleSwitchAssistant$b) event).g(o0);
                    ((api.P3.BaseNotificationManager) self).setLocalContext(event);
                    ((api.P3.BaseNotificationManager) self).w();
                case 2:
                    return;
            }
        }
    }

    /** J(Ll1/f$b;)V */
    public static void J(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.B0.NotificationManager) self).localeSwitchAssistant;
        o0 = ((api.P3.BaseNotificationManager) self).getLocalContext();
        event = ((api.R1.LocaleSwitchAssistant$b) event).g(o0);
        ((api.P3.BaseNotificationManager) self).setLocalContext(event);
        ((api.P3.BaseNotificationManager) self).w();
        return;
    }

    /** K(LF2/n;LB6/a;LB6/a;)V */
    public static void K(Object self, Object logger, Object messageGetter, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.NotificationManager) self).threading;
        o0 = ((api.p2.Threading) o0).getMain();
        o1 = api.B0.NotificationManager$f.$allocate();
        ((api.B0.NotificationManager$f) o1).$init(logger, messageGetter, arg3);
        api.p2.SerialWorkExecutor$L.a(o0, o1);
        return;
    }

    /** L(IZ)V */
    public static void L(Object self, int stringId, int longLength) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.NotificationManager) self).threading;
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.B0.NotificationManager$g.$allocate();
        ((api.B0.NotificationManager$g) o1).$init(self, stringId, longLength);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** M(Ljava/lang/CharSequence;Z)V */
    public static void M(Object self, Object text, int longLength) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.f(text, o0);
        o0 = ((api.B0.NotificationManager) self).threading;
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.B0.NotificationManager$h.$allocate();
        ((api.B0.NotificationManager$h) o1).$init(self, longLength, text);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** h(LJ3/a;LP3/c;)V */
    public static void h(Object self, Object packager, Object info) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.Intrinsics.f(packager, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(info, o0);
                    i0 = ((api.J3.NotificationBuilderPackager) packager).m();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = api.B0.ChannelInfo.Firewall;
                    if (info != o0) { block = 3; continue; }
                case 2:
                    i0 = api.e.d.d;
                    block = 6; continue;
                case 3:
                    o0 = api.B0.ChannelInfo.AppConflict;
                    if (info != o0) { block = 5; continue; }
                case 4:
                    i0 = api.e.d.g;
                    block = 6; continue;
                case 5:
                    i0 = api.e.d.b;
                case 6:
                    ((api.J3.NotificationBuilderPackager) packager).w(i0);
                case 7:
                    o0 = ((api.J3.NotificationBuilderPackager) packager).h();
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 8:
                    o0 = api.B0.ChannelInfo.AppConflict;
                    if (info != o0) { block = 10; continue; }
                case 9:
                    packager = ((api.J3.NotificationBuilderPackager) packager).h();
                    iA2 = api.e.b.f;
                    ((api.e4.ColorHolder) packager).f(iA2);
                    block = 12; continue;
                case 10:
                    info = api.n2.AndroidVersion.a;
                    iA2 = ((api.n2.AndroidVersion) info).isAndroidSOrNewer();
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    packager = ((api.J3.NotificationBuilderPackager) packager).h();
                    iA2 = api.e.b.g;
                    ((api.e4.ColorHolder) packager).f(iA2);
                case 12:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.B0.NotificationManager) self).localeSwitchAssistant;
        o1 = ((api.P3.BaseNotificationManager) self).getLocalContext();
        o0 = ((api.R1.LocaleSwitchAssistant$b) o0).g(o1);
        ((api.P3.BaseNotificationManager) self).setLocalContext(o0);
        o0 = ((api.B0.NotificationManager) self).notificationSupportEmbryo;
        o1 = ((api.P3.BaseNotificationManager) self).getNotificationManager();
        ((api.P3.NotificationSupportEmbryo) o0).b(o1);
        o0 = ((api.B0.NotificationManager) self).notificationSupportEmbryo;
        o1 = ((api.P3.BaseNotificationManager) self).getLocalContext();
        o2 = ((api.P3.BaseNotificationManager) self).getNotificationManager();
        ((api.P3.NotificationSupportEmbryo) o0).a(o1, o2);
        return;
    }

    /** q()Ljava/lang/String; */
    public static Object getNotificationCancelledAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.NotificationManager) self).notificationCancelledAction;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object getNotificationCancelledExtra(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.NotificationManager) self).notificationCancelledExtra;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.B0.NotificationManager) self).bus;
        o5 = api.B0.NotificationManager$i.$allocate();
        ((api.B0.NotificationManager$i) o5).$init(self);
        o1 = api.h3.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        o6 = ((api.B0.NotificationManager) self).bus;
        o11 = api.B0.NotificationManager$j.$allocate();
        ((api.B0.NotificationManager$j) o11).$init(self);
        o0 = api.l1.SystemLocaleChangeReceiver$b.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o0);
        i8 = 1;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.p2.Bus) o6).c(o7, i8, i9, i10, o11);
        o0 = api.B0.NotificationManager.s;
        o1 = "Notification manager is initialized";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        return;
    }
}
