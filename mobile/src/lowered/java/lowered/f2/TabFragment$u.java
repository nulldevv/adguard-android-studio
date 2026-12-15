package lowered.f2;

/** TabFragment.kt (f2.L$u) */
public final class TabFragment$u {
    /** Lf2/L; */
    public Object e;
    /** Lcom/adguard/android/ui/view/ConstructIEII; */
    public Object i;
    /** Lcom/google/android/material/progressindicator/LinearProgressIndicator; */
    public Object j;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object k;
    /** Landroid/view/ViewGroup; */
    public Object l;
    /** Landroid/view/ViewGroup; */
    public Object m;
    /** Landroid/widget/ImageView; */
    public Object n;
    /** Landroid/widget/ImageView; */
    public Object o;
    /** Landroid/widget/ImageView; */
    public Object p;
    /** Landroid/widget/ImageView; */
    public Object q;

    /** <init>(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$u) self).e = arg1;
        ((api.f2.TabFragment$u) self).i = arg2;
        ((api.f2.TabFragment$u) self).j = arg3;
        ((api.f2.TabFragment$u) self).k = arg4;
        ((api.f2.TabFragment$u) self).l = arg5;
        ((api.f2.TabFragment$u) self).m = arg6;
        ((api.f2.TabFragment$u) self).n = arg7;
        ((api.f2.TabFragment$u) self).o = arg8;
        ((api.f2.TabFragment$u) self).p = arg9;
        ((api.f2.TabFragment$u) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/L;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.f2.TabFragment$u.c(arg1, arg2);
        return;
    }

    /** c(Lf2/L;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
        arg1 = ((api.f2.TabFragment) arg1).getSessionId();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg2).Y0(arg1);
        return;
    }

    /** b(Lcom/adguard/android/ui/view/ConstructIEII;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.f2.TabFragment$u) self).e;
                    o0 = ((api.f2.TabFragment$u) self).i;
                    ((api.f2.BrowserSearchClearableFragment) arg1).B(o0);
                    arg1 = ((api.f2.TabFragment$u) self).e;
                    arg1 = api.f2.TabFragment.n0(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.W4.VisibilityExtensions.b(arg1, i2, i1, o0);
                case 2:
                    arg1 = ((api.f2.TabFragment$u) self).j;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).hide();
                    arg1 = ((api.f2.TabFragment$u) self).k;
                    api.W4.VisibilityExtensions.c(arg1);
                    arg1 = ((api.f2.TabFragment$u) self).l;
                    api.W4.VisibilityExtensions.b(arg1, i2, i1, o0);
                    arg1 = ((api.f2.TabFragment$u) self).m;
                    api.W4.VisibilityExtensions.c(arg1);
                    arg1 = ((api.f2.TabFragment$u) self).n;
                    o0 = ((api.f2.TabFragment$u) self).e;
                    o3 = api.f2.X.$allocate();
                    ((api.f2.X) o3).$init(o0);
                    ((api.android.view.View) arg1).setOnClickListener(o3);
                    arg1 = ((api.f2.TabFragment$u) self).n;
                    i0 = api.e.e.s2;
                    ((api.android.widget.ImageView) arg1).setImageResource(i0);
                    arg1 = ((api.f2.TabFragment$u) self).o;
                    ((api.android.view.View) arg1).setEnabled(i1);
                    arg1 = ((api.f2.TabFragment$u) self).n;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.TabFragment$u) self).p;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.TabFragment$u) self).q;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.TabFragment$u) self).e;
                    arg1 = api.f2.TabFragment.p0(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.appbar.AppBarLayout) arg1).setExpanded(i1);
                case 4:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.view.ConstructIEII.class);
        ((api.f2.TabFragment$u) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
