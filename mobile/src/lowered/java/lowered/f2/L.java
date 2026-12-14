package lowered.f2;

/** f2.L */
public final class L {
    /** Lf2/L$b; */
    public static Object E;
    /** LC3/a; */
    public static Object F;
    /** Lf2/L$d; */
    public Object A;
    /** Lf2/L$e; */
    public Object B;
    /** Lf2/L$c; */
    public Object C;
    /** Lkotlin/jvm/functions/Function1; */
    public Object D;
    public String o;
    public String p;
    /** Le7/g; */
    public Object q;
    /** Landroid/widget/ImageView; */
    public Object r;
    /** Lcom/adguard/android/ui/view/BrowserWebView; */
    public Object s;
    /** Landroid/widget/TextView; */
    public Object t;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object u;
    /** LJ5/a; */
    public Object v;
    /** Landroid/widget/ImageView; */
    public Object w;
    /** Lb5/a; */
    public Object x;
    /** Landroid/widget/FrameLayout; */
    public Object y;
    /** Lf2/L$d; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.f2.L$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.L$b) o0).$init(o1);
        api.f2.L.E = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.f2.L.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.f2.L.F = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.f2.l) self).$init();
        o0 = "";
        ((api.f2.L) self).o = o0;
        ((api.f2.L) self).p = o0;
        o0 = api.v3.d.a;
        o0 = api.f2.L$A.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.L$A) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.f2.L) self).q = o0;
        o0 = api.f2.L$e.$allocate();
        ((api.f2.L$e) o0).$init(self);
        ((api.f2.L) self).B = o0;
        o0 = api.f2.L$c.$allocate();
        ((api.f2.L$c) o0).$init(self);
        ((api.f2.L) self).C = o0;
        o0 = api.f2.L$i.$allocate();
        ((api.f2.L$i) o0).$init(self);
        ((api.f2.L) self).D = o0;
        return;
    }

    /** A0(Lf2/L;)Z */
    public static int A0(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.L) arg1).m1();
        return iA0;
    }

    /** B0(Lf2/L;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void B0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.f2.L) arg1).n1(arg2, arg3, arg4, arg5);
        return;
    }

    /** C0(Lf2/L;)V */
    public static void C0(Object arg1) throws Throwable {
        ((api.f2.L) arg1).z1();
        return;
    }

    /** D0(Lf2/L;Landroid/view/View;)V */
    public static void D0(Object arg1, Object arg2) throws Throwable {
        ((api.f2.L) arg1).A1(arg2);
        return;
    }

    /** E0(Lf2/L;Ls1/d;)Z */
    public static int E0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.L) arg1).D1(arg2);
        return iA0;
    }

    /** F0(Lf2/L;Landroid/widget/TextView;Ljava/lang/String;)V */
    public static void F0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).E1(arg2, arg3);
        return;
    }

    /** G0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V */
    public static void G0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).F1(arg2, arg3);
        return;
    }

    /** H0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void H0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).I1(arg2, arg3);
        return;
    }

    /** H1(LM4/d;Lf2/L;Landroid/view/View;Landroid/view/View;)V */
    public static void H1(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$popup";
                    api.kotlin.jvm.internal.p.g(arg1, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, arg4);
                    arg4 = "$option";
                    api.kotlin.jvm.internal.p.g(arg3, arg4);
                    iA3 = 2;
                    o0 = new int[iA3];
                    o1 = ((api.f2.L) arg2).u;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o1).getLocationOnScreen(o0);
                case 2:
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    arg4 = new int[iA3];
                    ((api.android.view.View) arg3).getLocationOnScreen(arg4);
                    i2 = 0;
                    o2 = null;
                    i3 = ((int[]) arg4)[i2];
                    iA3 = ((int[]) arg4)[i1];
                    arg2 = ((api.f2.L) arg2).u;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.view.View) arg2).getWidth();
                case 4:
                    i2 = i2 - i3;
                    iA1 = ((api.android.view.View) arg3).getWidth();
                    i2 = i2 - iA1;
                    i0 = i0 - iA3;
                    ((api.M4.d) arg1).a(i2, i0);
                    return;
            }
        }
    }

    /** I0(Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void I0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).O1(arg2, arg3);
        return;
    }

    /** J0(Lf2/L;Ljava/lang/String;Ljava/util/List;Landroid/view/View;)V */
    public static void J0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.L) arg1).P1(arg2, arg3, arg4);
        return;
    }

    /** K1(Lf2/L;Ls1/d;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Landroid/view/View;)V */
    public static void K1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA0 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg5);
                    arg5 = "$tab";
                    api.kotlin.jvm.internal.p.g(arg2, arg5);
                    arg5 = "$activity";
                    api.kotlin.jvm.internal.p.g(arg3, arg5);
                    arg5 = "$option";
                    api.kotlin.jvm.internal.p.g(arg4, arg5);
                    arg5 = api.g5.k.a;
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.f2.L) arg1).s;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.webkit.WebView) o1).getUrl();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.s1.d) arg2).i();
                case 3:
                    o1 = api.android.net.Uri.parse(o1);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o2, o1);
                    arg5 = ((api.g5.k) arg5).a(o0, arg3);
                    o0 = ((api.android.content.Context) arg3).getPackageManager();
                    i1 = 0x20000;
                    arg5 = ((api.android.content.pm.PackageManager) o0).queryIntentActivities(arg5, i1);
                    o0 = "queryIntentActivities(...)";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    o0 = api.s1.c.getEntries();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.c.class);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(arg5, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o5 = ((api.java.lang.Iterable) arg5).iterator();
                case 6:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.android.content.pm.ResolveInfo.class);
                    o6 = ((api.android.content.pm.ResolveInfo) o6).activityInfo;
                    o6 = ((api.android.content.pm.ActivityInfo) o6).packageName;
                    ((api.java.util.Collection) o4).add(o6);
                    block = 6; continue;
                case 8:
                    o3 = ((api.s1.c) o3).getPackageName();
                    i3 = ((api.java.util.List) o4).contains(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o1);
                    block = 4; continue;
                case 10:
                    arg5 = api.f2.L$s.$allocate();
                    o1 = arg5;
                    o3 = arg4;
                    o4 = arg1;
                    o5 = arg3;
                    o6 = arg2;
                    ((api.f2.L$s) o1).$init(o2, o3, o4, o5, o6);
                    arg2 = api.M4.f.a(arg4, arg5);
                    iA2 = 2;
                    arg5 = new int[iA2];
                    o0 = ((api.f2.L) arg1).u;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.android.view.View) o0).getLocationOnScreen(arg5);
                case 12:
                    i0 = 1;
                    iA4 = ((int[]) arg5)[i0];
                    arg3 = new int[iA2];
                    ((api.android.view.View) arg4).getLocationOnScreen(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) arg3)[i1];
                    iA2 = ((int[]) arg3)[i0];
                    arg1 = ((api.f2.L) arg1).u;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.android.view.View) arg1).getWidth();
                case 14:
                    i1 = i1 - i2;
                    iA0 = ((api.android.view.View) arg4).getWidth();
                    i1 = i1 - iA0;
                    iA4 = iA4 - iA2;
                    ((api.M4.d) arg2).a(i1, iA4);
                    return;
            }
        }
    }

    /** M1()V */
    public static void M1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).k();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.f2.L) self).u;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = api.f2.H.$allocate();
                    ((api.f2.H) o2).$init(o1);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o2);
                    return;
            }
        }
    }

    /** N1(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object N1(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$collapsingView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = "windowInsets";
                    api.kotlin.jvm.internal.p.g(arg3, arg2);
                    iA1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(i1);
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    i0 = 0;
                    o0 = null;
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.graphics.Insets) o1).bottom;
                    iA1 = iA1 - i1;
                    i0 = api.z7.l.c(iA1, i0);
                case 2:
                    iA1 = ((api.android.view.View) arg1).getPaddingLeft();
                    i1 = ((api.android.view.View) arg1).getPaddingTop();
                    i2 = ((api.android.view.View) arg1).getPaddingRight();
                    ((api.android.view.View) arg1).setPadding(iA1, i1, i2, i0);
                    return arg3;
            }
        }
    }

    /** O0(Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void O0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$tab";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        api.kotlin.jvm.internal.p.d(arg3);
        ((api.f2.L) arg1).Q1(arg2, arg3);
        return;
    }

    /** U(Lf2/L;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        api.f2.L.v1(arg1, arg2);
        return;
    }

    /** V(Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.L.O0(arg1, arg2, arg3);
        return;
    }

    /** W(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object W(Object arg1, Object arg2) throws Throwable {
        arg1 = api.f2.L.l1(arg1, arg2);
        return arg1;
    }

    /** X(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/L;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.L.u1(arg1, arg2, arg3);
        return;
    }

    /** Y(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.f2.L.N1(arg1, arg2, arg3);
        return arg1;
    }

    /** Y0()Lx5/n; */
    public static Object Y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.L) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.n.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.L.q1(arg1, arg2, arg3);
        return;
    }

    /** a0(Lf2/L;Ls1/d;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.f2.L.K1(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b0(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object b0(Object arg1, Object arg2) throws Throwable {
        arg1 = api.f2.L.k1(arg1, arg2);
        return arg1;
    }

    /** c0(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;Landroid/view/View;)V */
    public static void c0(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.L.r1(arg1, arg2, arg3);
        return;
    }

    /** d0(LM4/d;Lf2/L;Landroid/view/View;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.L.H1(arg1, arg2, arg3, arg4);
        return;
    }

    /** e0(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2) throws Throwable {
        api.f2.L.s1(arg1, arg2);
        return;
    }

    /** f0(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Z)V */
    public static void f0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        api.f2.L.t1(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** g0(Lf2/L;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ls1/d;)V */
    public static void g0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.L) arg1).K0(arg2, arg3, arg4);
        return;
    }

    /** h0(Lf2/L;Landroid/widget/TextView;)V */
    public static void h0(Object arg1, Object arg2) throws Throwable {
        ((api.f2.L) arg1).L0(arg2);
        return;
    }

    /** i0(Lf2/L;Landroid/widget/TextView;Ls1/d;)V */
    public static void i0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).M0(arg2, arg3);
        return;
    }

    /** i1(Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void i1(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.f2.L) self).v;
                    if (oA2 == null) { block = 5; continue; }
                case 2:
                    o0 = api.f2.L$g.SearchWithSuggestions;
                    ((api.J5.a) oA2).a(o0);
                    block = 5; continue;
                case 3:
                    oA2 = ((api.f2.L) self).v;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    o0 = api.f2.L$g.SearchWithoutSuggestions;
                    ((api.J5.a) oA2).a(o0);
                case 5:
                    if (arg3 != 0) { block = 8; continue; }
                case 6:
                    oA2 = ((api.f2.l) self).G();
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    api.W4.r.c(oA2);
                case 8:
                    oA2 = ((api.f2.l) self).E();
                    if (oA2 == null) { block = 10; continue; }
                case 9:
                    ((api.N4.Q) oA2).a();
                    return;
                case 10:
                    arg1 = ((api.f2.l) self).P(arg1, arg4);
                    ((api.f2.l) self).M(arg1);
                    return;
            }
        }
    }

    /** j0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void j0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).N0(arg2, arg3);
        return;
    }

    /** k0(Lf2/L;)V */
    public static void k0(Object arg1) throws Throwable {
        ((api.f2.L) arg1).R0();
        return;
    }

    /** k1(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object k1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "insets";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        return arg2;
    }

    /** l0(Lf2/L;Lv2/k;)Z */
    public static int l0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.L) arg1).S0(arg2);
        return iA0;
    }

    /** l1(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object l1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "insets";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        return arg2;
    }

    /** m0(Lf2/L;Lv2/k;)Z */
    public static int m0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.L) arg1).T0(arg2);
        return iA0;
    }

    /** n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView; */
    public static Object n0(Object arg1) throws Throwable {
        arg1 = ((api.f2.L) arg1).s;
        return arg1;
    }

    /** o0(Lf2/L;)Landroid/widget/TextView; */
    public static Object o0(Object arg1) throws Throwable {
        arg1 = ((api.f2.L) arg1).t;
        return arg1;
    }

    /** p0(Lf2/L;)Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public static Object p0(Object arg1) throws Throwable {
        arg1 = ((api.f2.L) arg1).u;
        return arg1;
    }

    /** q0(Lf2/L;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object q0(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.f2.L) arg1).W0(arg2, arg3);
        return arg1;
    }

    /** q1(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Landroid/view/View;)V */
    public static void q1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA2 = ((api.android.webkit.WebView) arg1).canGoBack();
                    i0 = 1;
                    if (iA2 != i0) { block = 3; continue; }
                case 2:
                    ((api.android.webkit.WebView) arg1).goBack();
                    block = 4; continue;
                case 3:
                    arg1 = ((api.f2.l) arg2).I();
                    arg3 = ((api.f2.L) arg2).o;
                    iA1 = ((api.f2.L) arg2).m1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).b0(arg3, iA1);
                case 4:
                    return;
            }
        }
    }

    /** r0(Lf2/L;ZZ)I */
    public static int r0(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.L) arg1).X0(arg2, arg3);
        return iA0;
    }

    /** r1(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;Landroid/view/View;)V */
    public static void r1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.webkit.WebView) arg1).canGoForward();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    iA2 = i1;
                case 3:
                    ((api.android.view.View) arg2).setEnabled(iA2);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.webkit.WebView) arg1).goForward();
                case 5:
                    return;
            }
        }
    }

    /** s0(Lf2/L;)Lx5/n; */
    public static Object s0(Object arg1) throws Throwable {
        arg1 = ((api.f2.L) arg1).Y0();
        return arg1;
    }

    /** s1(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;)V */
    public static void s1(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) arg1).setExpanded(iA1);
        return;
    }

    /** t0(Lf2/L;Ls1/d;)Landroid/graphics/drawable/Drawable; */
    public static Object t0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.f2.L) arg1).Z0(arg2);
        return arg1;
    }

    /** t1(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Z)V */
    public static void t1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg8 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, arg8);
                    if (arg9 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    api.kotlin.jvm.internal.p.d(arg3);
                    ((api.f2.l) arg2).B(arg3);
                    ((api.f2.L) arg2).F1(arg3, arg1);
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    ((api.f2.L) arg2).E1(arg4, arg1);
                case 5:
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg3).s();
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg3).getTrimmedText();
                    ((api.f2.L) arg2).x1(arg1);
                    arg2 = ((api.f2.L) arg2).B;
                    ((api.f2.L$e) arg2).a(arg1);
                    iA0 = 0;
                    arg1 = null;
                    ((api.android.view.View) arg5).setEnabled(iA0);
                    ((api.android.view.View) arg6).setEnabled(iA0);
                    ((api.android.view.View) arg7).setEnabled(iA0);
                    block = 10; continue;
                case 6:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.f(arg2);
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    ((api.f2.L) arg2).o1(arg1);
                    arg1 = ((api.f2.L) arg2).v;
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    arg1 = ((api.J5.a) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.f2.L$g.class);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    arg2 = ((api.f2.L) arg2).v;
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    ((api.J5.a) arg2).a(arg1);
                case 10:
                    return;
            }
        }
    }

    /** u0(Lf2/L;)LJ5/a; */
    public static Object u0(Object arg1) throws Throwable {
        arg1 = ((api.f2.L) arg1).v;
        return arg1;
    }

    /** u1(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/L;Landroid/view/View;)V */
    public static void u1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getEditTextView();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).clearFocus();
                case 2:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.f(arg2);
                    ((api.f2.l) arg2).T();
                    return;
            }
        }
    }

    /** v0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V */
    public static void v0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.L) arg1).e1(arg2, arg3, arg4);
        return;
    }

    /** v1(Lf2/L;Landroid/view/View;)V */
    public static void v1(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.f2.l) arg1).I();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).P0();
        return;
    }

    /** w0(Lf2/L;Landroid/webkit/WebView;LK2/h$b;)V */
    public static void w0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).f1(arg2, arg3);
        return;
    }

    /** x0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V */
    public static void x0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.L) arg1).g1(arg2, arg3, arg4);
        return;
    }

    /** y0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V */
    public static void y0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.L) arg1).h1(arg2, arg3);
        return;
    }

    /** z0(Lf2/L;Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void z0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.f2.L) arg1).i1(arg2, arg3, arg4, arg5);
        return;
    }

    /** z1()V */
    public static void z1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f2.L$g.InProgress;
                    ((api.J5.a) o0).a(o1);
                case 2:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.webkit.WebView) o0).reload();
                case 4:
                    return;
            }
        }
    }

    /** A1(Landroid/view/View;)V */
    public static void A1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.f2.L$q.$allocate();
                    ((api.f2.L$q) o0).$init(arg1, arg1);
                    api.androidx.core.view.OneShotPreDrawListener.add(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** B1()V */
    public static void B1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0x1010054;
                    o1 = new int[] {i1};
                    o1 = ((api.android.content.Context) o0).obtainStyledAttributes(o1);
                    o2 = "obtainStyledAttributes(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.android.content.res.TypedArray) o1).getDrawable(i2);
                    ((api.android.view.Window) o0).setBackgroundDrawable(o2);
                case 4:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    return;
            }
        }
    }

    /** C1()V */
    public static void C1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.WebView) o0).onResume();
                case 2:
                    return;
            }
        }
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.PrivateBrowserScreen;
        return o0;
    }

    /** D1(Ls1/d;)Z */
    public static int D1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.s1.d) arg1).i();
        arg1 = api.android.net.Uri.parse(arg1);
        arg1 = ((api.android.net.Uri) arg1).getScheme();
        o0 = "https";
        iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
        return iA1;
    }

    /** E1(Landroid/widget/TextView;Ljava/lang/String;)V */
    public static void E1(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    return;
                case 2:
                    arg2 = ((api.f2.L) self).W0(arg2, arg2);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    return;
            }
        }
    }

    /** F1(Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V */
    public static void F1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.L) self).B;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).r(o0);
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setText(arg2);
        arg2 = ((api.f2.L) self).B;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).k(arg2);
        return;
    }

    /** G1(Landroid/view/View;Ljava/lang/String;Lv2/k;Ljava/lang/Integer;)V */
    public static void G1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.f2.L$r.$allocate();
        ((api.f2.L$r) o0).$init(self, arg3, arg4, arg2);
        arg2 = api.M4.f.a(arg1, o0);
        arg3 = api.f2.B.$allocate();
        ((api.f2.B) arg3).$init(arg2, self, arg1);
        ((api.android.view.View) arg1).setOnClickListener(arg3);
        return;
    }

    /** I1(Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void I1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        i0 = api.e.f.t3;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.f2.L) self).J1(o0, arg2);
        iA2 = api.e.e.u0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        api.p5.d$a.a(arg1, iA2, i2, i0, o1);
        iA2 = api.e.l.Q;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setEndImageTalkback(iA2);
        return;
    }

    /** J(Ljava/lang/String;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.f2.l) self).I();
        o1 = ((api.f2.L) self).o;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).t0(o1, arg1);
        return;
    }

    /** J1(Landroid/view/View;Ls1/d;)V */
    public static void J1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.f2.I.$allocate();
                    ((api.f2.I) o1).$init(self, arg2, o0, arg1);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f2.l) self).I();
        o1 = ((api.f2.L) self).o;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).g1(o1);
        return;
    }

    /** K0(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ls1/d;)V */
    public static void K0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.content.Context) o0).getApplicationContext();
                    o2 = api.android.content.pm.ShortcutManager.class;
                    o1 = api.androidx.core.content.ContextCompat.getSystemService(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.android.content.pm.ShortcutManager.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = ((api.android.content.pm.ShortcutManager) o1).isRequestPinShortcutSupported();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = api.android.content.Intent.$allocate();
                    o3 = ((api.android.content.Context) o0).getApplicationContext();
                    o4 = api.com.adguard.android.ui.activity.ShortcutPrivateBrowserRoutingActivity.class;
                    ((api.android.content.Intent) o2).$init(o3, o4);
                    o3 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o2).setAction(o3);
                    o3 = ((api.f2.L) self).o;
                    o3 = api.android.net.Uri.parse(o3);
                    ((api.android.content.Intent) o2).setData(o3);
                    i3 = 0x80000;
                    ((api.android.content.Intent) o2).addFlags(i3);
                    o3 = "SESSION_ID";
                    o4 = ((api.f2.L) self).o;
                    o3 = api.e7.t.a(o3, o4);
                    o4 = ((api.s1.d) arg3).i();
                    o5 = "INITIAL_INPUT";
                    o4 = api.e7.t.a(o5, o4);
                    o3 = new api.e7.n[] {(api.e7.n) o3, (api.e7.n) o4};
                    o3 = api.androidx.core.os.BundleKt.bundleOf(o3);
                    ((api.android.content.Intent) o2).putExtras(o3);
                    o3 = api.android.content.pm.ShortcutInfo$Builder.$allocate();
                    o4 = ((api.f2.L) self).o;
                    ((api.android.content.pm.ShortcutInfo$Builder) o3).$init(o0, o4);
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    arg1 = ((api.s1.d) arg3).i();
                    arg1 = api.android.net.Uri.parse(arg1);
                    arg1 = ((api.android.net.Uri) arg1).getHost();
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.s1.d) arg3).i();
                case 9:
                    api.kotlin.jvm.internal.p.d(arg1);
                case 10:
                    iA3 = 15;
                    arg1 = api.N8.o.m1(arg1, iA3);
                    arg1 = ((api.android.content.pm.ShortcutInfo$Builder) o3).setShortLabel(arg1);
                    iA3 = 0;
                    arg3 = null;
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    i7 = 7;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = arg2;
                    arg2 = api.androidx.core.graphics.drawable.DrawableKt.toBitmap$default(o3, i4, i5, o6, i7, o8);
                    block = 13; continue;
                case 12:
                    arg2 = arg3;
                case 13:
                    arg2 = api.android.graphics.drawable.Icon.createWithBitmap(arg2);
                    arg1 = ((api.android.content.pm.ShortcutInfo$Builder) arg1).setIcon(arg2);
                    arg1 = ((api.android.content.pm.ShortcutInfo$Builder) arg1).setIntent(o2);
                    arg1 = ((api.android.content.pm.ShortcutInfo$Builder) arg1).build();
                    arg2 = "build(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg2 = ((api.android.content.pm.ShortcutManager) o1).getPinnedShortcuts();
                    o0 = "getPinnedShortcuts(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ShortcutInfo.class);
                    o2 = ((api.android.content.pm.ShortcutInfo) o2).getId();
                    o3 = ((api.f2.L) self).o;
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = arg3;
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutInfo.class);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    arg1 = api.f7.q.e(arg1);
                    ((api.android.content.pm.ShortcutManager) o1).updateShortcuts(arg1);
                    return;
                case 20:
                    ((api.android.content.pm.ShortcutManager) o1).requestPinShortcut(arg1, arg3);
                    return;
            }
        }
    }

    /** L0(Landroid/widget/TextView;)V */
    public static void L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        i1 = api.e.e.H3;
        o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
        api.com.adguard.mobile.multikit.common.ui.extension.g.b(o0);
        i1 = 0;
        o1 = null;
        ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(o0, o1, o1, o1);
        return;
    }

    /** L1(Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V */
    public static void L1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = ((api.f2.l) self).F();
                    if (o11 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o12 = api.J5.b.$allocate();
                    ((api.J5.b) o12).$init(o11);
                    o13 = api.f2.L$g.Normal;
                    o14 = api.f2.L$t.$allocate();
                    o0 = o14;
                    o1 = self;
                    o2 = o11;
                    o3 = arg4;
                    o4 = arg3;
                    o5 = arg2;
                    o6 = arg1;
                    o7 = arg6;
                    o8 = arg5;
                    o9 = arg7;
                    o10 = arg8;
                    ((api.f2.L$t) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.b) o12).a(o13, o14);
                    o13 = api.f2.L$g.SearchWithoutSuggestions;
                    o14 = api.f2.L$u.$allocate();
                    o0 = o14;
                    ((api.f2.L$u) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.b) o12).a(o13, o14);
                    o13 = api.f2.L$g.SearchWithSuggestions;
                    o14 = api.f2.L$v.$allocate();
                    o0 = o14;
                    ((api.f2.L$v) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.b) o12).a(o13, o14);
                    o13 = api.f2.L$g.InProgress;
                    o14 = api.f2.L$w.$allocate();
                    o0 = o14;
                    ((api.f2.L$w) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o0 = ((api.J5.b) o12).a(o13, o14);
                    o0 = ((api.J5.b) o0).b();
                    ((api.f2.L) o1).v = o0;
                    return;
            }
        }
    }

    /** M0(Landroid/widget/TextView;Ls1/d;)V */
    public static void M0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = ((api.f2.L) self).a1(arg2);
        i0 = ((api.f2.L) self).c1(o0);
        arg2 = ((api.s1.d) arg2).c();
        iA2 = ((api.f2.L) self).S0(arg2);
        iA2 = ((api.f2.L) self).d1(iA2);
        i1 = 0;
        o1 = null;
        ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(i0, i1, iA2, i1);
        return;
    }

    /** N0(Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void N0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).w;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f2.A.$allocate();
                    ((api.f2.A) o1).$init(self, arg2);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    o0 = ((api.f2.L) self).w;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 1;
                    ((api.android.view.View) o0).setImportantForAccessibility(i1);
                case 5:
                    i0 = api.e.f.G6;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.s1.d) arg2).g();
                    o2 = ((api.s1.d) arg2).c();
                    o3 = ((api.s1.d) arg2).a();
                    ((api.f2.L) self).G1(o0, o1, o2, o3);
                    o0 = ((api.f2.L) self).a1(arg2);
                    i1 = ((api.f2.L) self).U0(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.l$a.a(arg1, i1, i2, i3, o4);
                    i0 = ((api.f2.L) self).V0(o0);
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setStartIconTalkback(i0);
                    o0 = ((api.s1.d) arg2).c();
                    i0 = ((api.f2.L) self).S0(o0);
                    iA2 = ((api.s1.d) arg2).e();
                    iA2 = ((api.f2.L) self).X0(i0, iA2);
                    api.p5.i$a.a(arg1, iA2, i2, i3, o4);
                    iA2 = api.e.l.T;
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setMiddleIconTalkback(iA2);
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setMiddleIconVisibility(i2);
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    o2 = ((api.f2.l) self).F();
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.view.ConstructIEII) o2).getText();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.lang.Object) o2).$toString();
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).k1(o1, o2);
                    return;
            }
        }
    }

    /** O1(Ls1/d;Landroid/view/View;)V */
    public static void O1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o7 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.s1.d) arg1).i();
                    o0 = api.android.net.Uri.parse(o0);
                    o0 = ((api.android.net.Uri) o0).getHost();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.s1.d) arg1).i();
                case 4:
                    o4 = o0;
                    api.kotlin.jvm.internal.p.d(o4);
                    o3 = ((api.f2.L) self).Z0(arg1);
                    o5 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o5).$init();
                    o8 = api.y4.f.FollowParent;
                    o9 = api.f2.L$x.$allocate();
                    o0 = o9;
                    o1 = o7;
                    o2 = self;
                    o6 = arg1;
                    ((api.f2.L$x) o0).$init(o1, o2, o3, o4, o5, o6);
                    arg1 = "Add shortcut";
                    api.C4.i.a(o7, arg1, o8, arg2, o9);
                    return;
            }
        }
    }

    /** P0()V */
    public static void P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).S(o1);
                    api.com.adguard.mobile.multikit.common.ui.extension.i.f(self);
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).clearFocus();
                case 3:
                    o0 = ((api.f2.L) self).B;
                    i1 = 0;
                    o1 = null;
                    ((api.f2.L$e) o0).a(o1);
                    return;
            }
        }
    }

    /** P1(Ljava/lang/String;Ljava/util/List;Landroid/view/View;)V */
    public static void P1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.y4.f.FollowParent;
                    o2 = api.f2.L$y.$allocate();
                    ((api.f2.L$y) o2).$init(arg2, arg1, self);
                    arg1 = "Open in other browser";
                    api.C4.c.a(o0, arg1, o1, arg3, o2);
                    return;
            }
        }
    }

    /** Q0(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V */
    public static void Q0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 5:
                    return;
            }
        }
    }

    /** Q1(Ls1/d;Landroid/view/View;)V */
    public static void Q1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o1).$init();
                    o2 = api.y4.f.FollowParent;
                    o3 = api.f2.L$z.$allocate();
                    ((api.f2.L$z) o3).$init(self, arg1, o1);
                    arg1 = "Secure dialog";
                    api.C4.i.a(o0, arg1, o2, arg2, o3);
                    return;
            }
        }
    }

    /** R0()V */
    public static void R0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).x;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.f2.L) self).x = o1;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.c) o0).a();
                case 4:
                    return;
            }
        }
    }

    /** R1()V */
    public static void R1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.app.Activity) o0).getWindow();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.android.view.Window) o1).getDecorView();
                    o3 = "getDecorView(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o1 = api.androidx.core.view.WindowCompat.getInsetsController(o1, o2);
                    o2 = "getInsetsController(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o1).show(i2);
                    ((api.f2.L) self).B1();
                    i1 = 0x1020002;
                    o1 = ((api.android.app.Activity) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    o2 = ((api.f2.L) self).z;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i4 = ((api.f2.L$d) o2).b();
                    i5 = ((api.f2.L$d) o2).d();
                    i6 = ((api.f2.L$d) o2).c();
                    i2 = ((api.f2.L$d) o2).a();
                    ((api.android.view.View) o1).setPadding(i4, i5, i6, i2);
                    ((api.f2.L) self).z = o3;
                case 6:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.android.view.ViewGroup) o1).getChildAt(i2);
                    i4 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    o4 = ((api.f2.L) self).A;
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    i5 = ((api.f2.L$d) o4).b();
                    i6 = ((api.f2.L$d) o4).d();
                    i7 = ((api.f2.L$d) o4).c();
                    i4 = ((api.f2.L$d) o4).a();
                    ((api.android.view.View) o2).setPadding(i5, i6, i7, i4);
                    ((api.f2.L) self).A = o3;
                case 12:
                    i2 = (o0 instanceof api.com.adguard.android.ui.activity.PrivateBrowserActivity ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.activity.PrivateBrowserActivity.class);
                    block = 15; continue;
                case 14:
                    o0 = o3;
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).z();
                    o3 = api.e7.E.a;
                case 17:
                    if (o3 != null) { block = 19; continue; }
                case 18:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(o1);
                case 19:
                    return;
            }
        }
    }

    /** S0(Lv2/k;)Z */
    public static int S0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = api.v2.k$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = api.v2.k$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.v2.k$c.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 8:
                    o0 = api.v2.k$d.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.v2.k$e.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    iA1 = 1;
                case 12:
                    return iA1;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** T0(Lv2/k;)Z */
    public static int T0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = api.v2.k$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = api.v2.k$c.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.v2.k$e.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 8:
                    o0 = api.v2.k$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.v2.k$d.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    iA1 = 1;
                case 12:
                    return iA1;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** U0(Lf2/L$f;)I */
    public static int U0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.L$h.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.e.I1;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.e.Z2;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.e.H1;
                case 7:
                    return iA1;
            }
        }
    }

    /** V0(Lf2/L$f;)I */
    public static int V0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.L$h.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.R;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.S;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.V;
                case 7:
                    return iA1;
            }
        }
    }

    /** W0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object W0(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    try {
                        arg2 = api.java.net.URI.$allocate();
                        ((api.java.net.URI) arg2).$init(arg1);
                        arg2 = ((api.java.net.URI) arg2).getHost();
                        api.kotlin.jvm.internal.p.d(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    arg1 = arg2;
                case 4:
                    return arg1;
            }
        }
    }

    /** X0(ZZ)I */
    public static int X0(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.e.e.o;
                    block = 10; continue;
                case 3:
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.e.e.m;
                    block = 10; continue;
                case 6:
                    if (arg1 == 0) { block = 9; continue; }
                case 7:
                    if (arg2 != 0) { block = 9; continue; }
                case 8:
                    arg1 = api.e.e.F;
                    block = 10; continue;
                case 9:
                    arg1 = api.e.e.n;
                case 10:
                    return arg1;
            }
        }
    }

    /** Z0(Ls1/d;)Landroid/graphics/drawable/Drawable; */
    public static Object Z0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.s1.d) arg1).d();
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = api.e.e.i3;
                    arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, i0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "callback";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = ((api.f2.L) self).s;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    api.W4.r.b(arg2, i2, i1, o0);
                case 2:
                    arg2 = ((api.f2.L) self).y;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i4 = -1;
                    ((api.android.widget.FrameLayout$LayoutParams) o3).$init(i4, i4);
                    ((api.android.view.ViewGroup) arg2).addView(arg1, o3);
                case 4:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA2 = 6;
                    ((api.android.app.Activity) arg1).setRequestedOrientation(iA2);
                case 7:
                    ((api.f2.L) self).j1();
                    arg1 = ((api.f2.l) self).F();
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    api.W4.r.b(arg1, i2, i1, o0);
                case 9:
                    arg1 = ((api.f2.L) self).u;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    api.W4.r.b(arg1, i2, i1, o0);
                case 11:
                    arg1 = ((api.f2.L) self).t;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    api.W4.r.b(arg1, i2, i1, o0);
                case 13:
                    arg1 = ((api.f2.l) self).G();
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    api.W4.r.b(arg1, i2, i1, o0);
                case 15:
                    arg1 = ((api.f2.L) self).y;
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    api.W4.r.c(arg1);
                case 17:
                    return;
            }
        }
    }

    /** a1(Ls1/d;)Lf2/L$f; */
    public static Object a1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s1.d) arg1).b();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.s1.d) arg1).b();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.H0.a) o0).k();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.f2.L$f.Secure;
                    block = 8; continue;
                case 4:
                    o0 = ((api.s1.d) arg1).b();
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    iA1 = ((api.f2.L) self).D1(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.f2.L$f.NotAvailable;
                    block = 8; continue;
                case 7:
                    arg1 = api.f2.L$f.NotSecure;
                case 8:
                    return arg1;
            }
        }
    }

    /** b1()Ljava/lang/String; */
    public static Object b1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.L) self).o;
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.L) self).D();
        return o0;
    }

    /** c1(Lf2/L$f;)I */
    public static int c1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.L$h.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.e.K1;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.e.a3;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.e.J1;
                case 7:
                    return iA1;
            }
        }
    }

    /** d1(Z)I */
    public static int d1(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.e.e.H;
                    block = 3; continue;
                case 2:
                    arg1 = api.e.e.I;
                case 3:
                    return arg1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).y;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 2:
                    o0 = ((api.f2.L) self).y;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.W4.r.b(o0, i3, i1, o2);
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = -1;
                    ((api.android.app.Activity) o0).setRequestedOrientation(i1);
                case 7:
                    ((api.f2.L) self).R1();
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    api.W4.r.c(o0);
                case 9:
                    o0 = ((api.f2.L) self).u;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    api.W4.r.c(o0);
                case 11:
                    o0 = ((api.f2.L) self).t;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    api.W4.r.c(o0);
                case 13:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    api.W4.r.c(o0);
                case 15:
                    return;
            }
        }
    }

    /** e1(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V */
    public static void e1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.K2.h$a) arg3).d();
        i1 = ((api.K2.h$a) arg3).g();
        ((api.com.adguard.android.ui.view.BrowserWebView) arg1).e(o0, i1);
        arg1 = ((api.f2.l) self).I();
        o0 = ((api.f2.L) self).o;
        o1 = ((api.K2.h$a) arg3).e();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).t0(o0, o1);
        iA1 = ((api.K2.h$a) arg3).f();
        iA1 = ((api.f2.l) self).H(iA1);
        ((api.android.widget.ImageView) arg2).setImageResource(iA1);
        return;
    }

    /** f1(Landroid/webkit/WebView;LK2/h$b;)V */
    public static void f1(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.K2.h$b) arg2).d();
                    ((api.android.webkit.WebView) arg1).loadUrl(arg2);
                    arg1 = ((api.f2.L) self).v;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.f2.L$g.InProgress;
                    ((api.J5.a) arg1).a(arg2);
                case 2:
                    return;
            }
        }
    }

    /** g1(Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V */
    public static void g1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) arg1).getConfigured();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.f2.l) self).I();
                    arg2 = ((api.f2.L) self).o;
                    arg3 = ((api.f2.L) self).p;
                    o0 = ((api.f2.L) self).D;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).U0(arg2, arg3, o0, self);
                    return;
                case 2:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K2.h$c) arg3).d();
                    arg1 = ((api.v2.o) arg1).b();
                case 4:
                    ((api.f2.L) self).o1(arg1);
                    arg1 = ((api.K2.h$c) arg3).d();
                    i0 = (arg1 instanceof api.v2.o$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.f2.L) self).v;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.f2.L$g.InProgress;
                    ((api.J5.a) arg1).a(o0);
                case 7:
                    arg1 = ((api.K2.h$c) arg3).d();
                    arg1 = bridge.Runtime.cast(arg1, api.v2.o$a.class);
                    iA1 = ((api.v2.o$a) arg1).c();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg2).setProgress(iA1);
                    block = 11; continue;
                case 8:
                    iA1 = (arg1 instanceof api.v2.o$b ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.f2.L) self).v;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    arg2 = api.f2.L$g.Normal;
                    ((api.J5.a) arg1).a(arg2);
                case 11:
                    return;
            }
        }
    }

    /** h1(Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V */
    public static void h1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = ((api.K2.h$d) arg2).d();
        iA2 = ((api.K2.h$d) arg2).e();
        ((api.com.adguard.android.ui.view.BrowserWebView) arg1).e(o0, iA2);
        return;
    }

    /** j1()V */
    public static void j1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.app.Activity) o0).getWindow();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.android.view.Window) o1).getDecorView();
                    o3 = "getDecorView(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o2 = api.androidx.core.view.WindowCompat.getInsetsController(o1, o2);
                    o3 = "getInsetsController(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i3 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).hide(i3);
                    i3 = 2;
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).setSystemBarsBehavior(i3);
                    o2 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i3 = api.e.c.b;
                    i3 = ((api.android.content.Context) o0).getColor(i3);
                    ((api.android.graphics.drawable.ColorDrawable) o2).$init(i3);
                    ((api.android.view.Window) o1).setBackgroundDrawable(o2);
                    i1 = 0x1020002;
                    o0 = ((api.android.app.Activity) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o1 = api.f2.L$d.$allocate();
                    i2 = ((api.android.view.View) o0).getPaddingLeft();
                    i3 = ((api.android.view.View) o0).getPaddingTop();
                    i4 = ((api.android.view.View) o0).getPaddingRight();
                    i5 = ((api.android.view.View) o0).getPaddingBottom();
                    ((api.f2.L$d) o1).$init(i2, i3, i4, i5);
                    ((api.f2.L) self).z = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setPadding(i1, i1, i1, i1);
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o3 = api.f2.L$d.$allocate();
                    i4 = ((api.android.view.View) o2).getPaddingLeft();
                    i5 = ((api.android.view.View) o2).getPaddingTop();
                    i6 = ((api.android.view.View) o2).getPaddingRight();
                    i7 = ((api.android.view.View) o2).getPaddingBottom();
                    ((api.f2.L$d) o3).$init(i4, i5, i6, i7);
                    ((api.f2.L) self).A = o3;
                    ((api.android.view.View) o2).setPadding(i1, i1, i1, i1);
                case 9:
                    o1 = api.f2.J.$allocate();
                    ((api.f2.J) o1).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o0 = api.f2.K.$allocate();
                    ((api.f2.K) o0).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o2, o0);
                case 11:
                    return;
            }
        }
    }

    /** m1()Z */
    public static int m1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = "OPENED_FROM_EXTERNAL_LINK";
                    i0 = ((api.android.os.BaseBundle) o0).getBoolean(o2);
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
            }
        }
    }

    /** n1(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void n1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.intent.action.VIEW";
                    o3 = api.android.net.Uri.parse(arg2);
                    ((api.android.content.Intent) o1).$init$2(o2, o3);
                    ((api.android.content.Intent) o1).setPackage(arg3);
                case 5:
                    try {
                        ((api.androidx.fragment.app.Fragment) self).startActivity(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o1 = caughtError;
                    o2 = api.f2.L.F;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg3);
                    arg3 = " application with url ";
                    ((api.java.lang.StringBuilder) o3).append(arg3);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).error(arg2, o1);
                    arg2 = api.a5.h.$allocate();
                    ((api.a5.h) arg2).$init(o0);
                    arg1 = ((api.a5.b) arg2).f(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    iA2 = api.e.l.lA;
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getString(iA2, arg3);
                    arg3 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    arg1 = ((api.a5.b) arg1).v(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.a5.b) arg1).k(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    arg1 = ((api.a5.b) arg1).j();
                    arg1 = bridge.Runtime.cast(arg1, api.b5.a.class);
                    ((api.f2.L) self).x = arg1;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.b5.c) arg1).d();
                case 9:
                    return;
            }
        }
    }

    /** o1(Ljava/lang/String;)V */
    public static void o1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.l) self).F();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.f2.L) self).s;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getTrimmedText();
                    o1 = ((api.android.webkit.WebView) o1).getUrl();
                    i3 = 2;
                    o4 = "://";
                    i5 = 0;
                    o5 = null;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.N8.o.Q0(o1, o4, o5, i3, o5);
                    block = 7; continue;
                case 6:
                    o1 = o5;
                case 7:
                    i1 = api.kotlin.jvm.internal.p.b(o2, o1);
                    if (i1 != 0) { block = 13; continue; }
                case 8:
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    o1 = api.N8.o.Q0(arg1, o4, o5, i3, o5);
                    if (o1 == null) { block = 13; continue; }
                case 10:
                    i2 = 1;
                    o2 = new char[i2];
                    i3 = 47;
                    i4 = 0;
                    o4 = null;
                    ((char[]) o2)[i4] = (char) i3;
                    o1 = api.N8.o.e1(o1, o2);
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    ((api.f2.L) self).F1(o0, o1);
                    o0 = ((api.f2.L) self).t;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.f2.L) self).E1(o0, arg1);
                case 13:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.W1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.f2.l) self).$parent$onDestroyView();
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).X(o1);
                    o0 = ((api.f2.L) self).w;
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.AnimationView ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.f2.L) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 5:
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = api.e.f.G6;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.AnimationView ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    block = 11; continue;
                case 10:
                    o0 = o2;
                case 11:
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.f2.L) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 13:
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    i1 = api.e.f.t3;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    block = 16; continue;
                case 15:
                    o0 = o2;
                case 16:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.AnimationView ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    block = 19; continue;
                case 18:
                    o0 = o2;
                case 19:
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    ((api.f2.L) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 21:
                    ((api.f2.l) self).M(o2);
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = ((api.f2.L) self).s;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.webkit.WebView) o0).getUrl();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "LAST_OPENED_URL";
                    ((api.android.os.BaseBundle) arg1).putString(o2, o0);
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 16; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 16; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) o0).getText();
                    if (o0 == null) { block = 16; continue; }
                case 6:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    if (o0 == null) { block = 16; continue; }
                case 7:
                    o2 = ((api.f2.L) self).v;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.J5.a) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.f2.L$g.class);
                    block = 10; continue;
                case 9:
                    o2 = o1;
                case 10:
                    o3 = api.f2.L$g.SearchWithoutSuggestions;
                    if (o2 == o3) { block = 15; continue; }
                case 11:
                    o2 = ((api.f2.L) self).v;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o2 = ((api.J5.a) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.f2.L$g.class);
                    block = 14; continue;
                case 13:
                    o2 = o1;
                case 14:
                    o3 = api.f2.L$g.SearchWithSuggestions;
                    if (o2 != o3) { block = 16; continue; }
                case 15:
                    o1 = o0;
                case 16:
                    o0 = "SAVED_SEARCH_INPUT";
                    ((api.android.os.BaseBundle) arg1).putString(o0, o1);
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.android.webkit.WebView) o0).saveState(arg1);
                case 18:
                    o0 = "WEBVIEW_CHROMIUM_STATE";
                    o1 = ((api.android.os.Bundle) arg1).getByteArray(o0);
                    if (o1 == null) { block = 21; continue; }
                case 19:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0x19000;
                    if (i1 <= i2) { block = 21; continue; }
                case 20:
                    ((api.android.os.Bundle) arg1).remove(o0);
                case 21:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null;
        int i0 = 0, i1 = 0, i2 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = arg1;
                    o11 = arg2;
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(o10, o0);
                    ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i12 = 0;
                    o12 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "SESSION_ID";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o1);
                    block = 3; continue;
                case 2:
                    o0 = o12;
                case 3:
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(o9, i2, o12, i1, o12);
                    return;
                case 5:
                    ((api.f2.L) o9).o = o0;
                    o13 = "LAST_OPENED_URL";
                    if (o11 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.os.BaseBundle) o11).getString(o13);
                    if (o0 != null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o3 = "INITIAL_INPUT";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o3);
                    block = 10; continue;
                case 9:
                    o0 = o12;
                case 10:
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(o9, i2, o12, i1, o12);
                    return;
                case 12:
                    ((api.f2.L) o9).p = o0;
                    i0 = api.e.f.y1;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.com.adguard.android.ui.view.BrowserWebView.class);
                    ((api.f2.L) o9).s = o14;
                    o0 = ((api.android.view.View) o14).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    block = 15; continue;
                case 14:
                    o0 = o12;
                case 15:
                    if (o0 == null) { block = 22; continue; }
                case 16:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    if (o0 == null) { block = 22; continue; }
                case 17:
                    i1 = (o0 instanceof api.com.adguard.android.ui.view.BottomAppBarBehavior ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.view.BottomAppBarBehavior.class);
                    block = 20; continue;
                case 19:
                    o0 = o12;
                case 20:
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i1 = api.e.f.D5;
                    o1 = new int[] {i1};
                    ((api.com.adguard.android.ui.view.BottomAppBarBehavior) o0).a(o1);
                case 22:
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o15 = o0;
                    o15 = bridge.Runtime.cast(o15, api.com.adguard.android.ui.view.ConstructIEII.class);
                    ((api.f2.l) o9).N(o15);
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.android.widget.TextView.class);
                    ((api.f2.L) o9).t = o8;
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.f2.L) o9).u = o7;
                    i0 = api.e.f.A9;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.androidx.appcompat.widget.Toolbar.class);
                    i0 = api.e.f.s7;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o16 = o0;
                    o16 = bridge.Runtime.cast(o16, api.android.view.ViewGroup.class);
                    i0 = api.e.f.y7;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o17 = o0;
                    o17 = bridge.Runtime.cast(o17, api.com.google.android.material.progressindicator.LinearProgressIndicator.class);
                    i0 = api.e.f.A8;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o18 = o0;
                    o18 = bridge.Runtime.cast(o18, api.androidx.recyclerview.widget.RecyclerView.class);
                    i0 = api.e.f.L8;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup.class);
                    i0 = api.e.f.c2;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    i0 = api.e.f.m1;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    i0 = api.e.f.W3;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    i0 = api.e.f.Y7;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o19 = o0;
                    o19 = bridge.Runtime.cast(o19, api.android.widget.ImageView.class);
                    i0 = api.e.f.q9;
                    o0 = ((api.android.view.View) o5).findViewById(i0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    ((api.f2.L) o9).r = o1;
                    i0 = api.e.f.D5;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.f2.L) o9).y = o0;
                    o0 = api.f2.L$a.$allocate();
                    ((api.f2.L$a) o0).$init(o9);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o14).d(o0);
                    o0 = ((api.f2.L) o9).C;
                    ((api.android.view.View) o14).setOnTouchListener(o0);
                    o0 = ((api.f2.L) o9).C;
                    ((api.android.view.View) o14).setOnLongClickListener(o0);
                    if (o15 == null) { block = 24; continue; }
                case 23:
                    o0 = api.f2.L$n.$allocate();
                    ((api.f2.L$n) o0).$init(o15, o9);
                    api.G2.b.a(o15, o0);
                case 24:
                    if (o15 == null) { block = 26; continue; }
                case 25:
                    o0 = ((api.f2.L) o9).B;
                    ((api.com.adguard.android.ui.view.ConstructIEII) o15).k(o0);
                case 26:
                    if (o15 == null) { block = 29; continue; }
                case 27:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o15).getEditTextView();
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    i12 = 1;
                    ((api.android.widget.TextView) o0).setSelectAllOnFocus(i12);
                case 29:
                    if (o15 == null) { block = 32; continue; }
                case 30:
                    o12 = ((api.com.adguard.android.ui.view.ConstructIEII) o15).getEditTextView();
                    if (o12 == null) { block = 32; continue; }
                case 31:
                    o0 = api.f2.z.$allocate();
                    o20 = o0;
                    o21 = o13;
                    o13 = o1;
                    o1 = o14;
                    o22 = o2;
                    o2 = self;
                    o23 = o3;
                    o3 = o15;
                    o11 = o4;
                    o4 = o8;
                    o24 = o5;
                    o5 = o23;
                    o25 = o6;
                    o6 = o22;
                    o26 = o8;
                    o8 = o7;
                    o7 = o19;
                    ((api.f2.z) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    ((api.android.view.View) o12).setOnFocusChangeListener(o0);
                    block = 33; continue;
                case 32:
                    o22 = o2;
                    o23 = o3;
                    o11 = o4;
                    o24 = o5;
                    o25 = o6;
                    o26 = o8;
                    o21 = o13;
                    o13 = o1;
                    o8 = o7;
                case 33:
                    i0 = api.e.f.V8;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.f2.L) o9).w = o0;
                    o0 = api.f2.C.$allocate();
                    ((api.f2.C) o0).$init(o15, o9);
                    ((api.android.view.View) o11).setOnClickListener(o0);
                    o0 = api.f2.D.$allocate();
                    ((api.f2.D) o0).$init(o9);
                    ((api.android.view.View) o13).setOnClickListener(o0);
                    o0 = api.f2.E.$allocate();
                    ((api.f2.E) o0).$init(o14, o9);
                    o7 = o23;
                    ((api.android.view.View) o7).setOnClickListener(o0);
                    o0 = api.f2.F.$allocate();
                    o12 = o22;
                    ((api.f2.F) o0).$init(o14, o12);
                    ((api.android.view.View) o12).setOnClickListener(o0);
                    o0 = api.f2.G.$allocate();
                    ((api.f2.G) o0).$init(o8);
                    o1 = o26;
                    ((api.android.view.View) o1).setOnClickListener(o0);
                    o0 = api.f2.L$o.$allocate();
                    o1 = o25;
                    ((api.f2.L$o) o0).$init(o8, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o8).j(o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.L8;
                    o25 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.z8;
                    o26 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.y7;
                    o27 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.M5;
                    o28 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.e2;
                    o29 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.m1;
                    o30 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.o1;
                    o31 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.W3;
                    o32 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.X3;
                    o33 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.Y7;
                    o34 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.Z7;
                    o35 = api.java.lang.Integer.valueOf(i2);
                    i2 = api.e.f.q9;
                    o36 = api.java.lang.Integer.valueOf(i2);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o25, (api.java.lang.Integer) o26, (api.java.lang.Integer) o27, (api.java.lang.Integer) o28, (api.java.lang.Integer) o29, (api.java.lang.Integer) o30, (api.java.lang.Integer) o31, (api.java.lang.Integer) o32, (api.java.lang.Integer) o33, (api.java.lang.Integer) o34, (api.java.lang.Integer) o35, (api.java.lang.Integer) o36};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o8).i(o1, o0);
                    api.kotlin.jvm.internal.p.d(o24);
                    api.kotlin.jvm.internal.p.d(o16);
                    api.kotlin.jvm.internal.p.d(o18);
                    api.kotlin.jvm.internal.p.d(o17);
                    api.kotlin.jvm.internal.p.d(o11);
                    api.kotlin.jvm.internal.p.d(o19);
                    api.kotlin.jvm.internal.p.d(o7);
                    api.kotlin.jvm.internal.p.d(o12);
                    o0 = self;
                    o1 = o24;
                    o2 = o16;
                    o3 = o18;
                    o4 = o17;
                    o5 = o11;
                    o6 = o19;
                    o8 = o12;
                    ((api.f2.L) o0).L1(o1, o2, o3, o4, o5, o6, o7, o8);
                    o1 = ((api.f2.L) o9).o;
                    api.kotlin.jvm.internal.p.d(o14);
                    api.kotlin.jvm.internal.p.d(o13);
                    o2 = o14;
                    o3 = o17;
                    o4 = o18;
                    o5 = o13;
                    ((api.f2.L) o0).p1(o1, o2, o3, o4, o5);
                    ((api.f2.l) self).Q(arg1);
                    api.com.adguard.mobile.multikit.common.ui.extension.i.f(self);
                    o0 = arg2;
                    if (o0 == null) { block = 45; continue; }
                case 34:
                    o1 = "SAVED_SEARCH_INPUT";
                    o1 = ((api.android.os.BaseBundle) o0).getString(o1);
                    ((api.android.webkit.WebView) o14).restoreState(o0);
                    o2 = o21;
                    o0 = ((api.android.os.BaseBundle) o0).getString(o2);
                    if (o0 != null) { block = 36; continue; }
                case 35:
                    o0 = ((api.f2.L) o9).p;
                    block = 37; continue;
                case 36:
                    api.kotlin.jvm.internal.p.d(o0);
                case 37:
                    ((api.f2.L) o9).p = o0;
                    if (o1 == null) { block = 42; continue; }
                case 38:
                    i0 = ((api.java.lang.CharSequence) o1).length();
                    if (i0 != 0) { block = 40; continue; }
                case 39:
                    block = 42; continue;
                case 40:
                    if (o15 == null) { block = 45; continue; }
                case 41:
                    o0 = api.f2.L$p.$allocate();
                    ((api.f2.L$p) o0).$init(o15, o9, o1);
                    api.W4.f.b(o15, o0);
                    o12 = api.e7.E.a;
                    block = 46; continue;
                case 42:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) o9).o;
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).n0(o1);
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) o9).o;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).a1(o1);
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) o9).o;
                    o2 = ((api.f2.L) o9).D;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).l1(o1, o2, o9);
                    o12 = api.e7.E.a;
                    block = 46; continue;
                case 44:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) o9).o;
                    o2 = ((api.f2.L) o9).p;
                    o3 = ((api.f2.L) o9).D;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).U0(o1, o2, o3, o9);
                    o12 = api.e7.E.a;
                    block = 46; continue;
                case 45:
                    i12 = 0;
                    o12 = null;
                case 46:
                    if (o12 != null) { block = 48; continue; }
                case 47:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) o9).o;
                    o2 = ((api.f2.L) o9).p;
                    o3 = ((api.f2.L) o9).D;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).U0(o1, o2, o3, o9);
                case 48:
                    ((api.f2.L) self).M1();
                    return;
            }
        }
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.webkit.WebView) o0).restoreState(arg1);
                case 3:
                    o0 = "LAST_OPENED_URL";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.f2.L) self).p;
                    block = 6; continue;
                case 5:
                    api.kotlin.jvm.internal.p.d(arg1);
                case 6:
                    ((api.f2.L) self).p = arg1;
                case 7:
                    return;
            }
        }
    }

    /** p1(Ljava/lang/String;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V */
    public static void p1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.f2.l) self).I();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o2 = api.f2.L$j.$allocate();
        o3 = o2;
        o4 = self;
        o5 = arg2;
        o6 = arg5;
        o7 = arg3;
        o8 = arg4;
        ((api.f2.L$j) o3).$init(o4, o5, o6, o7, o8);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).D0(arg1, o1, o2);
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).v;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J5.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.f2.L$g.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = -1;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    o3 = api.f2.L$h.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o3)[i0];
                case 6:
                    i3 = 1;
                    if (i0 == i2) { block = 38; continue; }
                case 7:
                    if (i0 == i3) { block = 23; continue; }
                case 8:
                    i2 = 2;
                    if (i0 == i2) { block = 23; continue; }
                case 9:
                    i2 = 3;
                    if (i0 == i2) { block = 12; continue; }
                case 10:
                    i2 = 4;
                    if (i0 == i2) { block = 12; continue; }
                case 11:
                    block = 39; continue;
                case 12:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.android.webkit.WebView) o0).getUrl();
                case 14:
                    if (o1 == null) { block = 22; continue; }
                case 15:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 21; continue; }
                case 16:
                    o0 = ((api.android.webkit.WebView) o0).getUrl();
                    if (o0 == null) { block = 21; continue; }
                case 17:
                    o1 = ((api.f2.l) self).F();
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    ((api.f2.L) self).F1(o1, o0);
                case 19:
                    o1 = ((api.f2.L) self).t;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.f2.L) self).E1(o1, o0);
                case 21:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).S(o1);
                    block = 39; continue;
                case 22:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    i2 = ((api.f2.L) self).m1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).b0(o1, i2);
                    block = 39; continue;
                case 23:
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 29; continue; }
                case 24:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 29; continue; }
                case 25:
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 != i3) { block = 29; continue; }
                case 26:
                    o0 = ((api.f2.l) self).F();
                    if (o0 == null) { block = 29; continue; }
                case 27:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    ((api.android.view.View) o0).clearFocus();
                case 29:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 34; continue; }
                case 30:
                    i0 = ((api.android.webkit.WebView) o0).canGoBack();
                    if (i0 != i3) { block = 34; continue; }
                case 31:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 33; continue; }
                case 32:
                    ((api.android.webkit.WebView) o0).goBack();
                case 33:
                    return i3;
                case 34:
                    o0 = api.f2.L$m.$allocate();
                    ((api.f2.L$m) o0).$init(self);
                    o2 = ((api.f2.L) self).s;
                    if (o2 == null) { block = 36; continue; }
                case 35:
                    o1 = api.f2.L$k.$allocate();
                    ((api.f2.L$k) o1).$init(self, o0);
                    o4 = api.f2.L$l.$allocate();
                    ((api.f2.L$l) o4).$init(o0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o2).g(o1, o4);
                    o1 = api.e7.E.a;
                case 36:
                    if (o1 != null) { block = 39; continue; }
                case 37:
                    ((api.t7.a) o0).invoke();
                    block = 39; continue;
                case 38:
                    o0 = ((api.f2.l) self).I();
                    o1 = ((api.f2.L) self).o;
                    i2 = ((api.f2.L) self).m1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).b0(o1, i2);
                case 39:
                    return i3;
            }
        }
    }

    /** w1()V */
    public static void w1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.WebView) o0).onPause();
                case 2:
                    return;
            }
        }
    }

    /** x1(Ljava/lang/String;)V */
    public static void x1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f2.l) self).I();
        o1 = ((api.f2.L) self).o;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).X0(o1, arg1);
        return;
    }

    /** y1()V */
    public static void y1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.L) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f2.l) self).I();
                    i1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o1).o0();
                    i1 = ((api.f2.l) self).H(i1);
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                case 2:
                    return;
            }
        }
    }

    /** z(Lf2/l$a;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cancelSearchStrategy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.f2.L$h.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    arg1 = ((api.f2.l) self).F();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getText();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    iA1 = api.N8.o.y(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    arg1 = ((api.f2.l) self).F();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o0 = "";
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setText(o0);
                case 11:
                    return;
                case 12:
                    ((api.f2.L) self).P0();
                    block = 14; continue;
                case 13:
                    ((api.f2.L) self).P0();
                case 14:
                    return;
            }
        }
    }
}
