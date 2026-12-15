package lowered.G0;

/** NotificationManager.kt (G0.c) */
public final class NotificationManager {
    /** LG0/c$a; */
    public static Object r;
    /** LC3/a; */
    public static Object s;
    /** LC2/c; */
    public Object localeSwitchAssistant;
    /** Lm3/e; */
    public Object bus;
    /** Lm3/N; */
    public Object threading;
    public String notificationCancelledAction;
    public String notificationCancelledExtra;
    /** LS4/g; */
    public Object notificationSupportEmbryo;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.G0.NotificationManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G0.NotificationManager$a) o0).$init(o1);
        api.G0.NotificationManager.r = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.G0.NotificationManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.G0.NotificationManager.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LC2/c;Lm3/e;Lx5/u;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object localeSwitchAssistant, Object bus, Object threader, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "localeSwitchAssistant";
        api.kotlin.jvm.internal.Intrinsics.g(localeSwitchAssistant, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.g(threader, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.S4.BaseNotificationManager) self).$init(context, threader, threading);
        ((api.G0.NotificationManager) self).localeSwitchAssistant = localeSwitchAssistant;
        ((api.G0.NotificationManager) self).bus = bus;
        ((api.G0.NotificationManager) self).threading = threading;
        context = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        ((api.G0.NotificationManager) self).notificationCancelledAction = context;
        context = "notification_id_extra";
        ((api.G0.NotificationManager) self).notificationCancelledExtra = context;
        context = api.S4.NotificationSupportEmbryo.$allocate();
        localeSwitchAssistant = api.G0.ChannelInfo.values();
        localeSwitchAssistant = bridge.Runtime.cast(localeSwitchAssistant, api.S4.ChannelInfo[].class);
        ((api.S4.NotificationSupportEmbryo) context).$init(localeSwitchAssistant);
        ((api.G0.NotificationManager) self).notificationSupportEmbryo = context;
        ((api.S4.BaseNotificationManager) self).t();
        return;
    }

    /** B(LG0/c;Lt7/a;)Ljava/lang/Object; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.S4.BaseNotificationManager) arg1).j(arg2);
        return arg1;
    }

    /** C()LC3/a; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.G0.NotificationManager.s;
        return o0;
    }

    /** D(LG0/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.S4.BaseNotificationManager) arg1).getLocalContext();
        return arg1;
    }

    /** E(LG0/c;Le4/b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.G0.NotificationManager) arg1).J(arg2);
        return;
    }

    /** F(LG0/c;Lu1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.G0.NotificationManager) arg1).K(arg2);
        return;
    }

    /** G(LG0/c;LC3/n;Lt7/a;Lt7/a;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G0.NotificationManager) arg1).M(arg2, arg3, arg4);
        return;
    }

    /** P(LG0/c;IZILjava/lang/Object;)V */
    public static void P(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.G0.NotificationManager) arg1).N(arg2, arg3);
                    return;
            }
        }
    }

    /** Q(LG0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V */
    public static void Q(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.G0.NotificationManager) arg1).O(arg2, arg3);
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
                    o0 = new api.S4.NotificationId[i0];
                    o1 = api.G0.NotificationManager$d.b;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.G0.NotificationManager$e.b;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.G0.NotificationManager$c.b;
                    i2 = 2;
                    ((Object[]) o0)[i2] = o1;
                    o0 = api.f7.V.i(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.S4.NotificationId.class);
                    ((api.S4.BaseNotificationManager) self).k(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.S4.BaseNotificationManager) self).getNotificationManager();
        i0 = ((api.androidx.core.app.NotificationManagerCompat) o0).areNotificationsEnabled();
        return i0;
    }

    /** J(Le4/b;)V */
    public static void J(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    o0 = api.z1.StorageKey.LanguageCode;
                    if (event != o0) { block = 2; continue; }
                case 1:
                    event = ((api.G0.NotificationManager) self).localeSwitchAssistant;
                    o0 = ((api.S4.BaseNotificationManager) self).getLocalContext();
                    event = ((api.C2.LocaleSwitchAssistant$c) event).i(o0);
                    ((api.S4.BaseNotificationManager) self).setLocalContext(event);
                    ((api.S4.BaseNotificationManager) self).w();
                case 2:
                    return;
            }
        }
    }

    /** K(Lu1/f$b;)V */
    public static void K(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.G0.NotificationManager) self).localeSwitchAssistant;
        o0 = ((api.S4.BaseNotificationManager) self).getLocalContext();
        event = ((api.C2.LocaleSwitchAssistant$c) event).i(o0);
        ((api.S4.BaseNotificationManager) self).setLocalContext(event);
        ((api.S4.BaseNotificationManager) self).w();
        return;
    }

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S4.BaseNotificationManager) self).getNotificationManager();
                    o1 = api.G0.ChannelInfo.Protection;
                    o1 = ((api.G0.ChannelInfo) o1).getId();
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) o0).getNotificationChannel(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.app.NotificationChannel) o0).getImportance();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** M(LC3/n;Lt7/a;Lt7/a;)V */
    public static void M(Object self, Object logger, Object messageGetter, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.NotificationManager) self).threading;
        o0 = ((api.m3.Threading) o0).getMain();
        o1 = api.G0.NotificationManager$f.$allocate();
        ((api.G0.NotificationManager$f) o1).$init(logger, messageGetter, arg3);
        api.m3.SerialWorkExecutor$M.a(o0, o1);
        return;
    }

    /** N(IZ)V */
    public static void N(Object self, int stringId, int longLength) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.NotificationManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.G0.NotificationManager$g.$allocate();
        ((api.G0.NotificationManager$g) o1).$init(self, stringId, longLength);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** O(Ljava/lang/CharSequence;Z)V */
    public static void O(Object self, Object text, int longLength) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.g(text, o0);
        o0 = ((api.G0.NotificationManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.G0.NotificationManager$h.$allocate();
        ((api.G0.NotificationManager$h) o1).$init(self, longLength, text);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(LJ4/a;LS4/c;)V */
    public static void h(Object self, Object packager, Object info) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.Intrinsics.g(packager, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.g(info, o0);
                    i0 = ((api.J4.NotificationBuilderPackager) packager).m();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = api.G0.ChannelInfo.Firewall;
                    if (info != o0) { block = 3; continue; }
                case 2:
                    i0 = api.e.e.B;
                    block = 6; continue;
                case 3:
                    o0 = api.G0.ChannelInfo.AppConflict;
                    if (info != o0) { block = 5; continue; }
                case 4:
                    i0 = api.e.e.E;
                    block = 6; continue;
                case 5:
                    i0 = api.e.e.z;
                case 6:
                    ((api.J4.NotificationBuilderPackager) packager).w(i0);
                case 7:
                    o0 = ((api.J4.NotificationBuilderPackager) packager).h();
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 8:
                    o0 = api.G0.ChannelInfo.AppConflict;
                    if (info != o0) { block = 10; continue; }
                case 9:
                    packager = ((api.J4.NotificationBuilderPackager) packager).h();
                    iA2 = api.e.b.x;
                    ((api.i5.ColorHolder) packager).g(iA2);
                    block = 12; continue;
                case 10:
                    info = api.k3.AndroidVersion.a;
                    iA2 = ((api.k3.AndroidVersion) info).isAndroidSOrNewer();
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    packager = ((api.J4.NotificationBuilderPackager) packager).h();
                    iA2 = api.e.b.A;
                    ((api.i5.ColorHolder) packager).g(iA2);
                case 12:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.G0.NotificationManager) self).localeSwitchAssistant;
        o1 = ((api.S4.BaseNotificationManager) self).getLocalContext();
        o0 = ((api.C2.LocaleSwitchAssistant$c) o0).i(o1);
        ((api.S4.BaseNotificationManager) self).setLocalContext(o0);
        o0 = ((api.G0.NotificationManager) self).notificationSupportEmbryo;
        o1 = ((api.S4.BaseNotificationManager) self).getNotificationManager();
        ((api.S4.NotificationSupportEmbryo) o0).b(o1);
        o0 = ((api.G0.NotificationManager) self).notificationSupportEmbryo;
        o1 = ((api.S4.BaseNotificationManager) self).getLocalContext();
        o2 = ((api.S4.BaseNotificationManager) self).getNotificationManager();
        ((api.S4.NotificationSupportEmbryo) o0).a(o1, o2);
        return;
    }

    /** q()Ljava/lang/String; */
    public static Object getNotificationCancelledAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.NotificationManager) self).notificationCancelledAction;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object getNotificationCancelledExtra(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.NotificationManager) self).notificationCancelledExtra;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.G0.NotificationManager) self).bus;
        o5 = api.G0.NotificationManager$i.$allocate();
        ((api.G0.NotificationManager$i) o5).$init(self);
        o1 = api.e4.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o6 = ((api.G0.NotificationManager) self).bus;
        o11 = api.G0.NotificationManager$j.$allocate();
        ((api.G0.NotificationManager$j) o11).$init(self);
        o0 = api.u1.SystemLocaleChangeReceiver$b.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o0);
        i8 = 1;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.m3.Bus$e) o6).b(o7, i8, i9, i10, o11);
        o0 = api.G0.NotificationManager.s;
        o1 = "Notification manager is initialized";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        return;
    }
}
