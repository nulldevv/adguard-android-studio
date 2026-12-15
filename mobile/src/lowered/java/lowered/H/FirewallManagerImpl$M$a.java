package lowered.H;

/** FirewallManagerImpl.kt (H.y$M$a) */
public final class FirewallManagerImpl$M$a {
    /** LH/y; */
    public Object e;
    public String i;
    /** LH/w; */
    public Object j;
    public String k;
    public int l;

    /** <init>(LH/y;Ljava/lang/String;LH/w;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$M$a) self).e = arg1;
        ((api.H.FirewallManagerImpl$M$a) self).i = arg2;
        ((api.H.FirewallManagerImpl$M$a) self).j = arg3;
        ((api.H.FirewallManagerImpl$M$a) self).k = arg4;
        ((api.H.FirewallManagerImpl$M$a) self).l = arg5;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = arg2;
                    o3 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o3);
                    o3 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o3);
                    o3 = ((api.H.FirewallManagerImpl$M$a) o1).e;
                    o3 = api.H.FirewallManagerImpl.fa(o3);
                    o4 = ((api.H.FirewallManagerImpl$M$a) o1).i;
                    o5 = ((api.H.FirewallManagerImpl$M$a) o1).e;
                    o6 = ((api.H.FirewallManagerImpl$M$a) o1).j;
                    o7 = ((api.H.FirewallManagerImpl$M$a) o1).k;
                    i8 = ((api.H.FirewallManagerImpl$M$a) o1).l;
                    bridge.Runtime.lock(o3);
                case 1:
                    try {
                        o9 = ((api.J4.NotificationBuilderPackager) arg1).p();
                        i10 = api.e.l.Z9;
                        o11 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        o10 = ((api.android.content.Context) o2).getString(i10, o11);
                        o11 = "getString(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o10, o11);
                        ((api.i5.TextHolder) o9).h(o10);
                        o9 = api.androidx.core.app.NotificationCompat$BigTextStyle.$allocate();
                        ((api.androidx.core.app.NotificationCompat$BigTextStyle) o9).$init();
                        o10 = api.H.FirewallManagerImpl.Gb(o5, o6, o2, o4);
                        o9 = ((api.androidx.core.app.NotificationCompat$BigTextStyle) o9).bigText(o10);
                        ((api.J4.NotificationBuilderPackager) o0).x(o9);
                        o9 = api.H.FirewallManagerImpl.fa(o5);
                        i9 = ((api.java.util.HashMap) o9).size();
                        i10 = 1;
                        if (i9 <= i10) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o9 = api.k3.AndroidVersion.a;
                        i9 = ((api.k3.AndroidVersion) o9).isAndroidSOrNewer();
                        if (i9 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o9 = api.H.FirewallManagerImpl.N6(o5);
                        o9 = ((api.x5.MemCache) o9).i(o7);
                        o9 = bridge.Runtime.cast(o9, api.E5.Icon.class);
                        if (o9 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o11 = ((api.E5.Icon) o9).a();
                        if (o11 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i15 = 7;
                        i16 = 0;
                        o16 = null;
                        i12 = 0;
                        o12 = null;
                        i13 = 0;
                        o13 = null;
                        i14 = 0;
                        o14 = null;
                        o9 = api.androidx.core.graphics.drawable.DrawableKt.toBitmap$default(o11, i12, i13, o14, i15, o16);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i9 = 0;
                        o9 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        ((api.J4.NotificationBuilderPackager) o0).u(o9);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i9 = api.e.e.B;
                        ((api.J4.NotificationBuilderPackager) o0).w(i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o9 = api.k3.AndroidVersion.a;
                        i9 = ((api.k3.AndroidVersion) o9).isAndroidSOrNewer();
                        if (i9 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o9 = ((api.J4.NotificationBuilderPackager) arg1).h();
                        ((api.C5.OptionalHolder) o9).d();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o9 = ((api.J4.NotificationBuilderPackager) arg1).h();
                        o11 = ((api.android.content.Context) arg2).getApplicationContext();
                        o12 = "getApplicationContext(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o11, o12);
                        i12 = api.e.b.A;
                        i11 = api.y3.ColorExtensions.a(o11, i12);
                        o11 = api.java.lang.Integer.valueOf(i11);
                        ((api.C5.OptionalHolder) o9).e(o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.J4.NotificationBuilderPackager) o0).t(i10);
                        o9 = api.H.FirewallManagerImpl.C7(o5);
                        o10 = api.y2.NotificationRoute.FirewallQuickActions;
                        o9 = ((api.y2.NotificationIntentFactory) o9).b(o2, o10);
                        if (o9 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o10 = "Manage firewall settings";
                        o10 = ((api.android.content.Intent) o9).setAction(o10);
                        o11 = "global rule";
                        i5 = api.H.FirewallManagerImpl.Ab(o5, o6);
                        o5 = ((api.android.content.Intent) o10).putExtra$2(o11, i5);
                        o6 = "package name";
                        o5 = ((api.android.content.Intent) o5).putExtra$2(o6, o7);
                        o6 = "firewall quick actions search query";
                        ((api.android.content.Intent) o5).putExtra$2(o6, o4);
                        o4 = api.K4.PendingIntentReceiver.Activity;
                        o5 = api.H.FirewallManagerImpl$M$a$a.$allocate();
                        ((api.H.FirewallManagerImpl$M$a$a) o5).$init(o9);
                        ((api.J4.NotificationBuilderPackager) o0).q(o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        o4 = api.K4.PendingIntentReceiver.BroadcastReceiver;
                        o5 = api.H.FirewallManagerImpl$M$a$b.$allocate();
                        ((api.H.FirewallManagerImpl$M$a$b) o5).$init(i8, o7, o2);
                        ((api.J4.NotificationBuilderPackager) o0).e(o4, o5);
                        o5 = api.H.FirewallManagerImpl$M$a$c.$allocate();
                        ((api.H.FirewallManagerImpl$M$a$c) o5).$init(i8, o7, o2);
                        ((api.J4.NotificationBuilderPackager) o0).e(o4, o5);
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o3);
                    return;
                case 17:
                    bridge.Runtime.unlock(o3);
                    throw (Throwable) o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.H.FirewallManagerImpl$M$a) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
