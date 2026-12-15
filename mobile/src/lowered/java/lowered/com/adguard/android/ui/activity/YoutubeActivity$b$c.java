package lowered.com.adguard.android.ui.activity;

/** YoutubeActivity.kt (com.adguard.android.ui.activity.YoutubeActivity$b$c) */
public final class YoutubeActivity$b$c {
    /** Lcom/adguard/android/ui/activity/YoutubeActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b$c) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LK4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "$this$button";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        iA2 = api.e.e.t3;
        ((api.K4.ActionButtonPackager) arg1).k(iA2);
        arg2 = ((api.K4.ActionButtonPackager) arg1).j();
        i0 = api.e.l.GF;
        ((api.i5.TextHolder) arg2).g(i0);
        arg2 = api.android.content.Intent.$allocate();
        o0 = "com.adguard.youtube.STOP_PLAYBACK";
        ((api.android.content.Intent) arg2).$init(o0);
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b$c) self).e;
        o0 = ((api.android.content.Context) o0).getPackageName();
        arg2 = ((api.android.content.Intent) arg2).setPackage(o0);
        ((api.K4.PendingIntentPackager) arg1).h(arg2);
        iA2 = 0x40000000;
        iA2 = api.x3.PendingIntentExtensions.a(iA2);
        ((api.K4.PendingIntentPackager) arg1).g(iA2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.K4.ActionButtonPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b$c) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
