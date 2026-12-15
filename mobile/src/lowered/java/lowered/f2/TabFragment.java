package lowered.f2;

/** TabFragment.kt (f2.L) */
public final class TabFragment {
    /** Lf2/L$b; */
    public static Object E;
    /** LC3/a; */
    public static Object F;
    /** Lf2/L$d; */
    public Object savedFragmentContainerPadding;
    /** Lf2/L$e; */
    public Object searchListener;
    /** Lf2/L$c; */
    public Object longClickByPointListener;
    /** Lkotlin/jvm/functions/Function1; */
    public Object browserDialogListener;
    public String sessionId;
    public String initialInput;
    /** Le7/g; */
    public Object iconCache;
    /** Landroid/widget/ImageView; */
    public Object tabs;
    /** Lcom/adguard/android/ui/view/BrowserWebView; */
    public Object browser;
    /** Landroid/widget/TextView; */
    public Object collapsedSearch;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object collapsingView;
    /** LJ5/a; */
    public Object stateBox;
    /** Landroid/widget/ImageView; */
    public Object searchStartIcon;
    /** Lb5/a; */
    public Object navigationToAppFailedSnackBar;
    /** Landroid/widget/FrameLayout; */
    public Object fullscreenContainer;
    /** Lf2/L$d; */
    public Object savedContentPadding;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.f2.TabFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.TabFragment$b) o0).$init(o1);
        api.f2.TabFragment.E = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.f2.TabFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.f2.TabFragment.F = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.f2.BrowserSearchClearableFragment) self).$init();
        o0 = "";
        ((api.f2.TabFragment) self).sessionId = o0;
        ((api.f2.TabFragment) self).initialInput = o0;
        o0 = api.v3.d.a;
        o0 = api.f2.L$A.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.L$A) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.f2.TabFragment) self).iconCache = o0;
        o0 = api.f2.TabFragment$e.$allocate();
        ((api.f2.TabFragment$e) o0).$init(self);
        ((api.f2.TabFragment) self).searchListener = o0;
        o0 = api.f2.TabFragment$c.$allocate();
        ((api.f2.TabFragment$c) o0).$init(self);
        ((api.f2.TabFragment) self).longClickByPointListener = o0;
        o0 = api.f2.TabFragment$i.$allocate();
        ((api.f2.TabFragment$i) o0).$init(self);
        ((api.f2.TabFragment) self).browserDialogListener = o0;
        return;
    }

    /** A0(Lf2/L;)Z */
    public static int A0(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.TabFragment) arg1).m1();
        return iA0;
    }

    /** B0(Lf2/L;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void B0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.f2.TabFragment) arg1).n1(arg2, arg3, arg4, arg5);
        return;
    }

    /** C0(Lf2/L;)V */
    public static void C0(Object arg1) throws Throwable {
        ((api.f2.TabFragment) arg1).z1();
        return;
    }

    /** D0(Lf2/L;Landroid/view/View;)V */
    public static void D0(Object arg1, Object arg2) throws Throwable {
        ((api.f2.TabFragment) arg1).A1(arg2);
        return;
    }

    /** E0(Lf2/L;Ls1/d;)Z */
    public static int E0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.TabFragment) arg1).D1(arg2);
        return iA0;
    }

    /** F0(Lf2/L;Landroid/widget/TextView;Ljava/lang/String;)V */
    public static void F0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).E1(arg2, arg3);
        return;
    }

    /** G0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V */
    public static void G0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).F1(arg2, arg3);
        return;
    }

    /** H0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void H0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).I1(arg2, arg3);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$option";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    iA3 = 2;
                    o0 = new int[iA3];
                    o1 = ((api.f2.TabFragment) arg2).collapsingView;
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
                    arg2 = ((api.f2.TabFragment) arg2).collapsingView;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.view.View) arg2).getWidth();
                case 4:
                    i2 = i2 - i3;
                    iA1 = ((api.android.view.View) arg3).getWidth();
                    i2 = i2 - iA1;
                    i0 = i0 - iA3;
                    ((api.M4.PopupRecyclerInterface) arg1).a(i2, i0);
                    return;
            }
        }
    }

    /** I0(Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void I0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).O1(arg2, arg3);
        return;
    }

    /** J0(Lf2/L;Ljava/lang/String;Ljava/util/List;Landroid/view/View;)V */
    public static void J0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.TabFragment) arg1).P1(arg2, arg3, arg4);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "$tab";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
                    arg5 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = "$option";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
                    arg5 = api.g5.Navigation.a;
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.f2.TabFragment) arg1).browser;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.webkit.WebView) o1).getUrl();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.s1.Tab) arg2).getUrl();
                case 3:
                    o1 = api.android.net.Uri.parse(o1);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o2, o1);
                    arg5 = ((api.g5.Navigation) arg5).a(o0, arg3);
                    o0 = ((api.android.content.Context) arg3).getPackageManager();
                    i1 = 0x20000;
                    arg5 = ((api.android.content.pm.PackageManager) o0).queryIntentActivities(arg5, i1);
                    o0 = "queryIntentActivities(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = api.s1.OtherBrowsers.getEntries();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.OtherBrowsers.class);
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
                    o3 = ((api.s1.OtherBrowsers) o3).getPackageName();
                    i3 = ((api.java.util.List) o4).contains(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o1);
                    block = 4; continue;
                case 10:
                    arg5 = api.f2.TabFragment$s.$allocate();
                    o1 = arg5;
                    o3 = arg4;
                    o4 = arg1;
                    o5 = arg3;
                    o6 = arg2;
                    ((api.f2.TabFragment$s) o1).$init(o2, o3, o4, o5, o6);
                    arg2 = api.M4.PopupRecyclerPackager$f.a(arg4, arg5);
                    iA2 = 2;
                    arg5 = new int[iA2];
                    o0 = ((api.f2.TabFragment) arg1).collapsingView;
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
                    arg1 = ((api.f2.TabFragment) arg1).collapsingView;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.android.view.View) arg1).getWidth();
                case 14:
                    i1 = i1 - i2;
                    iA0 = ((api.android.view.View) arg4).getWidth();
                    i1 = i1 - iA0;
                    iA4 = iA4 - iA2;
                    ((api.M4.PopupRecyclerInterface) arg2).a(i1, iA4);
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
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidVOrNewer();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.f2.TabFragment) self).collapsingView;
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "windowInsets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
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
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$tab";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        ((api.f2.TabFragment) arg1).Q1(arg2, arg3);
        return;
    }

    /** U(Lf2/L;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        api.f2.TabFragment.v1(arg1, arg2);
        return;
    }

    /** V(Lf2/L;Ls1/d;Landroid/view/View;)V */
    public static void V(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.TabFragment.O0(arg1, arg2, arg3);
        return;
    }

    /** W(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object W(Object arg1, Object arg2) throws Throwable {
        arg1 = api.f2.TabFragment.l1(arg1, arg2);
        return arg1;
    }

    /** X(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/L;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.TabFragment.u1(arg1, arg2, arg3);
        return;
    }

    /** Y(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.f2.TabFragment.N1(arg1, arg2, arg3);
        return arg1;
    }

    /** Y0()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.TabFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.TabFragment.q1(arg1, arg2, arg3);
        return;
    }

    /** a0(Lf2/L;Ls1/d;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.f2.TabFragment.K1(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b0(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object b0(Object arg1, Object arg2) throws Throwable {
        arg1 = api.f2.TabFragment.k1(arg1, arg2);
        return arg1;
    }

    /** c0(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;Landroid/view/View;)V */
    public static void c0(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.TabFragment.r1(arg1, arg2, arg3);
        return;
    }

    /** d0(LM4/d;Lf2/L;Landroid/view/View;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.TabFragment.H1(arg1, arg2, arg3, arg4);
        return;
    }

    /** e0(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2) throws Throwable {
        api.f2.TabFragment.s1(arg1, arg2);
        return;
    }

    /** f0(Lcom/adguard/android/ui/view/BrowserWebView;Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Z)V */
    public static void f0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        api.f2.TabFragment.t1(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** g0(Lf2/L;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ls1/d;)V */
    public static void g0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.TabFragment) arg1).K0(arg2, arg3, arg4);
        return;
    }

    /** h0(Lf2/L;Landroid/widget/TextView;)V */
    public static void h0(Object arg1, Object arg2) throws Throwable {
        ((api.f2.TabFragment) arg1).L0(arg2);
        return;
    }

    /** i0(Lf2/L;Landroid/widget/TextView;Ls1/d;)V */
    public static void i0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).M0(arg2, arg3);
        return;
    }

    /** i1(Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void i1(Object self, Object searchRecycler, int searchSuggestionsEnabled, int searchSuggestionsDialogWasShown, Object configurationHolder) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (searchSuggestionsEnabled == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.f2.TabFragment) self).stateBox;
                    if (oA2 == null) { block = 5; continue; }
                case 2:
                    o0 = api.f2.TabFragment$g.SearchWithSuggestions;
                    ((api.J5.StateBox) oA2).a(o0);
                    block = 5; continue;
                case 3:
                    oA2 = ((api.f2.TabFragment) self).stateBox;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    o0 = api.f2.TabFragment$g.SearchWithoutSuggestions;
                    ((api.J5.StateBox) oA2).a(o0);
                case 5:
                    if (searchSuggestionsDialogWasShown != 0) { block = 8; continue; }
                case 6:
                    oA2 = ((api.f2.BrowserSearchClearableFragment) self).getSuggestionPermissionRequestView();
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    api.W4.VisibilityExtensions.c(oA2);
                case 8:
                    oA2 = ((api.f2.BrowserSearchClearableFragment) self).getRecyclerAssistant();
                    if (oA2 == null) { block = 10; continue; }
                case 9:
                    ((api.N4.RecyclerAssistant) oA2).a();
                    return;
                case 10:
                    searchRecycler = ((api.f2.BrowserSearchClearableFragment) self).P(searchRecycler, configurationHolder);
                    ((api.f2.BrowserSearchClearableFragment) self).setRecyclerAssistant(searchRecycler);
                    return;
            }
        }
    }

    /** j0(Lf2/L;Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void j0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).N0(arg2, arg3);
        return;
    }

    /** k0(Lf2/L;)V */
    public static void k0(Object arg1) throws Throwable {
        ((api.f2.TabFragment) arg1).R0();
        return;
    }

    /** k1(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object k1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "insets";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        return arg2;
    }

    /** l0(Lf2/L;Lv2/k;)Z */
    public static int l0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.TabFragment) arg1).S0(arg2);
        return iA0;
    }

    /** l1(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object l1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "insets";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        return arg2;
    }

    /** m0(Lf2/L;Lv2/k;)Z */
    public static int m0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.TabFragment) arg1).T0(arg2);
        return iA0;
    }

    /** n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView; */
    public static Object n0(Object arg1) throws Throwable {
        arg1 = ((api.f2.TabFragment) arg1).browser;
        return arg1;
    }

    /** o0(Lf2/L;)Landroid/widget/TextView; */
    public static Object o0(Object arg1) throws Throwable {
        arg1 = ((api.f2.TabFragment) arg1).collapsedSearch;
        return arg1;
    }

    /** p0(Lf2/L;)Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public static Object p0(Object arg1) throws Throwable {
        arg1 = ((api.f2.TabFragment) arg1).collapsingView;
        return arg1;
    }

    /** q0(Lf2/L;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object q0(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.f2.TabFragment) arg1).W0(arg2, arg3);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA2 = ((api.android.webkit.WebView) arg1).canGoBack();
                    i0 = 1;
                    if (iA2 != i0) { block = 3; continue; }
                case 2:
                    ((api.android.webkit.WebView) arg1).goBack();
                    block = 4; continue;
                case 3:
                    arg1 = ((api.f2.BrowserSearchClearableFragment) arg2).getVm();
                    arg3 = ((api.f2.TabFragment) arg2).sessionId;
                    iA1 = ((api.f2.TabFragment) arg2).m1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).b0(arg3, iA1);
                case 4:
                    return;
            }
        }
    }

    /** r0(Lf2/L;ZZ)I */
    public static int r0(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.f2.TabFragment) arg1).X0(arg2, arg3);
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
        arg1 = ((api.f2.TabFragment) arg1).getIconCache();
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
        arg1 = ((api.f2.TabFragment) arg1).Z0(arg2);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg8);
                    if (arg9 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.f2.BrowserSearchClearableFragment) arg2).B(arg3);
                    ((api.f2.TabFragment) arg2).F1(arg3, arg1);
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    ((api.f2.TabFragment) arg2).E1(arg4, arg1);
                case 5:
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg3).s();
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg3).getTrimmedText();
                    ((api.f2.TabFragment) arg2).x1(arg1);
                    arg2 = ((api.f2.TabFragment) arg2).searchListener;
                    ((api.f2.TabFragment$e) arg2).setCurrentText(arg1);
                    iA0 = 0;
                    arg1 = null;
                    ((api.android.view.View) arg5).setEnabled(iA0);
                    ((api.android.view.View) arg6).setEnabled(iA0);
                    ((api.android.view.View) arg7).setEnabled(iA0);
                    block = 10; continue;
                case 6:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(arg2);
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    ((api.f2.TabFragment) arg2).o1(arg1);
                    arg1 = ((api.f2.TabFragment) arg2).stateBox;
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    arg1 = ((api.J5.StateBox) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.f2.TabFragment$g.class);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    arg2 = ((api.f2.TabFragment) arg2).stateBox;
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    ((api.J5.StateBox) arg2).a(arg1);
                case 10:
                    return;
            }
        }
    }

    /** u0(Lf2/L;)LJ5/a; */
    public static Object u0(Object arg1) throws Throwable {
        arg1 = ((api.f2.TabFragment) arg1).stateBox;
        return arg1;
    }

    /** u1(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/L;Landroid/view/View;)V */
    public static void u1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg1 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getEditTextView();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).clearFocus();
                case 2:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(arg2);
                    ((api.f2.BrowserSearchClearableFragment) arg2).T();
                    return;
            }
        }
    }

    /** v0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V */
    public static void v0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.TabFragment) arg1).e1(arg2, arg3, arg4);
        return;
    }

    /** v1(Lf2/L;Landroid/view/View;)V */
    public static void v1(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).P0();
        return;
    }

    /** w0(Lf2/L;Landroid/webkit/WebView;LK2/h$b;)V */
    public static void w0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).f1(arg2, arg3);
        return;
    }

    /** x0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V */
    public static void x0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.f2.TabFragment) arg1).g1(arg2, arg3, arg4);
        return;
    }

    /** y0(Lf2/L;Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V */
    public static void y0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.f2.TabFragment) arg1).h1(arg2, arg3);
        return;
    }

    /** z0(Lf2/L;Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V */
    public static void z0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.f2.TabFragment) arg1).i1(arg2, arg3, arg4, arg5);
        return;
    }

    /** z1()V */
    public static void z1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.TabFragment) self).stateBox;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f2.TabFragment$g.InProgress;
                    ((api.J5.StateBox) o0).a(o1);
                case 2:
                    o0 = ((api.f2.TabFragment) self).browser;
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
                    o0 = api.f2.View$q.$allocate();
                    ((api.f2.View$q) o0).$init(arg1, arg1);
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
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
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
                    o0 = ((api.f2.TabFragment) self).browser;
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
        o0 = api.z.EventRefererPage.PrivateBrowserScreen;
        return o0;
    }

    /** D1(Ls1/d;)Z */
    public static int D1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.s1.Tab) arg1).getUrl();
        arg1 = api.android.net.Uri.parse(arg1);
        arg1 = ((api.android.net.Uri) arg1).getScheme();
        o0 = "https";
        iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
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
                    arg2 = ((api.f2.TabFragment) self).W0(arg2, arg2);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    return;
            }
        }
    }

    /** F1(Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V */
    public static void F1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.TabFragment) self).searchListener;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).r(o0);
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setText(arg2);
        arg2 = ((api.f2.TabFragment) self).searchListener;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).k(arg2);
        return;
    }

    /** G1(Landroid/view/View;Ljava/lang/String;Lv2/k;Ljava/lang/Integer;)V */
    public static void G1(Object self, Object option, Object sessionId, Object filteringState, Object blockedCount) throws Throwable {
        Object o0 = null;
        o0 = api.f2.TabFragment$r.$allocate();
        ((api.f2.TabFragment$r) o0).$init(self, filteringState, blockedCount, sessionId);
        sessionId = api.M4.PopupRecyclerPackager$f.a(option, o0);
        filteringState = api.f2.B.$allocate();
        ((api.f2.B) filteringState).$init(sessionId, self, option);
        ((api.android.view.View) option).setOnClickListener(filteringState);
        return;
    }

    /** I1(Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V */
    public static void I1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        i0 = api.e.f.t3;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.f2.TabFragment) self).J1(o0, arg2);
        iA2 = api.e.e.u0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        api.p5.EndImage$a.a(arg1, iA2, i2, i0, o1);
        iA2 = api.e.l.Q;
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setEndImageTalkback(iA2);
        return;
    }

    /** J(Ljava/lang/String;)V */
    public static void J(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        o1 = ((api.f2.TabFragment) self).sessionId;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).t0(o1, url);
        return;
    }

    /** J1(Landroid/view/View;Ls1/d;)V */
    public static void J1(Object self, Object option, Object tab) throws Throwable {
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
                    ((api.f2.I) o1).$init(self, tab, o0, option);
                    ((api.android.view.View) option).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        o1 = ((api.f2.TabFragment) self).sessionId;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).g1(o1);
        return;
    }

    /** K0(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ls1/d;)V */
    public static void K0(Object self, Object domain, Object icon, Object tab) throws Throwable {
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
                    o3 = ((api.f2.TabFragment) self).sessionId;
                    o3 = api.android.net.Uri.parse(o3);
                    ((api.android.content.Intent) o2).setData(o3);
                    i3 = 0x80000;
                    ((api.android.content.Intent) o2).addFlags(i3);
                    o3 = "SESSION_ID";
                    o4 = ((api.f2.TabFragment) self).sessionId;
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    o4 = ((api.s1.Tab) tab).getUrl();
                    o5 = "INITIAL_INPUT";
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    o3 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4};
                    o3 = api.androidx.core.os.BundleKt.bundleOf(o3);
                    ((api.android.content.Intent) o2).putExtras(o3);
                    o3 = api.android.content.pm.ShortcutInfo$Builder.$allocate();
                    o4 = ((api.f2.TabFragment) self).sessionId;
                    ((api.android.content.pm.ShortcutInfo$Builder) o3).$init(o0, o4);
                    i0 = api.N8.o.y(domain);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    domain = ((api.s1.Tab) tab).getUrl();
                    domain = api.android.net.Uri.parse(domain);
                    domain = ((api.android.net.Uri) domain).getHost();
                    if (domain != null) { block = 9; continue; }
                case 8:
                    domain = ((api.s1.Tab) tab).getUrl();
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(domain);
                case 10:
                    iA3 = 15;
                    domain = api.N8.o.m1(domain, iA3);
                    domain = ((api.android.content.pm.ShortcutInfo$Builder) o3).setShortLabel(domain);
                    iA3 = 0;
                    tab = null;
                    if (icon == null) { block = 12; continue; }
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
                    o3 = icon;
                    icon = api.androidx.core.graphics.drawable.DrawableKt.toBitmap$default(o3, i4, i5, o6, i7, o8);
                    block = 13; continue;
                case 12:
                    icon = tab;
                case 13:
                    icon = api.android.graphics.drawable.Icon.createWithBitmap(icon);
                    domain = ((api.android.content.pm.ShortcutInfo$Builder) domain).setIcon(icon);
                    domain = ((api.android.content.pm.ShortcutInfo$Builder) domain).setIntent(o2);
                    domain = ((api.android.content.pm.ShortcutInfo$Builder) domain).build();
                    icon = "build(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(domain, icon);
                    icon = ((api.android.content.pm.ShortcutManager) o1).getPinnedShortcuts();
                    o0 = "getPinnedShortcuts(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(icon, o0);
                    icon = ((api.java.lang.Iterable) icon).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) icon).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) icon).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ShortcutInfo.class);
                    o2 = ((api.android.content.pm.ShortcutInfo) o2).getId();
                    o3 = ((api.f2.TabFragment) self).sessionId;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = tab;
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutInfo.class);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    domain = api.f7.q.e(domain);
                    ((api.android.content.pm.ShortcutManager) o1).updateShortcuts(domain);
                    return;
                case 20:
                    ((api.android.content.pm.ShortcutManager) o1).requestPinShortcut(domain, tab);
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
        api.com.adguard.mobile.multikit.common.ui.extension.DrawableExtensions.b(o0);
        i1 = 0;
        o1 = null;
        ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(o0, o1, o1, o1);
        return;
    }

    /** L1(Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V */
    public static void L1(Object self, Object settingsContainer, Object placeholder, Object searchRecycler, Object progressBar, Object clear, Object reload, Object back, Object forward) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o11 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o12 = api.J5.StateBoxBuilder.$allocate();
                    ((api.J5.StateBoxBuilder) o12).$init(o11);
                    o13 = api.f2.TabFragment$g.Normal;
                    o14 = api.f2.TabFragment$t.$allocate();
                    o0 = o14;
                    o1 = self;
                    o2 = o11;
                    o3 = progressBar;
                    o4 = searchRecycler;
                    o5 = placeholder;
                    o6 = settingsContainer;
                    o7 = reload;
                    o8 = clear;
                    o9 = back;
                    o10 = forward;
                    ((api.f2.TabFragment$t) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.StateBoxBuilder) o12).a(o13, o14);
                    o13 = api.f2.TabFragment$g.SearchWithoutSuggestions;
                    o14 = api.f2.TabFragment$u.$allocate();
                    o0 = o14;
                    ((api.f2.TabFragment$u) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.StateBoxBuilder) o12).a(o13, o14);
                    o13 = api.f2.TabFragment$g.SearchWithSuggestions;
                    o14 = api.f2.TabFragment$v.$allocate();
                    o0 = o14;
                    ((api.f2.TabFragment$v) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o12 = ((api.J5.StateBoxBuilder) o12).a(o13, o14);
                    o13 = api.f2.TabFragment$g.InProgress;
                    o14 = api.f2.TabFragment$w.$allocate();
                    o0 = o14;
                    ((api.f2.TabFragment$w) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o0 = ((api.J5.StateBoxBuilder) o12).a(o13, o14);
                    o0 = ((api.J5.StateBoxBuilder) o0).b();
                    ((api.f2.TabFragment) o1).stateBox = o0;
                    return;
            }
        }
    }

    /** M0(Landroid/widget/TextView;Ls1/d;)V */
    public static void M0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = ((api.f2.TabFragment) self).a1(arg2);
        i0 = ((api.f2.TabFragment) self).c1(o0);
        arg2 = ((api.s1.Tab) arg2).getFilteringState();
        iA2 = ((api.f2.TabFragment) self).S0(arg2);
        iA2 = ((api.f2.TabFragment) self).d1(iA2);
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
                    o0 = ((api.f2.TabFragment) self).searchStartIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f2.A.$allocate();
                    ((api.f2.A) o1).$init(self, arg2);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    o0 = ((api.f2.TabFragment) self).searchStartIcon;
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
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.s1.Tab) arg2).getSessionId();
                    o2 = ((api.s1.Tab) arg2).getFilteringState();
                    o3 = ((api.s1.Tab) arg2).getBlockedCount();
                    ((api.f2.TabFragment) self).G1(o0, o1, o2, o3);
                    o0 = ((api.f2.TabFragment) self).a1(arg2);
                    i1 = ((api.f2.TabFragment) self).U0(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.StartImage$a.a(arg1, i1, i2, i3, o4);
                    i0 = ((api.f2.TabFragment) self).V0(o0);
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setStartIconTalkback(i0);
                    o0 = ((api.s1.Tab) arg2).getFilteringState();
                    i0 = ((api.f2.TabFragment) self).S0(o0);
                    iA2 = ((api.s1.Tab) arg2).getKeepEnabled();
                    iA2 = ((api.f2.TabFragment) self).X0(i0, iA2);
                    api.p5.MiddleImage$a.a(arg1, iA2, i2, i3, o4);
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
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    o2 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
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
    public static void O1(Object self, Object tab, Object sourceView) throws Throwable {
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
                    o0 = ((api.s1.Tab) tab).getUrl();
                    o0 = api.android.net.Uri.parse(o0);
                    o0 = ((api.android.net.Uri) o0).getHost();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.s1.Tab) tab).getUrl();
                case 4:
                    o4 = o0;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o3 = ((api.f2.TabFragment) self).Z0(tab);
                    o5 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o5).$init();
                    o8 = api.y4.DialogThemeStrategy.FollowParent;
                    o9 = api.f2.TabFragment$x.$allocate();
                    o0 = o9;
                    o1 = o7;
                    o2 = self;
                    o6 = tab;
                    ((api.f2.TabFragment$x) o0).$init(o1, o2, o3, o4, o5, o6);
                    tab = "Add shortcut";
                    api.C4.SceneDialogPackager$i.a(o7, tab, o8, sourceView, o9);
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
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).S(o1);
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(self);
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).clearFocus();
                case 3:
                    o0 = ((api.f2.TabFragment) self).searchListener;
                    i1 = 0;
                    o1 = null;
                    ((api.f2.TabFragment$e) o0).setCurrentText(o1);
                    return;
            }
        }
    }

    /** P1(Ljava/lang/String;Ljava/util/List;Landroid/view/View;)V */
    public static void P1(Object self, Object url, Object otherBrowserList, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (url != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.y4.DialogThemeStrategy.FollowParent;
                    o2 = api.f2.TabFragment$y.$allocate();
                    ((api.f2.TabFragment$y) o2).$init(otherBrowserList, url, self);
                    url = "Open in other browser";
                    api.C4.DefaultDialogPackager$c.a(o0, url, o1, sourceView, o2);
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
    public static void Q1(Object self, Object tab, Object sourceView) throws Throwable {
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
                    o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o1).$init();
                    o2 = api.y4.DialogThemeStrategy.FollowParent;
                    o3 = api.f2.TabFragment$z.$allocate();
                    ((api.f2.TabFragment$z) o3).$init(self, tab, o1);
                    tab = "Secure dialog";
                    api.C4.SceneDialogPackager$i.a(o0, tab, o2, sourceView, o3);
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
                    o0 = ((api.f2.TabFragment) self).navigationToAppFailedSnackBar;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.f2.TabFragment) self).navigationToAppFailedSnackBar = o1;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.SnackbarWrapper) o0).a();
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
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o1 = api.androidx.core.view.WindowCompat.getInsetsController(o1, o2);
                    o2 = "getInsetsController(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o1).show(i2);
                    ((api.f2.TabFragment) self).B1();
                    i1 = 0x1020002;
                    o1 = ((api.android.app.Activity) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    o2 = ((api.f2.TabFragment) self).savedContentPadding;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i4 = ((api.f2.TabFragment$d) o2).b();
                    i5 = ((api.f2.TabFragment$d) o2).d();
                    i6 = ((api.f2.TabFragment$d) o2).c();
                    i2 = ((api.f2.TabFragment$d) o2).a();
                    ((api.android.view.View) o1).setPadding(i4, i5, i6, i2);
                    ((api.f2.TabFragment) self).savedContentPadding = o3;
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
                    o4 = ((api.f2.TabFragment) self).savedFragmentContainerPadding;
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    i5 = ((api.f2.TabFragment$d) o4).b();
                    i6 = ((api.f2.TabFragment$d) o4).d();
                    i7 = ((api.f2.TabFragment$d) o4).c();
                    i4 = ((api.f2.TabFragment$d) o4).a();
                    ((api.android.view.View) o2).setPadding(i5, i6, i7, i4);
                    ((api.f2.TabFragment) self).savedFragmentContainerPadding = o3;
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
                    o3 = api.e7.Unit.a;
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
                    o0 = api.v2.FilteringState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = api.v2.FilteringState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.v2.FilteringState$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 8:
                    o0 = api.v2.FilteringState$d.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.v2.FilteringState$e.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    iA1 = 1;
                case 12:
                    return iA1;
                case 13:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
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
                    o0 = api.v2.FilteringState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = api.v2.FilteringState$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.v2.FilteringState$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 8:
                    o0 = api.v2.FilteringState$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.v2.FilteringState$d.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    iA1 = 1;
                case 12:
                    return iA1;
                case 13:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** U0(Lf2/L$f;)I */
    public static int U0(Object self, Object secureState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.TabFragment$h.c;
                    iA1 = ((api.java.lang.Enum) secureState).ordinal();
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
                    secureState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) secureState).$init();
                    throw (Throwable) secureState;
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
    public static int V0(Object self, Object secureState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.TabFragment$h.c;
                    iA1 = ((api.java.lang.Enum) secureState).ordinal();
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
                    secureState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) secureState).$init();
                    throw (Throwable) secureState;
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
                        api.kotlin.jvm.internal.Intrinsics.d(arg2);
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
    public static int X0(Object self, int enabled, int keep) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 3; continue; }
                case 1:
                    if (keep == 0) { block = 3; continue; }
                case 2:
                    enabled = api.e.e.o;
                    block = 10; continue;
                case 3:
                    if (enabled != 0) { block = 6; continue; }
                case 4:
                    if (keep == 0) { block = 6; continue; }
                case 5:
                    enabled = api.e.e.m;
                    block = 10; continue;
                case 6:
                    if (enabled == 0) { block = 9; continue; }
                case 7:
                    if (keep != 0) { block = 9; continue; }
                case 8:
                    enabled = api.e.e.F;
                    block = 10; continue;
                case 9:
                    enabled = api.e.e.n;
                case 10:
                    return enabled;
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
                    arg1 = ((api.s1.Tab) arg1).getIcon();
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
    public static void a(Object self, Object view, Object callback) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
                    callback = ((api.f2.TabFragment) self).browser;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (callback == null) { block = 2; continue; }
                case 1:
                    api.W4.VisibilityExtensions.b(callback, i2, i1, o0);
                case 2:
                    callback = ((api.f2.TabFragment) self).fullscreenContainer;
                    if (callback == null) { block = 4; continue; }
                case 3:
                    o3 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i4 = -1;
                    ((api.android.widget.FrameLayout$LayoutParams) o3).$init(i4, i4);
                    ((api.android.view.ViewGroup) callback).addView(view, o3);
                case 4:
                    view = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (view != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA2 = 6;
                    ((api.android.app.Activity) view).setRequestedOrientation(iA2);
                case 7:
                    ((api.f2.TabFragment) self).j1();
                    view = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (view == null) { block = 9; continue; }
                case 8:
                    api.W4.VisibilityExtensions.b(view, i2, i1, o0);
                case 9:
                    view = ((api.f2.TabFragment) self).collapsingView;
                    if (view == null) { block = 11; continue; }
                case 10:
                    api.W4.VisibilityExtensions.b(view, i2, i1, o0);
                case 11:
                    view = ((api.f2.TabFragment) self).collapsedSearch;
                    if (view == null) { block = 13; continue; }
                case 12:
                    api.W4.VisibilityExtensions.b(view, i2, i1, o0);
                case 13:
                    view = ((api.f2.BrowserSearchClearableFragment) self).getSuggestionPermissionRequestView();
                    if (view == null) { block = 15; continue; }
                case 14:
                    api.W4.VisibilityExtensions.b(view, i2, i1, o0);
                case 15:
                    view = ((api.f2.TabFragment) self).fullscreenContainer;
                    if (view == null) { block = 17; continue; }
                case 16:
                    api.W4.VisibilityExtensions.c(view);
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
                    o0 = ((api.s1.Tab) arg1).getCertInfo();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.s1.Tab) arg1).getCertInfo();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.H0.OriginalCertificateInfo) o0).k();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.f2.TabFragment$f.Secure;
                    block = 8; continue;
                case 4:
                    o0 = ((api.s1.Tab) arg1).getCertInfo();
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    iA1 = ((api.f2.TabFragment) self).D1(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.f2.TabFragment$f.NotAvailable;
                    block = 8; continue;
                case 7:
                    arg1 = api.f2.TabFragment$f.NotSecure;
                case 8:
                    return arg1;
            }
        }
    }

    /** b1()Ljava/lang/String; */
    public static Object getSessionId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.TabFragment) self).sessionId;
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.TabFragment) self).D();
        return o0;
    }

    /** c1(Lf2/L$f;)I */
    public static int c1(Object self, Object secureState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.TabFragment$h.c;
                    iA1 = ((api.java.lang.Enum) secureState).ordinal();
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
                    secureState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) secureState).$init();
                    throw (Throwable) secureState;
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
    public static int d1(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.H;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.I;
                case 3:
                    return enabled;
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
                    o0 = ((api.f2.TabFragment) self).fullscreenContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                case 2:
                    o0 = ((api.f2.TabFragment) self).fullscreenContainer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.W4.VisibilityExtensions.b(o0, i3, i1, o2);
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = -1;
                    ((api.android.app.Activity) o0).setRequestedOrientation(i1);
                case 7:
                    ((api.f2.TabFragment) self).R1();
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    api.W4.VisibilityExtensions.c(o0);
                case 9:
                    o0 = ((api.f2.TabFragment) self).collapsingView;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    api.W4.VisibilityExtensions.c(o0);
                case 11:
                    o0 = ((api.f2.TabFragment) self).collapsedSearch;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    api.W4.VisibilityExtensions.c(o0);
                case 13:
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    api.W4.VisibilityExtensions.c(o0);
                case 15:
                    return;
            }
        }
    }

    /** e1(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V */
    public static void e1(Object self, Object browser, Object tabs, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.K2.TabConfiguration$a) configuration).d();
        i1 = ((api.K2.TabConfiguration$a) configuration).g();
        ((api.com.adguard.android.ui.view.BrowserWebView) browser).e(o0, i1);
        browser = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        o0 = ((api.f2.TabFragment) self).sessionId;
        o1 = ((api.K2.TabConfiguration$a) configuration).e();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) browser).t0(o0, o1);
        iA1 = ((api.K2.TabConfiguration$a) configuration).f();
        iA1 = ((api.f2.BrowserSearchClearableFragment) self).H(iA1);
        ((api.android.widget.ImageView) tabs).setImageResource(iA1);
        return;
    }

    /** f1(Landroid/webkit/WebView;LK2/h$b;)V */
    public static void f1(Object self, Object browser, Object configuration) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    configuration = ((api.K2.TabConfiguration$b) configuration).d();
                    ((api.android.webkit.WebView) browser).loadUrl(configuration);
                    browser = ((api.f2.TabFragment) self).stateBox;
                    if (browser == null) { block = 2; continue; }
                case 1:
                    configuration = api.f2.TabFragment$g.InProgress;
                    ((api.J5.StateBox) browser).a(configuration);
                case 2:
                    return;
            }
        }
    }

    /** g1(Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V */
    public static void g1(Object self, Object browser, Object progressBar, Object configuration) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) browser).getConfigured();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    browser = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    progressBar = ((api.f2.TabFragment) self).sessionId;
                    configuration = ((api.f2.TabFragment) self).initialInput;
                    o0 = ((api.f2.TabFragment) self).browserDialogListener;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) browser).U0(progressBar, configuration, o0, self);
                    return;
                case 2:
                    browser = ((api.android.webkit.WebView) browser).getUrl();
                    if (browser != null) { block = 4; continue; }
                case 3:
                    browser = ((api.K2.TabConfiguration$c) configuration).d();
                    browser = ((api.v2.PageLoadingState) browser).b();
                case 4:
                    ((api.f2.TabFragment) self).o1(browser);
                    browser = ((api.K2.TabConfiguration$c) configuration).d();
                    i0 = (browser instanceof api.v2.PageLoadingState$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    browser = ((api.f2.TabFragment) self).stateBox;
                    if (browser == null) { block = 7; continue; }
                case 6:
                    o0 = api.f2.TabFragment$g.InProgress;
                    ((api.J5.StateBox) browser).a(o0);
                case 7:
                    browser = ((api.K2.TabConfiguration$c) configuration).d();
                    browser = bridge.Runtime.cast(browser, api.v2.PageLoadingState$a.class);
                    iA1 = ((api.v2.PageLoadingState$a) browser).c();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) progressBar).setProgress(iA1);
                    block = 11; continue;
                case 8:
                    iA1 = (browser instanceof api.v2.PageLoadingState$b ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    browser = ((api.f2.TabFragment) self).stateBox;
                    if (browser == null) { block = 11; continue; }
                case 10:
                    progressBar = api.f2.TabFragment$g.Normal;
                    ((api.J5.StateBox) browser).a(progressBar);
                case 11:
                    return;
            }
        }
    }

    /** h1(Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V */
    public static void h1(Object self, Object browser, Object configuration) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = ((api.K2.TabConfiguration$d) configuration).d();
        iA2 = ((api.K2.TabConfiguration$d) configuration).e();
        ((api.com.adguard.android.ui.view.BrowserWebView) browser).e(o0, iA2);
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
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = api.androidx.core.view.WindowCompat.getInsetsController(o1, o2);
                    o3 = "getInsetsController(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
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
                    o1 = api.f2.TabFragment$d.$allocate();
                    i2 = ((api.android.view.View) o0).getPaddingLeft();
                    i3 = ((api.android.view.View) o0).getPaddingTop();
                    i4 = ((api.android.view.View) o0).getPaddingRight();
                    i5 = ((api.android.view.View) o0).getPaddingBottom();
                    ((api.f2.TabFragment$d) o1).$init(i2, i3, i4, i5);
                    ((api.f2.TabFragment) self).savedContentPadding = o1;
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
                    o3 = api.f2.TabFragment$d.$allocate();
                    i4 = ((api.android.view.View) o2).getPaddingLeft();
                    i5 = ((api.android.view.View) o2).getPaddingTop();
                    i6 = ((api.android.view.View) o2).getPaddingRight();
                    i7 = ((api.android.view.View) o2).getPaddingBottom();
                    ((api.f2.TabFragment$d) o3).$init(i4, i5, i6, i7);
                    ((api.f2.TabFragment) self).savedFragmentContainerPadding = o3;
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
    public static void n1(Object self, Object anchorView, Object arg2, Object packageName, Object appName) throws Throwable {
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
                    if (anchorView != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.intent.action.VIEW";
                    o3 = api.android.net.Uri.parse(arg2);
                    ((api.android.content.Intent) o1).$init$2(o2, o3);
                    ((api.android.content.Intent) o1).setPackage(packageName);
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
                    o2 = api.f2.TabFragment.F;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(packageName);
                    packageName = " application with url ";
                    ((api.java.lang.StringBuilder) o3).append(packageName);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).error(arg2, o1);
                    arg2 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) arg2).$init(o0);
                    anchorView = ((api.a5.AbstractSnackBuilder) arg2).f(anchorView);
                    anchorView = bridge.Runtime.cast(anchorView, api.a5.Snack$h.class);
                    iA2 = api.e.l.lA;
                    packageName = new api.java.lang.Object[] {(api.java.lang.Object) appName};
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getString(iA2, packageName);
                    packageName = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, packageName);
                    anchorView = ((api.a5.AbstractSnackBuilder) anchorView).v(arg2);
                    anchorView = bridge.Runtime.cast(anchorView, api.a5.Snack$h.class);
                    iA2 = 0;
                    arg2 = null;
                    anchorView = ((api.a5.AbstractSnackBuilder) anchorView).k(iA2);
                    anchorView = bridge.Runtime.cast(anchorView, api.a5.Snack$h.class);
                    anchorView = ((api.a5.AbstractSnackBuilder) anchorView).j();
                    anchorView = bridge.Runtime.cast(anchorView, api.b5.DefaultSnackbarWrapper.class);
                    ((api.f2.TabFragment) self).navigationToAppFailedSnackBar = anchorView;
                    if (anchorView == null) { block = 9; continue; }
                case 8:
                    ((api.b5.SnackbarWrapper) anchorView).d();
                case 9:
                    return;
            }
        }
    }

    /** o1(Ljava/lang/String;)V */
    public static void o1(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.f2.TabFragment) self).browser;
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
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i1 != 0) { block = 13; continue; }
                case 8:
                    if (url == null) { block = 13; continue; }
                case 9:
                    o1 = api.N8.o.Q0(url, o4, o5, i3, o5);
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
                    ((api.f2.TabFragment) self).F1(o0, o1);
                    o0 = ((api.f2.TabFragment) self).collapsedSearch;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.f2.TabFragment) self).E1(o0, url);
                case 13:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.W1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.f2.BrowserSearchClearableFragment) self).onDestroyView();
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).X(o1);
                    o0 = ((api.f2.TabFragment) self).searchStartIcon;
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
                    ((api.f2.TabFragment) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 5:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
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
                    ((api.f2.TabFragment) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 13:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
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
                    ((api.f2.TabFragment) self).Q0(o0);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 21:
                    ((api.f2.BrowserSearchClearableFragment) self).setRecyclerAssistant(o2);
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(outState);
                    o0 = ((api.f2.TabFragment) self).browser;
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
                    ((api.android.os.BaseBundle) outState).putString(o2, o0);
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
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
                    o2 = ((api.f2.TabFragment) self).stateBox;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.J5.StateBox) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.f2.TabFragment$g.class);
                    block = 10; continue;
                case 9:
                    o2 = o1;
                case 10:
                    o3 = api.f2.TabFragment$g.SearchWithoutSuggestions;
                    if (o2 == o3) { block = 15; continue; }
                case 11:
                    o2 = ((api.f2.TabFragment) self).stateBox;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o2 = ((api.J5.StateBox) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.f2.TabFragment$g.class);
                    block = 14; continue;
                case 13:
                    o2 = o1;
                case 14:
                    o3 = api.f2.TabFragment$g.SearchWithSuggestions;
                    if (o2 != o3) { block = 16; continue; }
                case 15:
                    o1 = o0;
                case 16:
                    o0 = "SAVED_SEARCH_INPUT";
                    ((api.android.os.BaseBundle) outState).putString(o0, o1);
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.android.webkit.WebView) o0).saveState(outState);
                case 18:
                    o0 = "WEBVIEW_CHROMIUM_STATE";
                    o1 = ((api.android.os.Bundle) outState).getByteArray(o0);
                    if (o1 == null) { block = 21; continue; }
                case 19:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0x19000;
                    if (i1 <= i2) { block = 21; continue; }
                case 20:
                    ((api.android.os.Bundle) outState).remove(o0);
                case 21:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null;
        int i0 = 0, i1 = 0, i2 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = view;
                    o11 = savedInstanceState;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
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
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o9, i2, o12, i1, o12);
                    return;
                case 5:
                    ((api.f2.TabFragment) o9).sessionId = o0;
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
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o9, i2, o12, i1, o12);
                    return;
                case 12:
                    ((api.f2.TabFragment) o9).initialInput = o0;
                    i0 = api.e.f.y1;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.com.adguard.android.ui.view.BrowserWebView.class);
                    ((api.f2.TabFragment) o9).browser = o14;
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
                    ((api.f2.BrowserSearchClearableFragment) o9).setSearch(o15);
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.android.widget.TextView.class);
                    ((api.f2.TabFragment) o9).collapsedSearch = o8;
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.f2.TabFragment) o9).collapsingView = o7;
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
                    ((api.f2.TabFragment) o9).tabs = o1;
                    i0 = api.e.f.D5;
                    o0 = ((api.android.view.View) o10).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.f2.TabFragment) o9).fullscreenContainer = o0;
                    o0 = api.f2.TabFragment$a.$allocate();
                    ((api.f2.TabFragment$a) o0).$init(o9);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o14).d(o0);
                    o0 = ((api.f2.TabFragment) o9).longClickByPointListener;
                    ((api.android.view.View) o14).setOnTouchListener(o0);
                    o0 = ((api.f2.TabFragment) o9).longClickByPointListener;
                    ((api.android.view.View) o14).setOnLongClickListener(o0);
                    if (o15 == null) { block = 24; continue; }
                case 23:
                    o0 = api.f2.TabFragment$n.$allocate();
                    ((api.f2.TabFragment$n) o0).$init(o15, o9);
                    api.G2.ConstructIEIIExtensions.a(o15, o0);
                case 24:
                    if (o15 == null) { block = 26; continue; }
                case 25:
                    o0 = ((api.f2.TabFragment) o9).searchListener;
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
                    ((api.f2.TabFragment) o9).searchStartIcon = o0;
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
                    o0 = api.f2.TabFragment$o.$allocate();
                    o1 = o25;
                    ((api.f2.TabFragment$o) o0).$init(o8, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o8).j(o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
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
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o8).i(o1, o0);
                    api.kotlin.jvm.internal.Intrinsics.d(o24);
                    api.kotlin.jvm.internal.Intrinsics.d(o16);
                    api.kotlin.jvm.internal.Intrinsics.d(o18);
                    api.kotlin.jvm.internal.Intrinsics.d(o17);
                    api.kotlin.jvm.internal.Intrinsics.d(o11);
                    api.kotlin.jvm.internal.Intrinsics.d(o19);
                    api.kotlin.jvm.internal.Intrinsics.d(o7);
                    api.kotlin.jvm.internal.Intrinsics.d(o12);
                    o0 = self;
                    o1 = o24;
                    o2 = o16;
                    o3 = o18;
                    o4 = o17;
                    o5 = o11;
                    o6 = o19;
                    o8 = o12;
                    ((api.f2.TabFragment) o0).L1(o1, o2, o3, o4, o5, o6, o7, o8);
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    api.kotlin.jvm.internal.Intrinsics.d(o14);
                    api.kotlin.jvm.internal.Intrinsics.d(o13);
                    o2 = o14;
                    o3 = o17;
                    o4 = o18;
                    o5 = o13;
                    ((api.f2.TabFragment) o0).p1(o1, o2, o3, o4, o5);
                    ((api.f2.BrowserSearchClearableFragment) self).Q(view);
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(self);
                    o0 = savedInstanceState;
                    if (o0 == null) { block = 45; continue; }
                case 34:
                    o1 = "SAVED_SEARCH_INPUT";
                    o1 = ((api.android.os.BaseBundle) o0).getString(o1);
                    ((api.android.webkit.WebView) o14).restoreState(o0);
                    o2 = o21;
                    o0 = ((api.android.os.BaseBundle) o0).getString(o2);
                    if (o0 != null) { block = 36; continue; }
                case 35:
                    o0 = ((api.f2.TabFragment) o9).initialInput;
                    block = 37; continue;
                case 36:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 37:
                    ((api.f2.TabFragment) o9).initialInput = o0;
                    if (o1 == null) { block = 42; continue; }
                case 38:
                    i0 = ((api.java.lang.CharSequence) o1).length();
                    if (i0 != 0) { block = 40; continue; }
                case 39:
                    block = 42; continue;
                case 40:
                    if (o15 == null) { block = 45; continue; }
                case 41:
                    o0 = api.f2.TabFragment$p.$allocate();
                    ((api.f2.TabFragment$p) o0).$init(o15, o9, o1);
                    api.W4.ListenerExtensions.b(o15, o0);
                    o12 = api.e7.Unit.a;
                    block = 46; continue;
                case 42:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).n0(o1);
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).a1(o1);
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    o2 = ((api.f2.TabFragment) o9).browserDialogListener;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).l1(o1, o2, o9);
                    o12 = api.e7.Unit.a;
                    block = 46; continue;
                case 44:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    o2 = ((api.f2.TabFragment) o9).initialInput;
                    o3 = ((api.f2.TabFragment) o9).browserDialogListener;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).U0(o1, o2, o3, o9);
                    o12 = api.e7.Unit.a;
                    block = 46; continue;
                case 45:
                    i12 = 0;
                    o12 = null;
                case 46:
                    if (o12 != null) { block = 48; continue; }
                case 47:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) o9).sessionId;
                    o2 = ((api.f2.TabFragment) o9).initialInput;
                    o3 = ((api.f2.TabFragment) o9).browserDialogListener;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).U0(o1, o2, o3, o9);
                case 48:
                    ((api.f2.TabFragment) self).M1();
                    return;
            }
        }
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(savedInstanceState);
                    if (savedInstanceState == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.webkit.WebView) o0).restoreState(savedInstanceState);
                case 3:
                    o0 = "LAST_OPENED_URL";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o0);
                    if (savedInstanceState != null) { block = 5; continue; }
                case 4:
                    savedInstanceState = ((api.f2.TabFragment) self).initialInput;
                    block = 6; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
                case 6:
                    ((api.f2.TabFragment) self).initialInput = savedInstanceState;
                case 7:
                    return;
            }
        }
    }

    /** p1(Ljava/lang/String;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V */
    public static void p1(Object self, Object sessionId, Object browser, Object progressBar, Object searchRecycler, Object tabs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.f2.TabFragment$j.$allocate();
        o3 = o2;
        o4 = self;
        o5 = browser;
        o6 = tabs;
        o7 = progressBar;
        o8 = searchRecycler;
        ((api.f2.TabFragment$j) o3).$init(o4, o5, o6, o7, o8);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).D0(sessionId, o1, o2);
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
                    o0 = ((api.f2.TabFragment) self).stateBox;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J5.StateBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.f2.TabFragment$g.class);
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
                    o3 = api.f2.TabFragment$h.a;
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
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.android.webkit.WebView) o0).getUrl();
                case 14:
                    if (o1 == null) { block = 22; continue; }
                case 15:
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 21; continue; }
                case 16:
                    o0 = ((api.android.webkit.WebView) o0).getUrl();
                    if (o0 == null) { block = 21; continue; }
                case 17:
                    o1 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    ((api.f2.TabFragment) self).F1(o1, o0);
                case 19:
                    o1 = ((api.f2.TabFragment) self).collapsedSearch;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.f2.TabFragment) self).E1(o1, o0);
                case 21:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).S(o1);
                    block = 39; continue;
                case 22:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    i2 = ((api.f2.TabFragment) self).m1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).b0(o1, i2);
                    block = 39; continue;
                case 23:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o0 == null) { block = 29; continue; }
                case 24:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 29; continue; }
                case 25:
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 != i3) { block = 29; continue; }
                case 26:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (o0 == null) { block = 29; continue; }
                case 27:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) o0).getEditTextView();
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    ((api.android.view.View) o0).clearFocus();
                case 29:
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 34; continue; }
                case 30:
                    i0 = ((api.android.webkit.WebView) o0).canGoBack();
                    if (i0 != i3) { block = 34; continue; }
                case 31:
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 33; continue; }
                case 32:
                    ((api.android.webkit.WebView) o0).goBack();
                case 33:
                    return i3;
                case 34:
                    o0 = api.f2.TabFragment$m.$allocate();
                    ((api.f2.TabFragment$m) o0).$init(self);
                    o2 = ((api.f2.TabFragment) self).browser;
                    if (o2 == null) { block = 36; continue; }
                case 35:
                    o1 = api.f2.TabFragment$k.$allocate();
                    ((api.f2.TabFragment$k) o1).$init(self, o0);
                    o4 = api.f2.TabFragment$l.$allocate();
                    ((api.f2.TabFragment$l) o4).$init(o0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o2).g(o1, o4);
                    o1 = api.e7.Unit.a;
                case 36:
                    if (o1 != null) { block = 39; continue; }
                case 37:
                    ((api.t7.Functions$a) o0).invoke();
                    block = 39; continue;
                case 38:
                    o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    o1 = ((api.f2.TabFragment) self).sessionId;
                    i2 = ((api.f2.TabFragment) self).m1();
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
                    o0 = ((api.f2.TabFragment) self).browser;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.WebView) o0).onPause();
                case 2:
                    return;
            }
        }
    }

    /** x1(Ljava/lang/String;)V */
    public static void x1(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        o1 = ((api.f2.TabFragment) self).sessionId;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).X0(o1, input);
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
                    o0 = ((api.f2.TabFragment) self).tabs;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
                    i1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o1).o0();
                    i1 = ((api.f2.BrowserSearchClearableFragment) self).H(i1);
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                case 2:
                    return;
            }
        }
    }

    /** z(Lf2/l$a;)V */
    public static void z(Object self, Object cancelSearchStrategy) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cancelSearchStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(cancelSearchStrategy, o0);
                    o0 = api.f2.TabFragment$h.b;
                    iA1 = ((api.java.lang.Enum) cancelSearchStrategy).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    cancelSearchStrategy = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (cancelSearchStrategy == null) { block = 5; continue; }
                case 4:
                    cancelSearchStrategy = ((api.com.adguard.android.ui.view.ConstructIEII) cancelSearchStrategy).getText();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    cancelSearchStrategy = null;
                case 6:
                    if (cancelSearchStrategy == null) { block = 12; continue; }
                case 7:
                    iA1 = api.N8.o.y(cancelSearchStrategy);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    cancelSearchStrategy = ((api.f2.BrowserSearchClearableFragment) self).getSearch();
                    if (cancelSearchStrategy == null) { block = 11; continue; }
                case 10:
                    o0 = "";
                    ((api.com.adguard.android.ui.view.ConstructIEII) cancelSearchStrategy).setText(o0);
                case 11:
                    return;
                case 12:
                    ((api.f2.TabFragment) self).P0();
                    block = 14; continue;
                case 13:
                    ((api.f2.TabFragment) self).P0();
                case 14:
                    return;
            }
        }
    }
}
