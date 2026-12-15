package lowered.com.adguard.android.ui.activity.tv;

/** TvMainActivity.kt (com.adguard.android.ui.activity.tv.TvMainActivity$d) */
public final class TvMainActivity$d {
    /** Lcom/adguard/android/ui/activity/tv/TvMainActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$d) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity$d) self).e;
        i0 = api.e.e.V1;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.com.adguard.android.ui.activity.tv.TvMainActivity.U(arg1, i0, o1, i2, o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$d) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
