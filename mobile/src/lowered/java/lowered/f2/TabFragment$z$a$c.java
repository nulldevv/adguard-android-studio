package lowered.f2;

/** TabFragment.kt (f2.L$z$a$c) */
public final class TabFragment$z$a$c {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Ls1/d; */
    public Object i;
    /** Lf2/L; */
    public Object j;
    public int k;

    /** <init>(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$z$a$c) self).e = arg1;
        ((api.f2.TabFragment$z$a$c) self).i = arg2;
        ((api.f2.TabFragment$z$a$c) self).j = arg3;
        ((api.f2.TabFragment$z$a$c) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ly4/p;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.f2.TabFragment$z$a$c.f(arg1, arg2, arg3);
        return;
    }

    /** b(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;ILandroid/view/View;Ly4/p;)V */
    public static void b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        api.f2.TabFragment$z$a$c.e(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(Ly4/p;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        api.f2.TabFragment$z$a$c.g(arg1, arg2, arg3);
        return;
    }

    /** e(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;ILandroid/view/View;Ly4/p;)V */
    public static void e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$connectionView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$tab";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    i0 = api.e.f.q2;
                    o0 = ((api.android.view.View) arg5).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i1 = api.e.f.U1;
                    o1 = ((api.android.view.View) arg5).findViewById(i1);
                    i2 = api.e.f.T1;
                    arg5 = ((api.android.view.View) arg5).findViewById(i2);
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    iA0 = 1;
                    ((api.android.view.View) o0).setImportantForAccessibility(iA0);
                    ((api.android.view.View) o0).setFocusable(iA0);
                    o2 = ((api.s1.Tab) arg2).getCertInfo();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    if (o2 == null) { block = 7; continue; }
                case 1:
                    o2 = ((api.s1.Tab) arg2).getCertInfo();
                    if (o2 == null) { block = 7; continue; }
                case 2:
                    i2 = ((api.H0.OriginalCertificateInfo) o2).k();
                    if (i2 != iA0) { block = 7; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    iA0 = api.e.e.H1;
                    api.p5.StartImage$a.a(o0, iA0, i4, i3, o5);
                    iA0 = api.e.l.Ez;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(iA0);
                    iA0 = api.e.l.Dz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(iA0);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    api.W4.VisibilityExtensions.c(o1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    api.W4.VisibilityExtensions.c(arg5);
                    iA0 = api.e.e.J0;
                    api.p5.StartImage$a.a(arg5, iA0, i4, i3, o5);
                    iA0 = api.e.l.Fz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg5).setMiddleTitle(iA0);
                    arg1 = api.f2.TabFragment.n0(arg3);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 6; continue;
                case 5:
                    arg1 = o5;
                case 6:
                    arg2 = ((api.s1.Tab) arg2).getUrl();
                    arg1 = api.f2.TabFragment.q0(arg3, arg1, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg5).setMiddleSummary(arg1);
                    iA0 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg5, iA0, i4, i3, o5);
                    arg1 = api.f2.k0.$allocate();
                    ((api.f2.k0) arg1).$init(arg6, arg4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg5).setOnClickListener(arg1);
                    block = 19; continue;
                case 7:
                    o2 = ((api.s1.Tab) arg2).getCertInfo();
                    if (o2 == null) { block = 14; continue; }
                case 8:
                    o2 = ((api.s1.Tab) arg2).getCertInfo();
                    if (o2 == null) { block = 14; continue; }
                case 9:
                    i2 = ((api.H0.OriginalCertificateInfo) o2).k();
                    if (i2 != 0) { block = 14; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    iA0 = api.e.e.Z2;
                    api.p5.StartImage$a.a(o0, iA0, i4, i3, o5);
                    iA0 = api.e.l.zz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(iA0);
                    iA0 = api.e.l.yz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(iA0);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    api.W4.VisibilityExtensions.c(o1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    api.W4.VisibilityExtensions.c(arg5);
                    iA0 = api.e.e.I0;
                    api.p5.StartImage$a.a(arg5, iA0, i4, i3, o5);
                    iA0 = api.e.l.Az;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg5).setMiddleTitle(iA0);
                    arg1 = api.f2.TabFragment.n0(arg3);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 13; continue;
                case 12:
                    arg1 = o5;
                case 13:
                    arg2 = ((api.s1.Tab) arg2).getUrl();
                    arg1 = api.f2.TabFragment.q0(arg3, arg1, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg5).setMiddleSummary(arg1);
                    iA0 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg5, iA0, i4, i3, o5);
                    arg1 = api.f2.l0.$allocate();
                    ((api.f2.l0) arg1).$init(arg6, arg4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg5).setOnClickListener(arg1);
                    block = 19; continue;
                case 14:
                    oA3 = ((api.s1.Tab) arg2).getCertInfo();
                    if (oA3 != null) { block = 17; continue; }
                case 15:
                    iA2 = api.f2.TabFragment.E0(arg3, arg2);
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    iA1 = api.e.e.I1;
                    api.p5.StartImage$a.a(o0, iA1, i4, i3, o5);
                    iA1 = api.e.l.Cz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(iA1);
                    iA1 = api.e.l.Bz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(iA1);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    api.W4.VisibilityExtensions.b(o1, i4, iA0, o5);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    api.W4.VisibilityExtensions.b(arg5, i4, iA0, o5);
                    block = 19; continue;
                case 17:
                    arg2 = ((api.s1.Tab) arg2).getCertInfo();
                    if (arg2 != null) { block = 19; continue; }
                case 18:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    iA1 = api.e.e.Z2;
                    api.p5.StartImage$a.a(o0, iA1, i4, i3, o5);
                    iA1 = api.e.l.zz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(iA1);
                    iA1 = api.e.l.yz;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleSummary(iA1);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    api.W4.VisibilityExtensions.b(o1, i4, iA0, o5);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    api.W4.VisibilityExtensions.b(arg5, i4, iA0, o5);
                case 19:
                    return;
            }
        }
    }

    /** f(Ly4/p;ILandroid/view/View;)V */
    public static void f(Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        ((api.y4.SceneDialog$p) arg1).e(arg2);
        return;
    }

    /** g(Ly4/p;ILandroid/view/View;)V */
    public static void g(Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        ((api.y4.SceneDialog$p) arg1).e(arg2);
        return;
    }

    /** d(LE4/e;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i3 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.f2.TabFragment$z$a$c) self).e;
        o1 = ((api.f2.TabFragment$z$a$c) self).i;
        o2 = ((api.f2.TabFragment$z$a$c) self).j;
        i3 = ((api.f2.TabFragment$z$a$c) self).k;
        o4 = api.f2.j0.$allocate();
        ((api.f2.j0) o4).$init(o0, o1, o2, i3);
        ((api.E4.ActViewConfiguration$e) arg1).a(o4);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.f2.TabFragment$z$a$c) self).d(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
