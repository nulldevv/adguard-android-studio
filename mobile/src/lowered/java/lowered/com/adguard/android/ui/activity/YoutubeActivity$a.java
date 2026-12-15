package lowered.com.adguard.android.ui.activity;

/** YoutubeActivity.kt (com.adguard.android.ui.activity.YoutubeActivity$a) */
public final class YoutubeActivity$a {
    /** Lcom/adguard/android/ui/activity/YoutubeActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lg3/d$d; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        o0 = api.g3.BaseYoutubeActivity$d.$allocate();
        i1 = api.e.e.X0;
        o2 = api.com.adguard.android.ui.activity.YoutubeActivity$a$a.$allocate();
        o3 = ((api.com.adguard.android.ui.activity.YoutubeActivity$a) self).e;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$a$a) o2).$init(o3);
        i3 = 1;
        ((api.g3.BaseYoutubeActivity$d) o0).$init(i1, o2, i3);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$a) self).a();
        return o0;
    }
}
