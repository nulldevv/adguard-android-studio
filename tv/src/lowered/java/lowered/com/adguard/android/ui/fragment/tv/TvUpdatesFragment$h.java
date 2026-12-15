package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) */
public final class TvUpdatesFragment$h {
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
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).j;
        i2 = 2;
        o2 = new api.android.view.View[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = arg1;
        iA1 = 1;
        ((Object[]) o2)[iA1] = o0;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).k;
        arg1 = "$loadingContainer";
        api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.z(o1, o2, o3, o4, i5, o6);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).l;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).m;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.j.l2;
        o0 = ((api.android.content.Context) o0).getString(i1);
        ((api.android.widget.TextView) arg1).setText(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) self).n;
        o0 = "$loadingSummary";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        api.T3.VisibilityExtensions.c(arg1);
        return;
    }
}
