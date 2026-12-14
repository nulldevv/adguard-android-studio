package lowered.f2;

/** f2.L$w */
public final class L$w {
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
        ((api.f2.L$w) self).e = arg1;
        ((api.f2.L$w) self).i = arg2;
        ((api.f2.L$w) self).j = arg3;
        ((api.f2.L$w) self).k = arg4;
        ((api.f2.L$w) self).l = arg5;
        ((api.f2.L$w) self).m = arg6;
        ((api.f2.L$w) self).n = arg7;
        ((api.f2.L$w) self).o = arg8;
        ((api.f2.L$w) self).p = arg9;
        ((api.f2.L$w) self).q = arg10;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.L$w.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "$search";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg3 = api.f2.L.n0(arg1);
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    iA2 = ((api.android.webkit.WebView) arg3).getProgress();
                    arg3 = api.java.lang.Integer.valueOf(iA2);
                    iA2 = ((api.java.lang.Number) arg3).intValue();
                    i0 = 10;
                    if (iA2 <= i0) { block = 4; continue; }
                case 2:
                    arg3 = api.f2.L.n0(arg1);
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    ((api.android.webkit.WebView) arg3).clearView();
                case 4:
                    arg3 = api.f2.L.n0(arg1);
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    ((api.android.webkit.WebView) arg3).stopLoading();
                case 6:
                    arg3 = api.f2.L.u0(arg1);
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    o0 = api.f2.L$g.Normal;
                    ((api.J5.a) arg3).a(o0);
                case 8:
                    arg3 = api.f2.L.n0(arg1);
                    if (arg3 == null) { block = 12; continue; }
                case 9:
                    arg3 = ((api.android.webkit.WebView) arg3).getUrl();
                    if (arg3 == null) { block = 12; continue; }
                case 10:
                    api.f2.L.G0(arg1, arg2, arg3);
                    arg2 = api.f2.L.o0(arg1);
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    api.f2.L.F0(arg1, arg2, arg3);
                case 12:
                    return;
            }
        }
    }

    /** b(Lcom/adguard/android/ui/view/ConstructIEII;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.f2.L$w) self).e;
                    arg1 = ((api.f2.l) arg1).I();
                    o0 = ((api.f2.L$w) self).e;
                    o0 = ((api.f2.L) o0).b1();
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).n0(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.f2.L$w) self).i;
                    i1 = api.e.e.y3;
                    i2 = 1;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).b(i1, i2);
                    o0 = ((api.f2.L$w) self).i;
                    o1 = api.f2.L$w$a.e;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).setStartIconClickListener(o1);
                    o0 = ((api.f2.L$w) self).i;
                    i1 = 8;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).setMiddleIconVisibility(i1);
                    o0 = ((api.f2.L$w) self).i;
                    o1 = api.f2.L$w$b.e;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o0).setMiddleIconClickListener(o1);
                    o0 = ((api.f2.L$w) self).e;
                    o1 = ((api.f2.L$w) self).i;
                    api.f2.L.H0(o0, o1, arg1);
                    arg1 = ((api.f2.L$w) self).e;
                    arg1 = ((api.f2.l) arg1).G();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    api.W4.r.b(arg1, i1, i2, o0);
                case 4:
                    arg1 = ((api.f2.L$w) self).e;
                    arg1 = api.f2.L.o0(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o3 = ((api.f2.L$w) self).e;
                    api.f2.L.h0(o3, arg1);
                case 6:
                    arg1 = ((api.f2.L$w) self).j;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).show();
                    arg1 = ((api.f2.L$w) self).k;
                    api.W4.r.b(arg1, i1, i2, o0);
                    arg1 = ((api.f2.L$w) self).l;
                    api.W4.r.b(arg1, i1, i2, o0);
                    arg1 = ((api.f2.L$w) self).m;
                    api.W4.r.c(arg1);
                    arg1 = ((api.f2.L$w) self).n;
                    i0 = api.e.e.W0;
                    ((api.android.widget.ImageView) arg1).setImageResource(i0);
                    arg1 = ((api.f2.L$w) self).n;
                    o0 = ((api.f2.L$w) self).e;
                    o3 = ((api.f2.L$w) self).i;
                    o4 = api.f2.Z.$allocate();
                    ((api.f2.Z) o4).$init(o0, o3);
                    ((api.android.view.View) arg1).setOnClickListener(o4);
                    arg1 = ((api.f2.L$w) self).o;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.L$w) self).n;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    arg1 = ((api.f2.L$w) self).p;
                    o0 = ((api.f2.L$w) self).e;
                    o0 = api.f2.L.n0(o0);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.android.webkit.WebView) o0).canGoBack();
                    if (i0 != i2) { block = 9; continue; }
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    ((api.android.view.View) arg1).setEnabled(i0);
                    arg1 = ((api.f2.L$w) self).q;
                    o0 = ((api.f2.L$w) self).e;
                    o0 = api.f2.L.n0(o0);
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    i0 = ((api.android.webkit.WebView) o0).canGoForward();
                    if (i0 != i2) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = i1;
                case 14:
                    ((api.android.view.View) arg1).setEnabled(i2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.view.ConstructIEII.class);
        ((api.f2.L$w) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
