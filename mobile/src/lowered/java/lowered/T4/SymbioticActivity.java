package lowered.T4;

/** SymbioticActivity.kt (T4.d) */
public final class SymbioticActivity {
    /** Le7/g; */
    public Object symbioteCommander;
    /** Le7/g; */
    public Object bus;
    /** LT4/f; */
    public Object symbioticConfiguration;
    public boolean shouldConfigureEdgeToEdge;
    /** LT4/d$a; */
    public Object edgeToEdgeParams;
    public boolean useCustomWindowInsets;
    public boolean loaded;
    /** Lm3/b; */
    public Object shouldCloseSplashScreenHolder;
    /** Le7/g; */
    public Object splashPreDrawListener;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.T4.d$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T4.d$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.T4.SymbioticActivity) self).symbioteCommander = o0;
        o0 = api.T4.d$e.$allocate();
        ((api.T4.d$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.T4.SymbioticActivity) self).bus = o0;
        i0 = 1;
        ((api.T4.SymbioticActivity) self).shouldConfigureEdgeToEdge = i0;
        o0 = api.T4.SymbioticActivity$a.$allocate();
        i8 = 63;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = o0;
        ((api.T4.SymbioticActivity$a) o1).$init(i2, i3, i4, i5, i6, i7, i8, o9);
        ((api.T4.SymbioticActivity) self).edgeToEdgeParams = o0;
        o0 = api.m3.AtomicHolder.$allocate();
        o1 = api.java.lang.Boolean.FALSE;
        ((api.m3.AtomicHolder) o0).$init(o1);
        ((api.T4.SymbioticActivity) self).shouldCloseSplashScreenHolder = o0;
        o0 = api.T4.SymbioticActivity$f.$allocate();
        ((api.T4.SymbioticActivity$f) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.T4.SymbioticActivity) self).splashPreDrawListener = o0;
        return;
    }

    /** A(Lkotlin/jvm/internal/D;LT4/d;Lkotlin/jvm/internal/G;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object A(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$isImeAnimating";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$systemInsetsCache";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "windowInsets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    iA0 = ((api.kotlin.jvm.internal.Ref$D) arg1).e;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return arg5;
                case 2:
                    iA0 = ((api.T4.SymbioticActivity) arg2).useCustomWindowInsets;
                    i0 = 0;
                    o0 = null;
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg4).setPadding(i0, i0, i0, i0);
                    return arg5;
                case 4:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    o1 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    i1 = ((api.T4.SymbioticActivity$a) o1).getIncludeDisplayCutout();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.displayCutout();
                    iA0 = iA0 | i1;
                case 6:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getInsets(iA0);
                    o1 = "getInsets(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    ((api.kotlin.jvm.internal.Ref$G) arg3).e = arg1;
                    arg1 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    iA0 = ((api.T4.SymbioticActivity$a) arg1).getIncludeIme();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getInsets(iA0);
                    block = 9; continue;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                case 9:
                    o1 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    i1 = ((api.T4.SymbioticActivity$a) o1).getApplyLeft();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.kotlin.jvm.internal.Ref$G) arg3).e;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.graphics.Insets.class);
                    i1 = ((api.androidx.core.graphics.Insets) o1).left;
                    block = 12; continue;
                case 11:
                    i1 = i0;
                case 12:
                    o2 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    i2 = ((api.T4.SymbioticActivity$a) o2).getApplyTop();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.kotlin.jvm.internal.Ref$G) arg3).e;
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.graphics.Insets.class);
                    i2 = ((api.androidx.core.graphics.Insets) o2).top;
                    block = 15; continue;
                case 14:
                    i2 = i0;
                case 15:
                    o3 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    i3 = ((api.T4.SymbioticActivity$a) o3).getApplyRight();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.kotlin.jvm.internal.Ref$G) arg3).e;
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.graphics.Insets.class);
                    i3 = ((api.androidx.core.graphics.Insets) o3).right;
                    block = 18; continue;
                case 17:
                    i3 = i0;
                case 18:
                    arg2 = ((api.T4.SymbioticActivity) arg2).getEdgeToEdgeParams();
                    iA1 = ((api.T4.SymbioticActivity$a) arg2).getApplyBottom();
                    if (iA1 == 0) { block = 22; continue; }
                case 19:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg3).e;
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.core.graphics.Insets.class);
                    iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    i0 = ((api.androidx.core.graphics.Insets) arg1).bottom;
                case 21:
                    i0 = api.java.lang.Math.max(iA1, i0);
                case 22:
                    ((api.android.view.View) arg4).setPadding(i1, i2, i3, i0);
                    return arg5;
            }
        }
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.SymbioticActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** E()Lg5/s; */
    public static Object getSplashPreDrawListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.SymbioticActivity) self).splashPreDrawListener;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g5.SplashPreDrawListener.class);
        return o0;
    }

    /** q(Lkotlin/jvm/internal/D;LT4/d;Lkotlin/jvm/internal/G;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.T4.SymbioticActivity.A(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** x(LT4/d;)Lm3/e; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.T4.SymbioticActivity) arg1).getBus();
        return arg1;
    }

    /** y(LT4/d;)Lm3/b; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.T4.SymbioticActivity) arg1).shouldCloseSplashScreenHolder;
        return arg1;
    }

    /** C()LT4/d$a; */
    public static Object getEdgeToEdgeParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.SymbioticActivity) self).edgeToEdgeParams;
        return o0;
    }

    /** D()Z */
    public static int getShouldConfigureEdgeToEdge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.T4.SymbioticActivity) self).shouldConfigureEdgeToEdge;
        return i0;
    }

    /** F()LT4/b; */
    public static Object getSymbioteCommander(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.SymbioticActivity) self).symbioteCommander;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T4.SymbioteCommander.class);
        return o0;
    }

    /** G()LT4/f; */
    public static Object getSymbioticConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T4.SymbioticActivity) self).symbioticConfiguration;
        return o0;
    }

    /** H(Z)V */
    public static void setUseCustomWindowInsets(Object self, int arg1) throws Throwable {
        ((api.T4.SymbioticActivity) self).useCustomWindowInsets = arg1;
        return;
    }

    /** attachBaseContext(Landroid/content/Context;)V */
    public static void attachBaseContext(Object self, Object newBase) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioticConfiguration();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    ((api.T4.SymbioteCommander) o1).j(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (newBase == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    newBase = ((api.T4.SymbioteCommander) o1).a(self, newBase);
                    if (newBase != null) { block = 6; continue; }
                case 4:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 5:
                    newBase = o0;
                case 6:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$attachBaseContext(newBase);
                    o1 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    o1 = ((api.T4.SymbioteCommander) o1).d(self);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = (o3 instanceof api.T4.Symbiote$a$a ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 10:
                    o1 = api.f7.q.n0(o2);
                    o1 = bridge.Runtime.cast(o1, api.T4.Symbiote$a$a.class);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    newBase = ((api.T4.Symbiote$a$a) o1).getPayload();
                    ((api.t7.Functions$a) newBase).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 12:
                    if (newBase == null) { block = 15; continue; }
                case 13:
                    newBase = ((api.android.content.Context) newBase).getResources();
                    if (newBase == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.android.content.res.Resources) newBase).getConfiguration();
                case 15:
                    ((api.android.view.ContextThemeWrapper) self).applyOverrideConfiguration(o0);
                    iA1 = 1;
                    ((api.T4.SymbioticActivity) self).loaded = iA1;
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    ((api.androidx.core.splashscreen.SplashScreen$Companion) o1).installSplashScreen(self);
                case 3:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(savedInstanceState);
                    iA1 = api.i3.i.k;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(iA1);
                    iA1 = api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.a(self);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.i3.g.b0;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    block = 8; continue;
                case 5:
                    iA1 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    savedInstanceState = ((api.T4.SymbioticActivity) self).getSplashPreDrawListener();
                    ((api.g5.SplashPreDrawListener) savedInstanceState).c();
                    block = 8; continue;
                case 7:
                    iA1 = api.i3.g.a;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                case 8:
                    savedInstanceState = api.C5.WeakHolder.$allocate();
                    ((api.C5.WeakHolder) savedInstanceState).$init(self);
                    o0 = api.v3.d.a;
                    o1 = api.m3.Threading.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.v3.d) o0).f(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.T4.SymbioticActivity$c.$allocate();
                    ((api.T4.SymbioticActivity$c) o1).$init(self, savedInstanceState);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
                case 9:
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    o0 = ((api.T4.SymbioteCommander) o0).f(self, savedInstanceState);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.T4.Symbiote$c$a ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 10; continue;
                case 13:
                    o0 = api.f7.q.n0(o1);
                    o0 = bridge.Runtime.cast(o0, api.T4.Symbiote$c$a.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    savedInstanceState = ((api.T4.Symbiote$c$a) o0).getPayload();
                    ((api.t7.Functions$a) savedInstanceState).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 15:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(savedInstanceState);
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    o0 = ((api.T4.SymbioteCommander) o0).e(self, savedInstanceState);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.T4.Symbiote$b$a ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 16; continue;
                case 19:
                    o0 = api.f7.q.n0(o1);
                    o0 = bridge.Runtime.cast(o0, api.T4.Symbiote$b$a.class);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    savedInstanceState = ((api.T4.Symbiote$b$a) o0).getPayload();
                    ((api.t7.Functions$a) savedInstanceState).invoke();
                    ((api.android.app.Activity) self).finish();
                    return;
                case 21:
                    ((api.T4.SymbioticActivity) self).r(savedInstanceState);
                    return;
            }
        }
    }

    /** onNewIntent(Landroid/content/Intent;)V */
    public static void onNewIntent(Object self, Object intent) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.ComponentActivity) self).$parent$onNewIntent(intent);
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.SymbioticActivity) self).s(intent);
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    ((api.T4.SymbioteCommander) o0).b(self, intent);
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onPause();
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.SymbioticActivity) self).t();
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    ((api.T4.SymbioteCommander) o0).c(self);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void onRestoreInstanceState(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.Intrinsics.g(savedInstanceState, o0);
                    ((api.android.app.Activity) self).$parent$onRestoreInstanceState(savedInstanceState);
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.SymbioticActivity) self).u(savedInstanceState);
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onResume();
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o2 = "NEED_POST_KIT_RECREATE_PHASE3_KEY";
                    i0 = ((api.android.content.Intent) o0).getBooleanExtra(o2, i1);
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.T4.SymbioticActivity) self).getBus();
                    o1 = api.com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d.a;
                    o3 = api.com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.m3.Bus$e) o0).a(o3, o1);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.android.content.Intent) o0).removeExtra(o2);
                case 5:
                    ((api.T4.SymbioticActivity) self).v();
                    o0 = ((api.T4.SymbioticActivity) self).getSymbioteCommander();
                    ((api.T4.SymbioteCommander) o0).g(self);
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        return;
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object intent) throws Throwable {
        return;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int layoutResID) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$setContentView(layoutResID);
                    i0 = ((api.T4.SymbioticActivity) self).loaded;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.T4.SymbioticActivity) self).w(layoutResID);
                    ((api.T4.SymbioticActivity) self).z();
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        return;
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        o0 = "savedInstanceState";
        api.kotlin.jvm.internal.Intrinsics.g(savedInstanceState, o0);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        return;
    }

    /** w(I)V */
    public static void w(Object self, int layoutResID) throws Throwable {
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T4.SymbioticActivity) self).getShouldConfigureEdgeToEdge();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidVOrNewer();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 0x1020002;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o1).$init();
                    o2 = api.androidx.core.graphics.Insets.NONE;
                    o3 = "NONE";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.kotlin.jvm.internal.Ref$G) o1).e = o2;
                    o2 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o2).$init();
                    o3 = api.T4.c.$allocate();
                    ((api.T4.c) o3).$init(o2, self, o1);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o3);
                    o3 = ((api.T4.SymbioticActivity) self).getEdgeToEdgeParams();
                    i3 = ((api.T4.SymbioticActivity$a) o3).getIncludeIme();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.T4.SymbioticActivity$b.$allocate();
                    ((api.T4.SymbioticActivity$b) o3).$init(o2, o0, self, o1);
                    api.androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(o0, o3);
                case 8:
                    return;
            }
        }
    }
}
