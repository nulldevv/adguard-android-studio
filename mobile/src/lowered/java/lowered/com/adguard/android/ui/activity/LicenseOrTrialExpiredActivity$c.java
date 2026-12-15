package lowered.com.adguard.android.ui.activity;

/** LicenseOrTrialExpiredActivity.kt (com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) */
public final class LicenseOrTrialExpiredActivity$c {
    /** Lcom/google/android/material/card/MaterialCardView; */
    public Object view;
    public int nameStatistic;
    public String valueStatistic;
    public int color;
    public int drawable;
    /** Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity; */
    public Object f;

    /** <init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Lcom/google/android/material/card/MaterialCardView;ILjava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "valueStatistic";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view = arg2;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).nameStatistic = arg3;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).valueStatistic = arg4;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).color = arg5;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).drawable = arg6;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view;
        i1 = api.e.f.B6;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).valueStatistic;
        ((api.android.widget.TextView) o0).setText(o1);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f;
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).color;
        i1 = api.y3.ColorExtensions.a(o1, i2);
        ((api.android.widget.TextView) o0).setTextColor(i1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.card.MaterialCardView) o0).setClickable(i1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view;
        i1 = api.e.f.m9;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f;
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).nameStatistic;
        o1 = ((api.android.content.Context) o1).getString(i2);
        ((api.android.widget.TextView) o0).setText(o1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view;
        i1 = api.e.f.X5;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).view;
        o1 = ((api.android.view.View) o1).getContext();
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).drawable;
        o1 = api.androidx.core.content.ContextCompat.getDrawable(o1, i2);
        ((api.android.widget.ImageView) o0).setImageDrawable(o1);
        return;
    }
}
