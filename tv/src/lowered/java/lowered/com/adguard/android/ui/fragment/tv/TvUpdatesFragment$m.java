package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) */
public final class TvUpdatesFragment$m {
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
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).p = arg9;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Li/c;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m.c(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m.d(arg1, arg2);
        return;
    }

    /** c(Li/c;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    iA2 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.i.AppBackendUpdateInfo) arg1).a();
                    block = 3; continue;
                case 2:
                    o0 = arg3;
                case 3:
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    o3 = ".apk";
                    i1 = api.V7.o.w(o0, o3, i1, i2, arg3);
                    i2 = 1;
                    if (i1 != i2) { block = 10; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg2);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Downloading;
                    ((api.F4.StateBox) o1).a(o2);
                case 7:
                    arg2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg3 = ((api.i.AppBackendUpdateInfo) arg1).b();
                case 9:
                    ((api.b2.TvDialogUpdatesViewModel) arg2).o(o0, arg3);
                    block = 13; continue;
                case 10:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg2);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg3 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Updating;
                    ((api.F4.StateBox) arg1).a(arg3);
                case 12:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(arg2);
                    ((api.b2.TvDialogUpdatesViewModel) arg1).j();
                case 13:
                    return;
            }
        }
    }

    /** d(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.t(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.w(arg1);
                    arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).getUpdateLiveData();
                    arg1 = ((api.androidx.lifecycle.LiveData) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.y4.OptionalHolder.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.y4.OptionalHolder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvDialogUpdatesViewModel$e.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.b2.TvDialogUpdatesViewModel$e) arg1).a();
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    i1 = (arg1 instanceof api.b2.TvDialogUpdatesViewModel$a$d ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvDialogUpdatesViewModel$a$d.class);
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.b2.TvDialogUpdatesViewModel$a$d) arg1).a();
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).j;
                    i3 = 2;
                    o3 = new api.android.view.View[i3];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o1;
                    i1 = 1;
                    ((Object[]) o3)[i1] = o2;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).k;
                    o2 = "$intermediateContainer";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).o;
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m$a) o2).$init(o4);
                    api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.r(arg1, o3, o1, o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).m;
                    o1 = ((api.android.view.View) o1).getContext();
                    i2 = api.e.j.i2;
                    o1 = ((api.android.content.Context) o1).getString(i2);
                    ((api.android.widget.TextView) arg1).setText(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).n;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).m;
                    o1 = ((api.android.view.View) o1).getContext();
                    i2 = api.e.j.m2;
                    o1 = ((api.android.content.Context) o1).getString(i2);
                    ((api.android.widget.TextView) arg1).setText(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).o;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).m;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).e;
                    o1 = ((api.android.view.View) o1).getContext();
                    i3 = api.e.j.v2;
                    o1 = ((api.android.content.Context) o1).getString(i3);
                    ((api.android.widget.TextView) arg1).setText(o1);
                    o1 = api.G1.a0.$allocate();
                    ((api.G1.a0) o1).$init(o0, o2);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).p;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).m;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) self).e;
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = api.e.j.j2;
                    o0 = ((api.android.content.Context) o0).getString(i2);
                    ((api.android.widget.TextView) arg1).setText(o0);
                    o0 = api.G1.b0.$allocate();
                    ((api.G1.b0) o0).$init(o1);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    return;
            }
        }
    }
}
