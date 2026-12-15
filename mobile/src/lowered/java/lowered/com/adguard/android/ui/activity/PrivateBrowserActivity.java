package lowered.com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt (com.adguard.android.ui.activity.PrivateBrowserActivity) */
public final class PrivateBrowserActivity {
    /** Lcom/adguard/android/ui/activity/PrivateBrowserActivity$a; */
    public static Object x;
    /** LC3/a; */
    public static Object y;
    /** LC2/g; */
    public Object symbioticConfiguration;
    /** LT4/d$a; */
    public Object edgeToEdgeParams;
    /** Le7/g; */
    public Object s;
    /** Le7/g; */
    public Object bus;
    /** Landroid/os/HandlerThread; */
    public Object cookieCleanerThread;
    /** Ly4/b; */
    public Object dialog;
    /** Lcom/adguard/android/ui/viewmodel/browser/a; */
    public Object lastProcessedStrategy;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.x = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.y = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o0 = self;
        ((api.T4.SymbioticActivity) self).$init();
        o7 = api.C2.SymbioticConfiguration.$allocate();
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o7;
        ((api.C2.SymbioticConfiguration) o1).$init(i2, i3, i4, i5, o6);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).symbioticConfiguration = o7;
        o1 = api.T4.SymbioticActivity$a.$allocate();
        i15 = 61;
        i16 = 0;
        o16 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o8 = o1;
        ((api.T4.SymbioticActivity$a) o8).$init(i9, i10, i11, i12, i13, i14, i15, o16);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).edgeToEdgeParams = o1;
        o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$l.$allocate();
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$l) o1).$init(o2);
        o3 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o4 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$m.$allocate();
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$m) o5).$init(o0);
        o6 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$n.$allocate();
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$n) o6).$init(o2, o0);
        ((api.androidx.lifecycle.ViewModelLazy) o3).$init(o4, o5, o1, o6);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).s = o3;
        o1 = api.v3.d.a;
        o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$k.$allocate();
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$k) o1).$init(o2);
        o1 = api.e7.h.b(o1);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).bus = o1;
        o1 = api.android.os.HandlerThread.$allocate();
        o2 = "CookieCleanerThread";
        ((api.android.os.HandlerThread) o1).$init(o2);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) o0).cookieCleanerThread = o1;
        return;
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** I(Lt7/a;)V */
    public static void I(Object arg1) throws Throwable {
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.X(arg1);
        return;
    }

    /** J(Landroid/webkit/CookieManager;Lt7/a;Ljava/lang/Boolean;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.PrivateBrowserActivity.Y(arg1, arg2, arg3);
        return;
    }

    /** K(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.U(arg1, arg2);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)Ly4/b; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).dialog;
        return arg1;
    }

    /** M()LC3/a; */
    public static Object M() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
        return o0;
    }

    /** N(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)Lcom/adguard/android/ui/viewmodel/browser/a; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).lastProcessedStrategy;
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)V */
    public static void O(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).e0();
        return;
    }

    /** P(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).g0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lcom/adguard/android/ui/viewmodel/browser/a;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).p0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).dialog = arg2;
        return;
    }

    /** S(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lcom/adguard/android/ui/viewmodel/browser/a;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).lastProcessedStrategy = arg2;
        return;
    }

    /** U(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object U(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "windowInsets";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingTop();
        i3 = ((api.android.view.View) arg1).getPaddingRight();
        ((api.android.view.View) arg1).setPadding(i1, i2, i3, i0);
        return arg2;
    }

    /** W(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;ZLt7/a;ILjava/lang/Object;)V */
    public static void W(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$e.e;
                case 3:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) arg1).V(arg2, arg3);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: clearWebViews";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** X(Lt7/a;)V */
    public static void X(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$onCookiesCleared";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.android.webkit.CookieManager.getInstance();
        ((api.android.webkit.CookieManager) o0).flush();
        o1 = api.N1.p.$allocate();
        ((api.N1.p) o1).$init(o0, arg1);
        ((api.android.webkit.CookieManager) o0).removeAllCookies(o1);
        return;
    }

    /** Y(Landroid/webkit/CookieManager;Lt7/a;Ljava/lang/Boolean;)V */
    public static void Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "$onCookiesCleared";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        ((api.android.webkit.CookieManager) arg1).flush();
        ((api.t7.Functions$a) arg2).invoke();
        return;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    i3 = ((api.androidx.fragment.app.Fragment) o2).isVisible();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.Fragment) o2).isAdded();
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).h0();
                    o0 = api.e7.Unit.a;
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = "Unable to find current fragment";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    return;
                case 8:
                    i0 = (o1 instanceof api.Z4.NavigationFragment ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.Z4.NavigationFragment.class);
                    i0 = ((api.Z4.NavigationFragment) o1).v();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).h0();
                    return;
            }
        }
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).getBackStackEntryCount();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    ((api.androidx.fragment.app.FragmentManager) o0).popBackStack();
                    return;
                case 3:
                    ((api.android.app.Activity) self).finishAndRemoveTask();
                    return;
            }
        }
    }

    /** t0()V */
    public static void t0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.y4.DialogThemeStrategy.FollowParent;
        o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$j.$allocate();
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$j) o1).$init(self);
        o2 = "Clear all data";
        i3 = 0;
        o3 = null;
        api.C4.DefaultDialogPackager$c.a(self, o2, o0, o3, o1);
        return;
    }

    /** C()LT4/d$a; */
    public static Object getEdgeToEdgeParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).edgeToEdgeParams;
        return o0;
    }

    /** G()LT4/f; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getSymbioticConfiguration();
        return o0;
    }

    /** T(Lcom/adguard/android/storage/Theme;)V */
    public static void T(Object self, Object appTheme) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$b.a;
                    iA1 = ((api.java.lang.Enum) appTheme).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (iA1 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    appTheme = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) appTheme).$init();
                    throw (Throwable) appTheme;
                case 6:
                    appTheme = api.g5.ThemeAssistant.a;
                    iA1 = ((api.g5.ThemeAssistant) appTheme).a();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.m.a;
                    block = 11; continue;
                case 8:
                    iA1 = api.e.m.b;
                    block = 11; continue;
                case 9:
                    iA1 = api.e.m.a;
                    block = 11; continue;
                case 10:
                    iA1 = api.e.m.b;
                case 11:
                    o1 = ((api.android.content.Context) self).getTheme();
                    ((api.android.content.res.Resources$Theme) o1).applyStyle(iA1, i0);
                    return;
            }
        }
    }

    /** V(ZLt7/a;)V */
    public static void V(Object self, int clearCookies, Object onCookiesCleared) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.webkit.WebView.$allocate();
                    ((api.android.webkit.WebView) o0).$init(self);
                    ((api.android.webkit.WebView) o0).clearMatches();
                    ((api.android.webkit.WebView) o0).clearSslPreferences();
                    ((api.android.webkit.WebView) o0).clearFormData();
                    ((api.android.webkit.WebView) o0).clearHistory();
                    i1 = 1;
                    ((api.android.webkit.WebView) o0).clearCache(i1);
                    if (clearCookies != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).cookieCleanerThread;
                    clearCookies = ((api.java.lang.Thread) oA1).isAlive();
                    if (clearCookies != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).cookieCleanerThread;
                    ((api.java.lang.Thread) oA1).start();
                case 4:
                    oA1 = api.android.os.Handler.$allocate();
                    o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).cookieCleanerThread;
                    o0 = ((api.android.os.HandlerThread) o0).getLooper();
                    ((api.android.os.Handler) oA1).$init(o0);
                    o0 = api.N1.n.$allocate();
                    ((api.N1.n) o0).$init(onCookiesCleared);
                    ((api.android.os.Handler) oA1).post(o0);
                    return;
            }
        }
    }

    /** Z(Lcom/adguard/android/ui/viewmodel/browser/a$b;)V */
    public static void Z(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$b) configuration).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "close all tabs, clear WebViews and open home screen";
                    block = 3; continue;
                case 2:
                    o0 = "close all tabs and open home screen";
                case 3:
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o4 = "\' received";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(o2);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o2 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).getFragments();
                    o4 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.Fragment.class);
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Removing fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o4);
                    block = 4; continue;
                case 6:
                    o2 = api.f2.BrowserHomeFragment.$allocate();
                    ((api.f2.BrowserHomeFragment) o2).$init();
                    i4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$b) configuration).a();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = api.java.lang.Boolean.TRUE;
                    o5 = "flag_show_data_cleared_snack";
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    o4 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o4};
                    o4 = api.androidx.core.os.BundleKt.bundleOf(o4);
                    ((api.androidx.fragment.app.Fragment) o2).setArguments(o4);
                case 8:
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Adding fragment ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o5);
                    i5 = api.e.f.Y3;
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) o1).add(i5, o2);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).commit();
                    iA1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$b) configuration).a();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    configuration = api.com.adguard.android.ui.activity.PrivateBrowserActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$f) configuration).$init(self);
                    i1 = 1;
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).V(i1, configuration);
                case 10:
                    configuration = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) configuration).$init();
                    ((api.java.lang.StringBuilder) configuration).append(o3);
                    ((api.java.lang.StringBuilder) configuration).append(o0);
                    o0 = "\' processed";
                    ((api.java.lang.StringBuilder) configuration).append(o0);
                    configuration = ((api.java.lang.StringBuilder) configuration).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(configuration);
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = "Request \'close splash screen and open home tab\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = api.f2.BrowserHomeFragment.$allocate();
                    ((api.f2.BrowserHomeFragment) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o2 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).getFragments();
                    o3 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Removing fragment: ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o5);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o3);
                    block = 1; continue;
                case 3:
                    o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Adding fragment: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).debug(o3);
                    i3 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o1).add(i3, o0);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = "Request \'close splash screen\' processed";
                    ((api.C3.AsyncLoggerDecorator) o2).debug(o0);
                    return;
            }
        }
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d(self, arg1, arg2, arg3);
        return;
    }

    /** b0()Lz/e; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.PrivateBrowserScreen;
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).b0();
        return o0;
    }

    /** c0()LC2/g; */
    public static Object getSymbioticConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).symbioticConfiguration;
        return o0;
    }

    /** d0()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).s;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** f0(Lcom/adguard/android/ui/viewmodel/browser/a$e;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'hide tab and open home screen for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).q0(o0);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragments();
                    o3 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    i4 = (o3 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    o5 = ((api.f2.TabFragment) o4).getSessionId();
                    o6 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$e) arg1).a();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = ((api.f2.TabFragment) o4).getSessionId();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Hiding fragment for session id ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = " (pending delete)";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.f2.TabFragment) o4).w1();
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 1; continue;
                case 5:
                    i4 = (o3 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Dismissing snack and hiding fragment ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o5);
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.f2.OpenedTabsFragment.class);
                    ((api.f2.OpenedTabsFragment) o4).H();
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 1; continue;
                case 7:
                    i4 = ((api.androidx.fragment.app.Fragment) o3).isVisible();
                    if (i4 == 0) { block = 1; continue; }
                case 8:
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o5);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 1; continue;
                case 9:
                    o1 = api.f2.BrowserHomeFragment.$allocate();
                    ((api.f2.BrowserHomeFragment) o1).$init();
                    o3 = api.java.lang.Boolean.TRUE;
                    o4 = "flag_show_tab_closed_snack";
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    o4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$e) arg1).a();
                    o5 = "extra_closed_tab_session_id";
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    o3 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4};
                    o3 = api.androidx.core.os.BundleKt.bundleOf(o3);
                    ((api.androidx.fragment.app.Fragment) o1).setArguments(o3);
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Adding fragment ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    i4 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o0).add(i4, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(arg1);
                    return;
            }
        }
    }

    /** g0(Ly4/b;)V */
    public static void g0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.android.view.Window) arg1).getDecorView();
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.app.Activity) self).getWindow();
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    i0 = 32;
                    ((api.android.view.View) arg1).sendAccessibilityEvent(i0);
                    return;
                case 8:
                    arg1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$g.$allocate();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$g) arg1).$init(o1, o1);
                    api.androidx.core.view.OneShotPreDrawListener.add(o1, arg1);
                    return;
            }
        }
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b(self, arg1, arg2);
        return;
    }

    /** i0()V */
    public static void i0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = "Request \'open create shortcut screen\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragments();
                    o2 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    i3 = (o2 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    o4 = "Removing fragment ";
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o2);
                    block = 1; continue;
                case 4:
                    i3 = (o2 instanceof api.f2.BrowserHomeFragment ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o2);
                    block = 1; continue;
                case 6:
                    i3 = (o2 instanceof api.f2.CreateShortcutsFragment ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o2);
                    block = 1; continue;
                case 8:
                    i3 = ((api.androidx.fragment.app.Fragment) o2).isVisible();
                    if (i3 == 0) { block = 1; continue; }
                case 9:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o2);
                    block = 1; continue;
                case 10:
                    o1 = api.f2.CreateShortcutsFragment.$allocate();
                    ((api.f2.CreateShortcutsFragment) o1).$init();
                    o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Adding fragment ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).debug(o3);
                    i2 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o0).add(i2, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    return;
            }
        }
    }

    /** j0(Lcom/adguard/android/ui/viewmodel/browser/a$i;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'open home screen for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).q0(o0);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragments();
                    o3 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    i4 = (o3 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    o5 = ((api.f2.TabFragment) o4).getSessionId();
                    o6 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$i) arg1).a();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = ((api.f2.TabFragment) o4).getSessionId();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Removing fragment for session id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 1; continue;
                case 5:
                    i4 = ((api.androidx.fragment.app.Fragment) o3).isVisible();
                    if (i4 == 0) { block = 1; continue; }
                case 6:
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).debug(o5);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 1; continue;
                case 7:
                    o1 = api.f2.BrowserHomeFragment.$allocate();
                    ((api.f2.BrowserHomeFragment) o1).$init();
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Adding fragment ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    i4 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o0).add(i4, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(arg1);
                    return;
            }
        }
    }

    /** k0(Lcom/adguard/android/ui/viewmodel/browser/a$j;)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'open new tab for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = api.f2.TabFragment.$allocate();
                    ((api.f2.TabFragment) o0).$init();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$j) arg1).c();
                    o3 = "SESSION_ID";
                    o1 = api.e7.Tuples$t.a(o3, o1);
                    o3 = "INITIAL_INPUT";
                    o4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$j) arg1).b();
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    i4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$j) arg1).a();
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    o5 = "OPENED_FROM_EXTERNAL_LINK";
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4};
                    o1 = api.androidx.core.os.BundleKt.bundleOf(o1);
                    ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o3 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).q0(o1);
                    o3 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragments();
                    o4 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.Fragment.class);
                    i5 = (o4 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    o6 = "Removing fragment ";
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o4);
                    block = 1; continue;
                case 4:
                    i5 = (o4 instanceof api.f2.BrowserHomeFragment ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o4);
                    block = 1; continue;
                case 6:
                    i5 = ((api.androidx.fragment.app.Fragment) o4).isVisible();
                    if (i5 == 0) { block = 1; continue; }
                case 7:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).hide(o4);
                    block = 1; continue;
                case 8:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = ((api.f2.TabFragment) o0).getSessionId();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Adding fragment for session ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    i4 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o1).add(i4, o0);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(arg1);
                    return;
            }
        }
    }

    /** l0(J)V */
    public static void l0(Object self, long startTime) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i3 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
        o1 = "Request \'open splash screen\' received";
        ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
        o1 = api.f2.BrowserSplashFragment.$allocate();
        ((api.f2.BrowserSplashFragment) o1).$init();
        o2 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
        o2 = ((api.androidx.fragment.app.FragmentManager) o2).beginTransaction();
        o3 = "beginTransaction(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Adding fragment: ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o3 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).debug(o3);
        i3 = api.e.f.Y3;
        o1 = ((api.androidx.fragment.app.FragmentTransaction) o2).add(i3, o1);
        ((api.androidx.fragment.app.FragmentTransaction) o1).commit();
        o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$h.$allocate();
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$h) o1).$init(self, startTime);
        iA1 = 1;
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).V(iA1, o1);
        oA1 = "Request \'open splash screen\' processed";
        ((api.C3.AsyncLoggerDecorator) o0).debug(oA1);
        return;
    }

    /** m0(Lcom/adguard/android/ui/viewmodel/browser/a$h;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'open tab for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = (o4 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 11; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.f2.TabFragment.class);
                    o6 = ((api.f2.TabFragment) o5).getSessionId();
                    o7 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$h) arg1).a();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 != 0) { block = 10; continue; }
                case 7:
                    o5 = ((api.androidx.fragment.app.Fragment) o5).getArguments();
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o4 = "SESSION_ID";
                    o4 = ((api.android.os.BaseBundle) o5).getString(o4);
                case 9:
                    o5 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$h) arg1).a();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 10:
                    o4 = o3;
                case 11:
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o3 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).q0(o0);
                    o3 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragments();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    o1 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 24; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    i5 = (o3 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i5 == 0) { block = 18; continue; }
                case 16:
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.f2.TabFragment.class);
                    o6 = ((api.f2.TabFragment) o5).getSessionId();
                    o7 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$h) arg1).b();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    o6 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o5 = ((api.f2.TabFragment) o5).getSessionId();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Closing tab for session ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o6).debug(o5);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 14; continue;
                case 18:
                    i5 = (o3 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    o6 = "Removing fragment ";
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o3);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 14; continue;
                case 20:
                    i5 = (o3 instanceof api.f2.BrowserHomeFragment ? 1 : 0);
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o3);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 14; continue;
                case 22:
                    i5 = ((api.androidx.fragment.app.Fragment) o3).isVisible();
                    if (i5 == 0) { block = 14; continue; }
                case 23:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o3);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 14; continue;
                case 24:
                    i1 = ((api.androidx.fragment.app.Fragment) o4).isAdded();
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o3 = ((api.f2.TabFragment) o4).getSessionId();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Showing fragment for session ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(o3);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).show(o4);
                    ((api.f2.TabFragment) o4).C1();
                    ((api.f2.TabFragment) o4).y1();
                    block = 27; continue;
                case 26:
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o3 = ((api.f2.TabFragment) o4).getSessionId();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Adding fragment for session ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(o3);
                    i1 = api.e.f.Y3;
                    ((api.androidx.fragment.app.FragmentTransaction) o0).add(i1, o4);
                case 27:
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(arg1);
                    return;
            }
        }
    }

    /** n0(Lcom/adguard/android/ui/viewmodel/browser/a$k;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'open tabs screen for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = api.f2.OpenedTabsFragment.$allocate();
                    ((api.f2.OpenedTabsFragment) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o3 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).q0(o1);
                    o3 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragments();
                    o4 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.Fragment.class);
                    i5 = (o4 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    o6 = "Removing fragment ";
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o4);
                    block = 1; continue;
                case 4:
                    i5 = (o4 instanceof api.f2.BrowserHomeFragment ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o4);
                    block = 1; continue;
                case 6:
                    i5 = ((api.androidx.fragment.app.Fragment) o4).isVisible();
                    if (i5 == 0) { block = 1; continue; }
                case 7:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o4);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).hide(o4);
                    block = 1; continue;
                case 8:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Adding fragment ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o4);
                    i4 = api.e.f.Y3;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o1).add(i4, o0);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(arg1);
                    return;
            }
        }
    }

    /** o0(Landroid/content/Intent;)V */
    public static void o0(Object self, Object intent) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (intent == null) { block = 3; continue; }
                case 1:
                    o1 = "browser_url";
                    intent = ((api.android.content.Intent) intent).getStringExtra(o1);
                    if (intent == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o1).N0(intent, i0);
                    return;
                case 3:
                    intent = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    intent = ((api.androidx.fragment.app.FragmentManager) intent).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(intent, o1);
                    iA1 = ((api.java.util.Collection) intent).isEmpty();
                    iA1 = iA1 ^ i0;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    intent = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) intent).V();
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onDestroy();
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).cookieCleanerThread;
        ((api.android.os.HandlerThread) o0).quitSafely();
        return;
    }

    /** p0(Lcom/adguard/android/ui/viewmodel/browser/a;)V */
    public static void p0(Object self, Object configuration) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$a.class);
                    l0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$a) configuration).a();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).l0(l0);
                    block = 28; continue;
                case 2:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).a0();
                    block = 28; continue;
                case 4:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$i ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$i.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).j0(configuration);
                    block = 28; continue;
                case 6:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$j ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$j.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).k0(configuration);
                    block = 28; continue;
                case 8:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$h ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$h.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).m0(configuration);
                    block = 28; continue;
                case 10:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$k ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$k.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).n0(configuration);
                    block = 28; continue;
                case 12:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$l ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$l.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).r0(configuration);
                    block = 28; continue;
                case 14:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$e ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$e.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).f0(configuration);
                    block = 28; continue;
                case 16:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$f ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$f.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).u0(configuration);
                    block = 28; continue;
                case 18:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$m ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$m.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).s0(configuration);
                    block = 28; continue;
                case 20:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$c ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.android.app.Activity) self).finishAndRemoveTask();
                    block = 28; continue;
                case 22:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$b ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    configuration = bridge.Runtime.cast(configuration, api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$b.class);
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).Z(configuration);
                    block = 28; continue;
                case 24:
                    i0 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$n ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).t0();
                    block = 28; continue;
                case 26:
                    iA1 = (configuration instanceof api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$g ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).i0();
                case 28:
                    return;
            }
        }
    }

    /** q0(Landroidx/fragment/app/FragmentTransaction;)V */
    public static void q0(Object self, Object transaction) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    i2 = (o1 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.f2.TabFragment.class);
                    i3 = ((api.androidx.fragment.app.Fragment) o2).isHidden();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    o4 = ((api.f2.TabFragment) o2).getSessionId();
                    o3 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o3).n0(o4);
                    if (o3 != null) { block = 1; continue; }
                case 5:
                    o3 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o2 = ((api.f2.TabFragment) o2).getSessionId();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Removing closed hidden fragment for session ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(o2);
                    ((api.androidx.fragment.app.FragmentTransaction) transaction).remove(o1);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.m.f;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(i0);
                    o3 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getBus();
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = self;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.e(o1, o2, o3, o4, i5, o6);
                    o0 = api.t2.WebViewAvailabilityChecker.a;
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    i0 = ((api.t2.WebViewAvailabilityChecker) o0).a(o1, self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finishAndRemoveTask();
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).p0();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).T(o0);
                    i0 = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).v0(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i1 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
                    ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o1).$init();
                    o0 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o1).setThemeOverlay(i0);
                    o0 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).build();
                    api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(self, o0);
                case 5:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    o1 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
                    savedInstanceState = "<get-onBackPressedDispatcher>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, savedInstanceState);
                    o4 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$c.$allocate();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$c) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o2 = self;
                    api.androidx.activity.OnBackPressedDispatcherKt.addCallback$default(o1, o2, i3, o4, i5, o6);
                    iA1 = api.e.g.f;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    savedInstanceState = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    savedInstanceState = ((api.androidx.fragment.app.FragmentManager) savedInstanceState).getFragments();
                    iA1 = ((api.java.util.List) savedInstanceState).isEmpty();
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    savedInstanceState = null;
                    i1 = 2;
                    api.com.adguard.android.ui.activity.PrivateBrowserActivity.W(self, iA1, o0, i1, o0);
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).o0(savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) savedInstanceState).q0();
                    block = 9; continue;
                case 7:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    iA1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) savedInstanceState).o0();
                    if (iA1 <= 0) { block = 9; continue; }
                case 8:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) savedInstanceState).I0();
                case 9:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    savedInstanceState = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) savedInstanceState).getBrowserNavigationLiveData();
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$d.$allocate();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$d) o1).$init(self);
                    o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$i.$allocate();
                    ((api.com.adguard.android.ui.activity.PrivateBrowserActivity$i) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(self, o2);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).getVm();
                    i1 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, savedInstanceState, o0, i1, o0);
                    return;
            }
        }
    }

    /** r0(Lcom/adguard/android/ui/viewmodel/browser/a$l;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'remove tab for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getFragments();
                    o3 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    i4 = (o3 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    o5 = ((api.f2.TabFragment) o4).getSessionId();
                    o6 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$l) arg1).a();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 1; continue; }
                case 4:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o4 = ((api.f2.TabFragment) o4).getSessionId();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Removing fragment for session id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o4);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 1; continue;
                case 5:
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(arg1);
                    return;
            }
        }
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object intent) throws Throwable {
        ((api.T4.SymbioticActivity) self).$parent$s(intent);
        ((api.com.adguard.android.ui.activity.PrivateBrowserActivity) self).o0(intent);
        return;
    }

    /** s0(Lcom/adguard/android/ui/viewmodel/browser/a$m;)V */
    public static void s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'restore tab for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = (o4 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 11; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.f2.TabFragment.class);
                    o6 = ((api.f2.TabFragment) o5).getSessionId();
                    o7 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$m) arg1).a();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 != 0) { block = 10; continue; }
                case 7:
                    o5 = ((api.androidx.fragment.app.Fragment) o5).getArguments();
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o4 = "SESSION_ID";
                    o4 = ((api.android.os.BaseBundle) o5).getString(o4);
                case 9:
                    o5 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$m) arg1).a();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 10:
                    o4 = o3;
                case 11:
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$m) arg1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find fragment for session ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(arg1);
                    return;
                case 13:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o3 = "beginTransaction(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o3 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragments();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    o1 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    i5 = (o3 instanceof api.f2.BrowserHomeFragment ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Removing fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o3);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).remove(o3);
                    block = 14; continue;
                case 17:
                    i5 = ((api.androidx.fragment.app.Fragment) o3).isVisible();
                    if (i5 == 0) { block = 14; continue; }
                case 18:
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Hiding fragment ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o3);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o5).debug(o6);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).hide(o3);
                    block = 14; continue;
                case 19:
                    o1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o3 = ((api.f2.TabFragment) o4).getSessionId();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Showing fragment for session ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(o3);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).show(o4);
                    ((api.f2.TabFragment) o4).C1();
                    ((api.f2.TabFragment) o4).y1();
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).debug(arg1);
                    return;
            }
        }
    }

    /** u0(Lcom/adguard/android/ui/viewmodel/browser/a$f;)V */
    public static void u0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'show tab closed snack in opened tabs for configuration ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o1 = "getFragments(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = (o4 instanceof api.f2.TabFragment ? 1 : 0);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.f2.TabFragment.class);
                    o4 = ((api.f2.TabFragment) o4).getSessionId();
                    o5 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$f) arg1).a();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i3 = 0;
                    o3 = null;
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.f2.TabFragment.class);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    ((api.f2.TabFragment) o3).w1();
                case 11:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i4 = (o3 instanceof api.f2.OpenedTabsFragment ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 12; continue;
                case 15:
                    o0 = api.f7.q.n0(o1);
                    o0 = bridge.Runtime.cast(o0, api.f2.OpenedTabsFragment.class);
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    arg1 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o0 = "Cannot find OpenedTabsFragment to show snackbar";
                    ((api.C3.AsyncLoggerDecorator) arg1).warn(o0);
                    return;
                case 17:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserNavigationStrategy$f) arg1).a();
                    ((api.f2.OpenedTabsFragment) o0).N(o1);
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.y;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(arg1);
                    return;
            }
        }
    }

    /** v0(Lcom/adguard/android/storage/Theme;)I */
    public static int v0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.PrivateBrowserActivity$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.m.d;
                    block = 7; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$z();
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidVOrNewer();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0x1020002;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o1 = api.N1.o.$allocate();
                    ((api.N1.o) o1).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                    return;
            }
        }
    }
}
