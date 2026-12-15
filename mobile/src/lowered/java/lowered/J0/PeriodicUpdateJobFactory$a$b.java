package lowered.J0;

/** PeriodicUpdateJobFactory.kt (J0.a$a$b) */
public final class PeriodicUpdateJobFactory$a$b {
    /** LJ0/a$a; */
    public Object e;
    public String i;

    /** <init>(LJ0/a$a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.J0.PeriodicUpdateJobFactory$a$b) self).e = arg1;
        ((api.J0.PeriodicUpdateJobFactory$a$b) self).i = arg2;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.J4.NotificationBuilderPackager) arg1).p();
                    i1 = api.e.l.og;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    o2 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.i5.TextHolder) o0).h(o1);
                    o0 = ((api.J4.NotificationBuilderPackager) arg1).j();
                    o1 = ((api.J0.PeriodicUpdateJobFactory$a$b) self).e;
                    o2 = ((api.J0.PeriodicUpdateJobFactory$a$b) self).i;
                    o1 = api.J0.PeriodicUpdateJobFactory$a.a(o1, arg2, o2);
                    ((api.i5.TextHolder) o0).h(o1);
                    i0 = api.e.e.z;
                    ((api.J4.NotificationBuilderPackager) arg1).w(i0);
                    o0 = ((api.J0.PeriodicUpdateJobFactory$a$b) self).e;
                    o0 = api.J0.PeriodicUpdateJobFactory$a.c(o0);
                    i0 = ((api.a1.SettingsManager) o0).getUpdateNotificationShowsCount();
                    i1 = 5;
                    i2 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    ((api.J4.NotificationBuilderPackager) arg1).t(i2);
                    o0 = ((api.J0.PeriodicUpdateJobFactory$a$b) self).e;
                    o0 = api.J0.PeriodicUpdateJobFactory$a.c(o0);
                    i1 = ((api.a1.SettingsManager) o0).getUpdateNotificationShowsCount();
                    i1 = i1 + i2;
                    ((api.a1.SettingsManager) o0).setUpdateNotificationShowsCount(i1);
                    block = 3; continue;
                case 2:
                    ((api.J4.NotificationBuilderPackager) arg1).v(i2);
                    i0 = 0;
                    o0 = null;
                    ((api.J4.NotificationBuilderPackager) arg1).t(i0);
                case 3:
                    o0 = ((api.J0.PeriodicUpdateJobFactory$a$b) self).e;
                    o0 = api.J0.PeriodicUpdateJobFactory$a.b(o0);
                    o1 = api.y2.NotificationRoute.Updates;
                    arg2 = ((api.y2.NotificationIntentFactory) o0).b(arg2, o1);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    o0 = api.K4.PendingIntentReceiver.Activity;
                    o1 = api.J0.PeriodicUpdateJobFactory$a$b$a.$allocate();
                    ((api.J0.PeriodicUpdateJobFactory$a$b$a) o1).$init(arg2);
                    ((api.J4.NotificationBuilderPackager) arg1).q(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.J0.PeriodicUpdateJobFactory$a$b) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
