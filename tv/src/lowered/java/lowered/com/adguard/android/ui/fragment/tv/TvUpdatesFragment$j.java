package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) */
public final class TvUpdatesFragment$j {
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
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).p = arg9;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j.d(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Updating;
                    ((api.F4.StateBox) arg2).a(o0);
                case 2:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(arg1);
                    ((api.b2.TvDialogUpdatesViewModel) arg1).j();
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
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateAvailable;
                    ((api.F4.StateBox) arg1).a(arg2);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).e;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).i;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).j;
        i2 = 2;
        o2 = new api.android.view.View[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).k;
        o1 = "$intermediateContainer";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j$a.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).o;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j$a) o1).$init(o3);
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.r(arg1, o2, o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).l;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).m;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.j.n2;
        o0 = ((api.android.content.Context) o0).getString(i1);
        ((api.android.widget.TextView) arg1).setText(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).n;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).m;
        o0 = ((api.android.view.View) o0).getContext();
        i1 = api.e.j.m2;
        o0 = ((api.android.content.Context) o0).getString(i1);
        ((api.android.widget.TextView) arg1).setText(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).o;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).m;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).e;
        o0 = ((api.android.view.View) o0).getContext();
        i2 = api.e.j.v2;
        o0 = ((api.android.content.Context) o0).getString(i2);
        ((api.android.widget.TextView) arg1).setText(o0);
        o0 = api.G1.U.$allocate();
        ((api.G1.U) o0).$init(o1);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).p;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).m;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) self).e;
        o0 = ((api.android.view.View) o0).getContext();
        i2 = api.e.j.r2;
        o0 = ((api.android.content.Context) o0).getString(i2);
        ((api.android.widget.TextView) arg1).setText(o0);
        o0 = api.G1.V.$allocate();
        ((api.G1.V) o0).$init(o1);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }
}
