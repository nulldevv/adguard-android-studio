package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvSuccessLicenseOrTrialActivatedFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) */
public final class TvSuccessLicenseOrTrialActivatedFragment$b {
    /** Landroid/widget/TextView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Landroid/widget/Button; */
    public Object k;
    /** Landroid/view/View; */
    public Object l;
    /** Landroid/view/ViewGroup; */
    public Object m;

    /** <init>(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/widget/TextView;Landroid/widget/Button;Landroid/view/View;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lb2/E$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$a ? 1 : 0);
                    i1 = 1;
                    o2 = "$buyLicenseButton";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).e;
                    o5 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    i6 = api.e.j.n4;
                    o7 = new api.java.lang.Object[i4];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o5, i6, o7, o8, i9, o10);
                    ((api.android.widget.TextView) arg1).setText(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).j;
                    o5 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    i6 = api.e.j.j4;
                    o7 = new api.java.lang.Object[i4];
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o5, i6, o7, o8, i9, o10);
                    ((api.android.widget.TextView) arg1).setText(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).k;
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    api.T3.VisibilityExtensions.b(arg1, i4, i1, o3);
                    block = 11; continue;
                case 2:
                    i0 = (arg1 instanceof api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).e;
                    o5 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    i6 = api.e.j.m4;
                    o7 = new api.java.lang.Object[i4];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o5, i6, o7, o8, i9, o10);
                    ((api.android.widget.TextView) o0).setText(o5);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).j;
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$b.class);
                    o5 = ((api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$b) arg1).a();
                    if (o5 == null) { block = 7; continue; }
                case 4:
                    o5 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).j;
                    o5 = ((api.android.view.View) o5).getContext();
                    o6 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    i6 = api.e.j.k4;
                    arg1 = ((api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$b) arg1).a();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                    arg1 = ((api.android.content.Context) o5).getString(i6, arg1);
                    i3 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i3);
                    block = 8; continue;
                case 7:
                    o5 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    i6 = api.e.j.l4;
                    o7 = new api.java.lang.Object[i4];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o5, i6, o7, o8, i9, o10);
                case 8:
                    ((api.android.widget.TextView) o0).setText(o3);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).k;
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    api.T3.VisibilityExtensions.c(arg1);
                    block = 11; continue;
                case 9:
                    iA1 = (arg1 instanceof api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    i0 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1, i4, o3, i0, o3);
                    return;
                case 11:
                    o5 = api.d4.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).l;
                    o6 = new api.android.view.View[] {(api.android.view.View) arg1};
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).m;
                    o8 = new api.android.view.View[i1];
                    ((Object[]) o8)[i4] = arg1;
                    o10 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b$a.$allocate();
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).i;
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b$a) o10).$init(arg1);
                    i11 = 10;
                    i12 = 0;
                    o12 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    api.d4.Animation.p(o5, o6, i7, o8, i9, o10, i11, o12);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.b2.TvSuccessLicenseOrTrialActivatedViewModel$b.class);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
