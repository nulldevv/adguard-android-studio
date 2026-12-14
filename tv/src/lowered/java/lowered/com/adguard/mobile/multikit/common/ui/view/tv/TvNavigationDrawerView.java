package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView */
public final class TvNavigationDrawerView {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    /** Landroid/widget/LinearLayout; */
    public Object e;
    /** Landroid/widget/LinearLayout; */
    public Object i;
    /** Landroid/widget/LinearLayout; */
    public Object j;
    /** Landroid/widget/LinearLayout; */
    public Object k;
    /** Landroid/widget/LinearLayout; */
    public Object l;
    /** Landroid/widget/LinearLayout; */
    public Object m;
    /** Ljava/util/LinkedHashMap; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.com.google.android.material.navigation.NavigationView) self).$init(arg1, arg2, arg3);
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n = o0;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        i0 = api.l2.f.n;
        ((api.android.view.LayoutInflater) arg1).inflate(i0, self);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).G(arg2, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).J();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).K();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** B(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 0x800003;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) arg1).openDrawer(iA1);
                case 2:
                    return;
            }
        }
    }

    /** D(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "$payload";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "$this_apply";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        api.kotlin.jvm.internal.p.c(arg4);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg4);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg2).T(arg3);
        return;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroid/view/View;Z)V */
    public static void E(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$this_apply";
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg2).C;
                    ((api.android.view.View) arg1).setBackgroundResource(iA1);
                    block = 4; continue;
                case 2:
                    arg3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg2).o;
                    iA2 = api.kotlin.jvm.internal.p.a(arg3, arg1);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg2).D;
                    ((api.android.view.View) arg1).setBackgroundResource(iA1);
                case 4:
                    return;
            }
        }
    }

    /** R(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void R(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg4);
                    arg4 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.f(arg2, arg4);
                    arg2 = "destination";
                    api.kotlin.jvm.internal.p.f(arg3, arg2);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).n;
                    arg4 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$d) arg4).$init(arg3);
                    arg2 = api.A2.o.a(arg2, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.util.Map$Entry) arg2).getKey();
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).T(arg2);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroid/view/View;Z)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.E(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.D(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.R(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView.B(arg1, arg2);
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void e(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).G = arg2;
        return;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).C = arg2;
        return;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void g(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).D = arg2;
        return;
    }

    /** getMenuItemMap$annotations()V */
    public static void getMenuItemMap$annotations() throws Throwable {
        return;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).I = arg2;
        return;
    }

    /** i(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).r = arg2;
        return;
    }

    /** j(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).v = arg2;
        return;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).w = arg2;
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void l(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).q = arg2;
        return;
    }

    /** m(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void m(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).u = arg2;
        return;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void n(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).E = arg2;
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void o(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).F = arg2;
        return;
    }

    /** p(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void p(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).p = arg2;
        return;
    }

    /** q(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void q(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).z = arg2;
        return;
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).B = arg2;
        return;
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void s(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).A = arg2;
        return;
    }

    /** t(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void t(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).y = arg2;
        return;
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void u(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).H = arg2;
        return;
    }

    /** v(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void v(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).t = arg2;
        return;
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void w(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).x = arg2;
        return;
    }

    /** x(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void x(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).s = arg2;
        return;
    }

    /** y(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V */
    public static void y(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) arg1).J = arg2;
        return;
    }

    /** A(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout; */
    public static Object A(Object self, int arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.android.widget.FrameLayout.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.widget.FrameLayout) o0).$init(o1);
        o1 = ((api.android.view.View) o0).getContext();
        o1 = ((api.android.content.Context) o1).getResources();
        i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).u;
        i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i2);
        o2 = ((api.android.view.View) o0).getContext();
        o2 = ((api.android.content.Context) o2).getResources();
        i3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).v;
        i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
        ((api.android.view.View) o0).setPadding(i2, i1, i2, i1);
        o1 = api.android.widget.ImageView.$allocate();
        o2 = ((api.android.view.View) self).getContext();
        ((api.android.widget.ImageView) o1).$init(o2);
        ((api.android.widget.ImageView) o1).setImageResource(arg1);
        oA1 = api.s4.b.$allocate();
        ((api.s4.b) oA1).$init(arg4);
        ((api.android.view.View) o1).setOnClickListener(oA1);
        arg1 = 0;
        oA1 = null;
        ((api.android.view.View) o1).setFocusable(arg1);
        ((api.android.view.View) o1).setFocusableInTouchMode(arg1);
        oA1 = ((api.android.view.View) o1).getContext();
        oA1 = ((api.android.content.Context) oA1).getResources();
        arg1 = ((api.android.content.res.Resources) oA1).getDimensionPixelSize(arg5);
        arg4 = ((api.android.view.View) o1).getContext();
        arg4 = ((api.android.content.Context) arg4).getResources();
        arg2 = ((api.android.content.res.Resources) arg4).getDimensionPixelSize(arg2);
        arg4 = ((api.android.view.View) o1).getContext();
        arg4 = ((api.android.content.Context) arg4).getResources();
        arg3 = ((api.android.content.res.Resources) arg4).getDimensionPixelSize(arg3);
        arg4 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        ((api.android.widget.FrameLayout$LayoutParams) arg4).$init(arg1, arg1);
        ((api.android.view.ViewGroup$MarginLayoutParams) arg4).setMargins(arg3, arg2, arg3, arg2);
        ((api.android.view.ViewGroup) o0).addView(o1, arg4);
        return o0;
    }

    /** C(IILkotlin/jvm/functions/Function1;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object C(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).G;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = api.android.view.LayoutInflater.from(o1);
                    o0 = ((api.android.view.LayoutInflater) o1).inflate(i0, o2);
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.$allocate();
                    o4 = ((api.android.view.View) self).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.e(o4, o1);
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o3).$init(o4, o5, i6, i7, i8, o9);
                case 11:
                    i1 = 0;
                    o1 = null;
                    i3 = 2;
                    api.j4.d$a.a(o0, arg2, i1, i3, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitleSingleLine(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitleMaxLines(i3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).C;
                    ((api.android.view.View) o0).setBackgroundResource(arg1);
                    arg1 = 1;
                    ((api.android.view.View) o0).setFocusable(arg1);
                    ((api.android.view.View) o0).setFocusableInTouchMode(arg1);
                    ((api.android.view.View) o0).setStateListAnimator(o2);
                    oA1 = api.s4.c.$allocate();
                    ((api.s4.c) oA1).$init(arg3, self, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(oA1);
                    oA1 = api.s4.d.$allocate();
                    ((api.s4.d) oA1).$init(o0, self);
                    ((api.android.view.View) o0).setOnFocusChangeListener(oA1);
                    return o0;
            }
        }
    }

    /** F(ILjava/lang/Integer;Ljava/lang/String;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object F(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).H;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = api.android.view.LayoutInflater.from(o1);
                    o0 = ((api.android.view.LayoutInflater) o1).inflate(i0, o2);
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.$allocate();
                    o4 = ((api.android.view.View) self).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.e(o4, o1);
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o3).$init(o4, o5, i6, i7, i8, o9);
                case 11:
                    i1 = 2;
                    i3 = 0;
                    o3 = null;
                    api.j4.d$a.a(o0, arg4, i3, i1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).x;
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    oA1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) oA1).getResources();
                    arg4 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).x;
                    arg1 = ((api.android.content.res.Resources) oA1).getDimensionPixelSize(arg4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setStartIconSize(arg1);
                case 13:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).J;
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummaryColor(arg1);
                case 15:
                    if (arg3 == null) { block = 18; continue; }
                case 16:
                    arg1 = ((api.java.lang.CharSequence) arg3).length();
                    if (arg1 <= 0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(arg3);
                    block = 20; continue;
                case 18:
                    if (arg2 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.java.lang.Number) arg2).intValue();
                    arg2 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) arg2).getString(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(oA1);
                case 20:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).C;
                    ((api.android.view.View) o0).setBackgroundResource(arg1);
                    ((api.android.view.View) o0).setFocusable(i3);
                    ((api.android.view.View) o0).setFocusableInTouchMode(i3);
                    return o0;
            }
        }
    }

    /** G(Landroid/util/AttributeSet;I)V */
    public static void G(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o2 = api.l2.i.d6;
        o1 = "TvNavigationDrawerView";
        api.kotlin.jvm.internal.p.e(o2, o1);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$b) o5).$init(self);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        i3 = arg2;
        api.B2.j.d(o0, o1, o2, i3, i4, o5, i6, o7);
        return;
    }

    /** H(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V */
    public static void H(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    api.n6.q.w();
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.s4.f.class);
                    i4 = ((api.s4.f) o2).d();
                    i5 = ((api.s4.f) o2).a();
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$c) o6).$init(o2, arg2);
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).C(i4, i5, o6);
                    i6 = ((api.s4.f) o2).a();
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).q;
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).r;
                    i10 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).w;
                    o5 = self;
                    o9 = arg2;
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o5).A(i6, i7, i8, o9, i10);
                    o6 = ((api.android.view.View) self).getContext();
                    o6 = ((api.android.content.Context) o6).getResources();
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).p;
                    i6 = ((api.android.content.res.Resources) o6).getDimensionPixelSize(i7);
                    o7 = api.android.view.ViewGroup$MarginLayoutParams.$allocate();
                    i8 = -1;
                    i9 = -2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o7).$init(i8, i9);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i6 = i0;
                case 7:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o7).setMargins(i0, i6, i0, i0);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.ViewGroup) arg3).addView(o4, o7);
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    ((api.android.view.ViewGroup) arg4).addView(o5, o7);
                case 11:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a.$allocate();
                    o7 = ((api.s4.f) o2).c();
                    o2 = ((api.s4.f) o2).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) o6).$init(o7, o5, o2);
                    ((api.java.util.Map) o1).put(o4, o6);
                    i1 = i3;
                    block = 2; continue;
                case 12:
                    return;
            }
        }
    }

    /** I(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.s4.e.class);
                    i1 = ((api.s4.e) o0).d();
                    o2 = ((api.s4.e) o0).c();
                    o3 = ((api.s4.e) o0).a();
                    i4 = ((api.s4.e) o0).b();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).F(i1, o2, o3, i4);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).x;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i8 = i2;
                    block = 6; continue;
                case 5:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).w;
                    block = 4; continue;
                case 6:
                    i4 = ((api.s4.e) o0).b();
                    i5 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).s;
                    i6 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).t;
                    o3 = self;
                    o7 = arg2;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) o3).A(i4, i5, i6, o7, i8);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).e;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o3 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i4 = -1;
                    i5 = -2;
                    ((api.android.view.ViewGroup$LayoutParams) o3).$init(i4, i5);
                    ((api.android.view.ViewGroup) o2).addView(o1, o3);
                case 8:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).k;
                    if (o1 == null) { block = 2; continue; }
                case 9:
                    ((api.android.view.ViewGroup) o1).addView(o0);
                    block = 2; continue;
                case 10:
                    return;
            }
        }
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.l2.e.c0;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).e = o0;
        i0 = api.l2.e.H;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).i = o0;
        i0 = api.l2.e.b;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).j = o0;
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = api.l2.e.E;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        o1 = ((api.android.view.View) self).getContext();
        o1 = ((api.android.content.Context) o1).getResources();
        i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).A;
        i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i2);
        o2 = ((api.android.view.View) self).getContext();
        o2 = ((api.android.content.Context) o2).getResources();
        i3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).y;
        i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
        o3 = ((api.android.view.View) self).getContext();
        o3 = ((api.android.content.Context) o3).getResources();
        i4 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).B;
        i3 = ((api.android.content.res.Resources) o3).getDimensionPixelSize(i4);
        o4 = ((api.android.view.View) self).getContext();
        o4 = ((api.android.content.Context) o4).getResources();
        i5 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).z;
        i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
        ((api.android.view.View) o0).setPadding(i1, i2, i3, i4);
        return;
    }

    /** L(Landroid/view/View;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.l2.e.b0;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).k = o0;
        i0 = api.l2.e.F;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).l = o0;
        i0 = api.l2.e.a;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.LinearLayout.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).m = arg1;
        return;
    }

    /** M(Landroid/view/View;Z)Landroid/view/View; */
    public static Object M(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    i0 = ((api.java.util.AbstractMap) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    i0 = ((api.java.util.AbstractMap) o0).size();
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o0 = ((api.java.util.LinkedHashMap) o0).keySet();
                    o3 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.e(o0, o3);
                    iA1 = api.n6.q.q0(o0, arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    iA1 = iA1 + i2;
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    arg2 = ((api.java.util.AbstractMap) oA2).size();
                    arg2 = arg2 - i2;
                    iA1 = api.H6.l.i(iA1, i0, arg2);
                    block = 7; continue;
                case 6:
                    iA1 = iA1 - i2;
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    arg2 = ((api.java.util.AbstractMap) oA2).size();
                    arg2 = arg2 - i2;
                    iA1 = api.H6.l.i(iA1, i0, arg2);
                case 7:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    oA2 = ((api.java.util.LinkedHashMap) oA2).keySet();
                    api.kotlin.jvm.internal.p.e(oA2, o3);
                    arg1 = api.n6.q.h0(oA2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) arg1).requestFocus();
                    o1 = arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** N(ILandroid/view/KeyEvent;Landroidx/drawerlayout/widget/DrawerLayout;)Z */
    public static int N(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = 0x800003;
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) arg3).isDrawerVisible(arg1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o1 = ((api.java.util.LinkedHashMap) o1).keySet();
                    o2 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i5 = ((api.android.view.View) o5).hasFocus();
                    if (i5 == 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o3 = o4;
                case 8:
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).o;
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o1 = ((api.java.util.LinkedHashMap) o1).keySet();
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = api.n6.q.n0(o1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                case 13:
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    iA2 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 16; continue;
                case 15:
                    arg2 = o4;
                case 16:
                    i1 = 1;
                    if (arg2 != null) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    i2 = ((api.java.lang.Integer) arg2).intValue();
                    i5 = 20;
                    if (i2 != i5) { block = 20; continue; }
                case 19:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).M(o3, i1);
                    return i1;
                case 20:
                    if (arg2 != null) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    i2 = ((api.java.lang.Integer) arg2).intValue();
                    i5 = 19;
                    if (i2 != i5) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).M(o3, i0);
                    return i1;
                case 24:
                    if (arg2 != null) { block = 26; continue; }
                case 25:
                    block = 28; continue;
                case 26:
                    i2 = ((api.java.lang.Integer) arg2).intValue();
                    i5 = 23;
                    if (i2 != i5) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    if (arg2 != null) { block = 30; continue; }
                case 29:
                    block = 40; continue;
                case 30:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    i2 = 66;
                    if (iA2 != i2) { block = 40; continue; }
                case 31:
                    if (o3 == null) { block = 37; continue; }
                case 32:
                    iA2 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI ? 1 : 0);
                    if (iA2 == 0) { block = 34; continue; }
                case 33:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                case 34:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).T(o4);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    arg2 = ((api.java.util.Map) arg2).get(o3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a.class);
                    if (arg2 == null) { block = 37; continue; }
                case 35:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) arg2).b();
                    if (arg2 == null) { block = 37; continue; }
                case 36:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                case 37:
                    if (arg3 == null) { block = 39; continue; }
                case 38:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) arg3).closeDrawer(arg1);
                case 39:
                    return i1;
                case 40:
                    return i0;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o0 = ((api.java.util.LinkedHashMap) o0).keySet();
                    o1 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = api.n6.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) o0).requestFocus();
                case 5:
                    return;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    o0 = ((api.java.util.LinkedHashMap) o0).keySet();
                    o1 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = api.n6.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).callOnClick();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).T(o0);
                case 2:
                    return;
            }
        }
    }

    /** Q(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V */
    public static void Q(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).z();
                    o0 = ((api.android.view.View) self).getRootView();
                    o1 = "getRootView(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).L(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).I(arg1, arg4);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).i;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).l;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).H(arg2, arg4, arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).j;
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).m;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).H(arg3, arg4, arg1, arg2);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    arg1 = ((api.java.util.LinkedHashMap) arg1).keySet();
                    arg2 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    arg1 = api.n6.q.n0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).o = arg1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).T(arg1);
                case 2:
                    return;
            }
        }
    }

    /** S(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V */
    public static void S(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.view.View) arg1).setSelected(i0);
                    ((api.android.view.View) arg1).setBackgroundResource(arg2);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).n;
                    arg1 = ((api.java.util.LinkedHashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a.class);
                    if (arg1 == null) { block = 18; continue; }
                case 4:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) arg1).c();
                    if (arg1 == null) { block = 18; continue; }
                case 5:
                    ((api.android.view.View) arg1).setBackgroundResource(arg3);
                    arg2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    arg3 = 0;
                    oA3 = null;
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 8; continue;
                case 7:
                    arg1 = oA3;
                case 8:
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    arg1 = api.androidx.core.view.ViewGroupKt.getChildren(arg1);
                    if (arg1 == null) { block = 13; continue; }
                case 10:
                    arg1 = api.U7.k.r(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    arg2 = (arg1 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    oA3 = arg1;
                    oA3 = bridge.Runtime.cast(oA3, api.android.widget.ImageView.class);
                case 13:
                    if (arg4 == 0) { block = 16; continue; }
                case 14:
                    if (oA3 == null) { block = 18; continue; }
                case 15:
                    ((api.android.widget.ImageView) oA3).setColorFilter(arg4);
                    block = 18; continue;
                case 16:
                    if (oA3 == null) { block = 18; continue; }
                case 17:
                    ((api.android.widget.ImageView) oA3).clearColorFilter();
                case 18:
                    return;
            }
        }
    }

    /** T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void T(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).C;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).E;
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).S(o0, i1, i2, i3);
                case 4:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).D;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).F;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).I;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).S(arg1, i0, i1, i2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).o = arg1;
                    return;
            }
        }
    }

    /** setupWithNavController(Landroidx/navigation/NavController;)V */
    public static void setupWithNavController(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "controller";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.s4.a.$allocate();
        ((api.s4.a) o0).$init(self);
        ((api.androidx.navigation.NavController) arg1).addOnDestinationChangedListener(o0);
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 10:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 12:
                    return;
            }
        }
    }
}
