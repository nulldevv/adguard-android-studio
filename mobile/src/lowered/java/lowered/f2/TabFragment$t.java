package lowered.f2;

/** TabFragment.kt (f2.L$t) */
public final class TabFragment$t {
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
        ((api.f2.TabFragment$t) self).e = arg1;
        ((api.f2.TabFragment$t) self).i = arg2;
        ((api.f2.TabFragment$t) self).j = arg3;
        ((api.f2.TabFragment$t) self).k = arg4;
        ((api.f2.TabFragment$t) self).l = arg5;
        ((api.f2.TabFragment$t) self).m = arg6;
        ((api.f2.TabFragment$t) self).n = arg7;
        ((api.f2.TabFragment$t) self).o = arg8;
        ((api.f2.TabFragment$t) self).p = arg9;
        ((api.f2.TabFragment$t) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/L;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.f2.TabFragment$t.c(arg1, arg2);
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
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.f2.TabFragment$t) self).e;
                    arg1 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
                    o0 = ((api.f2.TabFragment$t) self).e;
                    o0 = ((api.f2.TabFragment) o0).getSessionId();
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).n0(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.f2.TabFragment$t) self).i;
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    i1 = 1;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    o0 = ((api.f2.TabFragment$t) self).i;
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) o0).clearFocus();
                case 6:
                    o0 = ((api.f2.TabFragment$t) self).e;
                    o2 = ((api.f2.TabFragment$t) self).i;
                    api.f2.TabFragment.j0(o0, o2, arg1);
                    o0 = ((api.f2.TabFragment$t) self).e;
                    o2 = ((api.f2.TabFragment$t) self).i;
                    api.f2.TabFragment.H0(o0, o2, arg1);
                    o0 = ((api.f2.TabFragment$t) self).e;
                    o0 = api.f2.TabFragment.o0(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.f2.TabFragment$t) self).e;
                    api.f2.TabFragment.i0(o2, o0, arg1);
                case 8:
                    arg1 = ((api.f2.TabFragment$t) self).e;
                    arg1 = api.f2.TabFragment.n0(arg1);
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    api.W4.VisibilityExtensions.c(arg1);
                case 10:
                    arg1 = ((api.f2.TabFragment$t) self).j;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).hide();
                    arg1 = ((api.f2.TabFragment$t) self).k;
                    i0 = 0;
                    o0 = null;
                    i2 = 0;
                    o2 = null;
                    api.W4.VisibilityExtensions.b(arg1, i0, i1, o2);
                    arg1 = ((api.f2.TabFragment$t) self).e;
                    arg1 = ((api.f2.BrowserSearchClearableFragment) arg1).getSuggestionPermissionRequestView();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    api.W4.VisibilityExtensions.b(arg1, i0, i1, o2);
                case 12:
                    arg1 = ((api.f2.TabFragment$t) self).l;
                    api.W4.VisibilityExtensions.b(arg1, i0, i1, o2);
                    arg1 = ((api.f2.TabFragment$t) self).m;
                    api.W4.VisibilityExtensions.c(arg1);
                    arg1 = ((api.f2.TabFragment$t) self).n;
                    o3 = ((api.f2.TabFragment$t) self).e;
                    o4 = api.f2.W.$allocate();
                    ((api.f2.W) o4).$init(o3);
                    ((api.android.view.View) arg1).setOnClickListener(o4);
                    arg1 = ((api.f2.TabFragment$t) self).n;
                    i3 = api.e.e.s2;
                    ((api.android.widget.ImageView) arg1).setImageResource(i3);
                    arg1 = ((api.f2.TabFragment$t) self).o;
                    ((api.android.view.View) arg1).setEnabled(i1);
                    arg1 = ((api.f2.TabFragment$t) self).n;
                    o3 = ((api.f2.TabFragment$t) self).e;
                    o3 = api.f2.TabFragment.n0(o3);
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o2 = ((api.android.webkit.WebView) o3).getUrl();
                case 14:
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    i2 = i1;
                    block = 17; continue;
                case 16:
                    i2 = i0;
                case 17:
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.TabFragment$t) self).p;
                    o2 = ((api.f2.TabFragment$t) self).e;
                    o2 = api.f2.TabFragment.n0(o2);
                    if (o2 == null) { block = 20; continue; }
                case 18:
                    i2 = ((api.android.webkit.WebView) o2).canGoBack();
                    if (i2 != i1) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = i0;
                case 21:
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.TabFragment$t) self).q;
                    o2 = ((api.f2.TabFragment$t) self).e;
                    o2 = api.f2.TabFragment.n0(o2);
                    if (o2 == null) { block = 24; continue; }
                case 22:
                    i2 = ((api.android.webkit.WebView) o2).canGoForward();
                    if (i2 != i1) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i1 = i0;
                case 25:
                    ((api.android.view.View) arg1).setEnabled(i1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.view.ConstructIEII.class);
        ((api.f2.TabFragment$t) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
