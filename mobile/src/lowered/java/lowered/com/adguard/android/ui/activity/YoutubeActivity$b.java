package lowered.com.adguard.android.ui.activity;

/** YoutubeActivity.kt (com.adguard.android.ui.activity.YoutubeActivity$b) */
public final class YoutubeActivity$b {
    public String e;
    public String i;
    /** Lcom/adguard/android/ui/activity/YoutubeActivity; */
    public Object j;
    /** Landroid/graphics/Bitmap; */
    public Object k;
    public int l;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/YoutubeActivity;Landroid/graphics/Bitmap;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).e = arg1;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).i = arg2;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).j = arg3;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).k = arg4;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).l = arg5;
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
                    i0 = api.e.e.v3;
                    ((api.J4.NotificationBuilderPackager) arg1).w(i0);
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.J4.NotificationBuilderPackager) arg1).p();
                    ((api.i5.TextHolder) o1).h(o0);
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.J4.NotificationBuilderPackager) arg1).j();
                    ((api.i5.TextHolder) o1).h(o0);
                case 4:
                    o0 = api.androidx.media.app.NotificationCompat$MediaStyle.$allocate();
                    ((api.androidx.media.app.NotificationCompat$MediaStyle) o0).$init();
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).j;
                    o1 = api.com.adguard.android.ui.activity.YoutubeActivity.e0(o1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat) o1).d();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) o0).setMediaSession(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o1 = new int[] {i1, i2};
                    o0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) o0).setShowActionsInCompactView(o1);
                    ((api.J4.NotificationBuilderPackager) arg1).x(o0);
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).k;
                    ((api.J4.NotificationBuilderPackager) arg1).u(o0);
                    o0 = api.K4.PendingIntentReceiver.Activity;
                    o1 = api.com.adguard.android.ui.activity.YoutubeActivity$b$a.$allocate();
                    ((api.com.adguard.android.ui.activity.YoutubeActivity$b$a) o1).$init(arg2);
                    ((api.J4.NotificationBuilderPackager) arg1).q(o0, o1);
                    arg2 = api.K4.PendingIntentReceiver.BroadcastReceiver;
                    o0 = api.com.adguard.android.ui.activity.YoutubeActivity$b$b.$allocate();
                    i1 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).l;
                    o2 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).j;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity$b$b) o0).$init(i1, o2);
                    ((api.J4.NotificationBuilderPackager) arg1).e(arg2, o0);
                    o0 = api.com.adguard.android.ui.activity.YoutubeActivity$b$c.$allocate();
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).j;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity$b$c) o0).$init(o1);
                    ((api.J4.NotificationBuilderPackager) arg1).e(arg2, o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.NotificationBuilderPackager.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.com.adguard.android.ui.activity.YoutubeActivity$b) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
