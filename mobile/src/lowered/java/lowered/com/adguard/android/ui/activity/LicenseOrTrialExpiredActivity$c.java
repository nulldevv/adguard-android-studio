package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c */
public final class LicenseOrTrialExpiredActivity$c {
    /** Lcom/google/android/material/card/MaterialCardView; */
    public Object a;
    public int b;
    public String c;
    public int d;
    public int e;
    /** Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity; */
    public Object f;

    /** <init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Lcom/google/android/material/card/MaterialCardView;ILjava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "valueStatistic";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a = arg2;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).b = arg3;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).c = arg4;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).d = arg5;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).e = arg6;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a;
        i1 = api.e.f.B6;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).c;
        ((api.android.widget.TextView) o0).setText(o1);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f;
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).d;
        i1 = api.y3.c.a(o1, i2);
        ((api.android.widget.TextView) o0).setTextColor(i1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.card.MaterialCardView) o0).setClickable(i1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a;
        i1 = api.e.f.m9;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).f;
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).b;
        o1 = ((api.android.content.Context) o1).getString(i2);
        ((api.android.widget.TextView) o0).setText(o1);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a;
        i1 = api.e.f.X5;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).a;
        o1 = ((api.android.view.View) o1).getContext();
        i2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) self).e;
        o1 = api.androidx.core.content.ContextCompat.getDrawable(o1, i2);
        ((api.android.widget.ImageView) o0).setImageDrawable(o1);
        return;
    }
}
