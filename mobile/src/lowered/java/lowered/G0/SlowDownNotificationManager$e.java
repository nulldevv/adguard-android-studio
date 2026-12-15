package lowered.G0;

/** SlowDownNotificationManager.kt (G0.e$e) */
public final class SlowDownNotificationManager$e {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G0.SlowDownNotificationManager$e) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA2 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o1 = ((api.G0.SlowDownNotificationManager$e) self).e;
        i0 = api.e.l.Mf;
        o2 = ((api.android.content.Context) arg2).getString(i0);
        o0 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o7 = api.G0.SlowDownNotificationManager$e$b.$allocate();
        ((api.G0.SlowDownNotificationManager$e$b) o7).$init(arg2);
        i8 = 30;
        i9 = 0;
        o9 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        o2 = ((api.J4.NotificationBuilderPackager) arg1).p();
        i3 = api.e.l.sA;
        ((api.i5.TextHolder) o2).g(i3);
        o2 = ((api.J4.NotificationBuilderPackager) arg1).j();
        i3 = api.e.l.rA;
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
        o1 = ((api.android.content.Context) arg2).getString(i3, o1);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        ((api.i5.TextHolder) o2).h(o1);
        i0 = api.e.e.z;
        ((api.J4.NotificationBuilderPackager) arg1).w(i0);
        o0 = api.K4.PendingIntentReceiver.BroadcastReceiver;
        o1 = api.G0.SlowDownNotificationManager$e$a.$allocate();
        o2 = ((api.G0.SlowDownNotificationManager$e) self).e;
        ((api.G0.SlowDownNotificationManager$e$a) o1).$init(arg2, o2);
        ((api.J4.NotificationBuilderPackager) arg1).e(o0, o1);
        iA2 = 1;
        ((api.J4.NotificationBuilderPackager) arg1).v(iA2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.G0.SlowDownNotificationManager$e) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
