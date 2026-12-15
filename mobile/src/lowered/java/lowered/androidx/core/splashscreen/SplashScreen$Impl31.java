package lowered.androidx.core.splashscreen;

/** SplashScreen.kt (androidx.core.splashscreen.SplashScreen$Impl31) */
public final class SplashScreen$Impl31 {
    /** Landroid/view/ViewGroup$OnHierarchyChangeListener; */
    public Object hierarchyListener;
    public boolean mDecorFitWindowInsets;
    /** Landroid/view/ViewTreeObserver$OnPreDrawListener; */
    public Object preDrawListener;

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object activity) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).$init(activity);
        i0 = 1;
        ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).mDecorFitWindowInsets = i0;
        o0 = api.androidx.core.splashscreen.SplashScreen$Impl31$hierarchyListener$1.$allocate();
        ((api.androidx.core.splashscreen.SplashScreen$Impl31$hierarchyListener$1) o0).$init(self, activity);
        ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).hierarchyListener = o0;
        return;
    }

    /** applyAppSystemUiTheme()V */
    public static void applyAppSystemUiTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    o2 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
                    o2 = ((api.android.app.Activity) o2).getWindow();
                    i3 = 0x1010451;
                    i4 = 1;
                    i3 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    i3 = ((api.android.util.TypedValue) o0).data;
                    ((api.android.view.Window) o2).setStatusBarColor(i3);
                case 2:
                    i3 = 0x1010452;
                    i3 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.android.util.TypedValue) o0).data;
                    ((api.android.view.Window) o2).setNavigationBarColor(i3);
                case 4:
                    i3 = 0x1010450;
                    i3 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    i3 = ((api.android.util.TypedValue) o0).data;
                    i5 = -2147483648;
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.Window) o2).addFlags(i5);
                    block = 8; continue;
                case 7:
                    ((api.android.view.Window) o2).clearFlags(i5);
                case 8:
                    i3 = 0x1010605;
                    i3 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    i5 = 0;
                    o5 = null;
                    if (i3 == 0) { block = 13; continue; }
                case 9:
                    i3 = ((api.android.util.TypedValue) o0).data;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = i4;
                    block = 12; continue;
                case 11:
                    i3 = i5;
                case 12:
                    api.androidx.activity.i.a(o2, i3);
                case 13:
                    i3 = 0x1010604;
                    i3 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    i3 = ((api.android.util.TypedValue) o0).data;
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i4 = i5;
                case 17:
                    api.androidx.activity.h.a(o2, i4);
                case 18:
                    o3 = ((api.android.view.Window) o2).getDecorView();
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    o4 = "theme";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    api.androidx.core.splashscreen.ThemeUtils$Api31.applyThemesSystemBarAppearance(o1, o3, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.ViewGroup) o3).setOnHierarchyChangeListener(o0);
                    i0 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).mDecorFitWindowInsets;
                    api.androidx.core.splashscreen.e.a(o2, i0);
                    return;
            }
        }
    }

    /** c(Landroidx/core/splashscreen/SplashScreen$Impl31;Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;Landroid/window/SplashScreenView;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.core.splashscreen.SplashScreen$Impl31.setOnExitAnimationListener$lambda$u002d0(arg1, arg2, arg3);
        return;
    }

    /** setOnExitAnimationListener$lambda-0(Landroidx/core/splashscreen/SplashScreen$Impl31;Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;Landroid/window/SplashScreenView;)V */
    public static void setOnExitAnimationListener$lambda$u002d0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$exitAnimationListener";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "splashScreenView";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.androidx.core.splashscreen.SplashScreen$Impl31) arg1).applyAppSystemUiTheme();
        o0 = api.androidx.core.splashscreen.SplashScreenViewProvider.$allocate();
        arg1 = ((api.androidx.core.splashscreen.SplashScreen$Impl) arg1).getActivity();
        ((api.androidx.core.splashscreen.SplashScreenViewProvider) o0).$init(arg3, arg1);
        ((api.androidx.core.splashscreen.SplashScreen$OnExitAnimationListener) arg2).onSplashScreenExit(o0);
        return;
    }

    /** computeDecorFitsWindow(Landroid/window/SplashScreenView;)Z */
    public static int computeDecorFitsWindow(Object self, Object child) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = api.androidx.core.splashscreen.h.a();
                    o0 = api.androidx.core.splashscreen.f.a(o0);
                    o1 = "Builder().build()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.android.graphics.Rect.$allocate();
                    i2 = -2147483648;
                    i3 = 0x7fffffff;
                    ((api.android.graphics.Rect) o1).$init(i2, i2, i3, i3);
                    child = api.androidx.core.splashscreen.g.a(child);
                    child = ((api.android.view.View) child).computeSystemWindowInsets(o0, o1);
                    if (o0 != child) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) o1).isEmpty();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    child = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** getHierarchyListener()Landroid/view/ViewGroup$OnHierarchyChangeListener; */
    public static Object getHierarchyListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).hierarchyListener;
        return o0;
    }

    /** getMDecorFitWindowInsets()Z */
    public static int getMDecorFitWindowInsets(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).mDecorFitWindowInsets;
        return i0;
    }

    /** getPreDrawListener()Landroid/view/ViewTreeObserver$OnPreDrawListener; */
    public static Object getPreDrawListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).preDrawListener;
        return o0;
    }

    /** install()V */
    public static void install(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
        o0 = ((api.android.content.Context) o0).getTheme();
        o1 = "activity.theme";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.android.util.TypedValue.$allocate();
        ((api.android.util.TypedValue) o1).$init();
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).setPostSplashScreenTheme(o0, o1);
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
        o0 = ((api.android.app.Activity) o0).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).hierarchyListener;
        ((api.android.view.ViewGroup) o0).setOnHierarchyChangeListener(o1);
        return;
    }

    /** setKeepOnScreenCondition(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V */
    public static void setKeepOnScreenCondition(Object self, Object keepOnScreenCondition) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "keepOnScreenCondition";
                    api.kotlin.jvm.internal.Intrinsics.g(keepOnScreenCondition, o0);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).setSplashScreenWaitPredicate(keepOnScreenCondition);
                    keepOnScreenCondition = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
                    i0 = 0x1020002;
                    keepOnScreenCondition = ((api.android.app.Activity) keepOnScreenCondition).findViewById(i0);
                    o0 = ((api.android.view.View) keepOnScreenCondition).getViewTreeObserver();
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).preDrawListener;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.ViewTreeObserver) o0).isAlive();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).preDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).removeOnPreDrawListener(o1);
                case 3:
                    o1 = api.androidx.core.splashscreen.SplashScreen$Impl31$setKeepOnScreenCondition$1.$allocate();
                    ((api.androidx.core.splashscreen.SplashScreen$Impl31$setKeepOnScreenCondition$1) o1).$init(self, keepOnScreenCondition);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).preDrawListener = o1;
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                    return;
            }
        }
    }

    /** setMDecorFitWindowInsets(Z)V */
    public static void setMDecorFitWindowInsets(Object self, int arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).mDecorFitWindowInsets = arg1;
        return;
    }

    /** setOnExitAnimationListener(Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V */
    public static void setOnExitAnimationListener(Object self, Object exitAnimationListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "exitAnimationListener";
        api.kotlin.jvm.internal.Intrinsics.g(exitAnimationListener, o0);
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).getActivity();
        o0 = api.androidx.core.splashscreen.c.a(o0);
        o1 = api.androidx.core.splashscreen.i.$allocate();
        ((api.androidx.core.splashscreen.i) o1).$init(self, exitAnimationListener);
        api.androidx.core.splashscreen.d.a(o0, o1);
        return;
    }

    /** setPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V */
    public static void setPreDrawListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl31) self).preDrawListener = arg1;
        return;
    }
}
