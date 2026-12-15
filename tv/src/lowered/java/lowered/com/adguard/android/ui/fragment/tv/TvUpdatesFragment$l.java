package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) */
public final class TvUpdatesFragment$l {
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
    /** Landroid/widget/Button; */
    public Object o;
    /** Landroid/widget/Button; */
    public Object p;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).p = arg9;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l.d(arg1, arg2);
        return;
    }

    /** b(Landroid/net/Uri;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Landroid/net/Uri;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg4);
                    arg4 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg4);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(arg2);
                    ((api.b2.TvDialogUpdatesViewModel) arg2).i(arg3, arg1);
                case 2:
                    return;
            }
        }
    }

    /** d(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.SomeUpdatesNotInstalled;
                    ((api.F4.StateBox) arg1).a(arg2);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(o0);
                    o0 = ((api.b2.TvDialogUpdatesViewModel) o0).getApkDownloadingLiveData();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    i1 = (o0 instanceof api.i.ApkDownloadingProgress$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.i.ApkDownloadingProgress$a.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.i.ApkDownloadingProgress$a) o0).a();
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).j;
                    i4 = 2;
                    o4 = new api.android.view.View[i4];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o1;
                    i1 = 1;
                    ((Object[]) o4)[i1] = o3;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).k;
                    o3 = "$intermediateContainer";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o3 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l$a.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).o;
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l$a) o3).$init(o5);
                    api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.r(o0, o4, o1, o3);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).m;
                    o1 = ((api.android.view.View) o1).getContext();
                    i3 = api.e.j.p2;
                    o1 = ((api.android.content.Context) o1).getString(i3);
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).n;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).m;
                    o1 = ((api.android.view.View) o1).getContext();
                    i3 = api.e.j.q2;
                    o1 = ((api.android.content.Context) o1).getString(i3);
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).o;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).m;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e;
                    o1 = ((api.android.view.View) o1).getContext();
                    i4 = api.e.j.w2;
                    o1 = ((api.android.content.Context) o1).getString(i4);
                    ((api.android.widget.TextView) o0).setText(o1);
                    o1 = api.G1.Y.$allocate();
                    ((api.G1.Y) o1).$init(o2, o3, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).p;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).m;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) self).e;
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = api.e.j.r2;
                    o0 = ((api.android.content.Context) o0).getString(i2);
                    ((api.android.widget.TextView) arg1).setText(o0);
                    o0 = api.G1.Z.$allocate();
                    ((api.G1.Z) o0).$init(o1);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    return;
            }
        }
    }
}
