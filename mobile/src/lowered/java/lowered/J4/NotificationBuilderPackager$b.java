package lowered.J4;

/** NotificationBuilderPackager.kt (J4.a$b) */
public final class NotificationBuilderPackager$b {
    /** LJ4/a; */
    public Object e;
    /** Le7/n; */
    public Object i;

    /** <init>(LJ4/a;Le7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.J4.NotificationBuilderPackager$b) self).e = arg1;
        ((api.J4.NotificationBuilderPackager$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.core.app.NotificationCompat$Builder.$allocate();
                    o1 = ((api.J4.NotificationBuilderPackager$b) self).e;
                    o1 = api.J4.NotificationBuilderPackager.b(o1);
                    o1 = ((api.S4.ChannelInfo) o1).getId();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).$init(arg1, o1);
                    o1 = ((api.J4.NotificationBuilderPackager$b) self).e;
                    o2 = ((api.J4.NotificationBuilderPackager$b) self).i;
                    i3 = ((api.J4.NotificationBuilderPackager) o1).k();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setOngoing(i3);
                    o3 = ((api.J4.NotificationBuilderPackager) o1).g();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setCategory(o3);
                    i3 = ((api.J4.NotificationBuilderPackager) o1).m();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setSmallIcon(i3);
                    o3 = ((api.J4.NotificationBuilderPackager) o1).i();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setLargeIcon(o3);
                    i3 = ((api.J4.NotificationBuilderPackager) o1).f();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setAutoCancel(i3);
                    i3 = ((api.J4.NotificationBuilderPackager) o1).l();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setOnlyAlertOnce(i3);
                    i3 = 1;
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setSilent(i3);
                    o3 = ((api.J4.NotificationBuilderPackager) o1).p();
                    o3 = ((api.C5.OptionalHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setContentTitle(o3);
                case 2:
                    o3 = ((api.J4.NotificationBuilderPackager) o1).j();
                    o3 = ((api.C5.OptionalHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setContentText(o3);
                case 4:
                    o3 = ((api.J4.NotificationBuilderPackager) o1).o();
                    o3 = ((api.C5.OptionalHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setSubText(o3);
                case 6:
                    o3 = ((api.J4.NotificationBuilderPackager) o1).n();
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o3 = ((api.J4.NotificationBuilderPackager) o1).n();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setStyle(o3);
                    block = 9; continue;
                case 8:
                    o3 = api.androidx.core.app.NotificationCompat$BigTextStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigTextStyle) o3).$init();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setStyle(o3);
                case 9:
                    o3 = ((api.J4.NotificationBuilderPackager) o1).h();
                    o3 = ((api.C5.OptionalHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    i3 = ((api.java.lang.Number) o3).intValue();
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setColor(i3);
                case 11:
                    o3 = api.J4.NotificationBuilderPackager.c(o1);
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o4 = ((api.K4.PendingIntentPackager) o3).e();
                    api.J4.NotificationBuilderPackager.d(o1, o2, o4);
                    o3 = ((api.K4.PendingIntentPackager) o3).f();
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(arg1);
                    o3 = bridge.Runtime.cast(o3, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).setContentIntent(o3);
                case 14:
                    o3 = api.J4.NotificationBuilderPackager.a(o1);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 22; continue; }
                case 16:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.K4.ActionButtonPackager.class);
                    o5 = ((api.K4.ActionButtonPackager) o4).j();
                    o5 = ((api.C5.OptionalHolder) o5).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.CharSequence.class);
                    o6 = ((api.K4.PendingIntentPackager) o4).e();
                    api.J4.NotificationBuilderPackager.d(o1, o2, o6);
                    o6 = ((api.K4.PendingIntentPackager) o4).f();
                    if (o6 == null) { block = 15; continue; }
                case 17:
                    if (o5 == null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i6 = 0;
                    o6 = null;
                case 20:
                    if (o6 == null) { block = 15; continue; }
                case 21:
                    o7 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    i4 = ((api.K4.ActionButtonPackager) o4).i();
                    o6 = ((api.kotlin.jvm.functions.Function1) o6).invoke(arg1);
                    o6 = bridge.Runtime.cast(o6, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$Action) o7).$init(i4, o5, o6);
                    ((api.androidx.core.app.NotificationCompat$Builder) o0).addAction(o7);
                    block = 15; continue;
                case 22:
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        arg1 = ((api.J4.NotificationBuilderPackager$b) self).a(arg1);
        return arg1;
    }
}
