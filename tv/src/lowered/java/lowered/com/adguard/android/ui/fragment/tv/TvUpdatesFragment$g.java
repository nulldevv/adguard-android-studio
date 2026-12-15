package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) */
public final class TvUpdatesFragment$g {
    /** Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment; */
    public Object e;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object i;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object j;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object k;
    /** Landroid/widget/TextView; */
    public Object l;
    /** Landroid/view/View; */
    public Object m;
    /** Landroid/widget/TextView; */
    public Object n;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).j;
        i2 = 2;
        o2 = new api.android.view.View[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = arg1;
        iA1 = 1;
        ((Object[]) o2)[iA1] = o0;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).k;
        o0 = "$loadingContainer";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.z(o1, o2, o3, o4, i5, o6);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).l;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).m;
        o1 = ((api.android.view.View) o1).getContext();
        i2 = api.e.j.x2;
        o1 = ((api.android.content.Context) o1).getString(i2);
        ((api.android.widget.TextView) o0).setText(o1);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) self).n;
        o1 = "$loadingSummary";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.T3.VisibilityExtensions.a(o0, iA1);
        return;
    }
}
