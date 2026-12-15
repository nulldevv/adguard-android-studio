package lowered.androidx.core.splashscreen;

/** SplashScreen.kt (androidx.core.splashscreen.SplashScreen$Impl) */
public final class SplashScreen$Impl {
    /** Landroid/app/Activity; */
    public Object activity;
    /** Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener; */
    public Object animationListener;
    /** Ljava/lang/Integer; */
    public Object backgroundColor;
    /** Ljava/lang/Integer; */
    public Object backgroundResId;
    public int finalThemeId;
    public boolean hasBackground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;
    /** Landroidx/core/splashscreen/SplashScreenViewProvider; */
    public Object mSplashScreenViewProvider;
    /** Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition; */
    public Object splashScreenWaitPredicate;

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity = activity;
        activity = api.androidx.core.splashscreen.a.$allocate();
        ((api.androidx.core.splashscreen.a) activity).$init();
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).splashScreenWaitPredicate = activity;
        return;
    }

    /** a()Z */
    public static int a() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.splashscreen.SplashScreen$Impl.splashScreenWaitPredicate$lambda$u002d0();
        return i0;
    }

    /** access$getMSplashScreenViewProvider$p(Landroidx/core/splashscreen/SplashScreen$Impl;)Landroidx/core/splashscreen/SplashScreenViewProvider; */
    public static Object access$getMSplashScreenViewProvider$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.splashscreen.SplashScreen$Impl) arg1).mSplashScreenViewProvider;
        return arg1;
    }

    /** access$setMSplashScreenViewProvider$p(Landroidx/core/splashscreen/SplashScreen$Impl;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void access$setMSplashScreenViewProvider$p(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) arg1).mSplashScreenViewProvider = arg2;
        return;
    }

    /** b(Landroidx/core/splashscreen/SplashScreenViewProvider;Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.splashscreen.SplashScreen$Impl.dispatchOnExitAnimation$lambda$u002d3(arg1, arg2);
        return;
    }

    /** dispatchOnExitAnimation$lambda-3(Landroidx/core/splashscreen/SplashScreenViewProvider;Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V */
    public static void dispatchOnExitAnimation$lambda$u002d3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$splashScreenViewProvider";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$finalListener";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) arg1).getView();
        ((api.android.view.View) o0).bringToFront();
        ((api.androidx.core.splashscreen.SplashScreen$OnExitAnimationListener) arg2).onSplashScreenExit(arg1);
        return;
    }

    /** displaySplashScreenIcon(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V */
    public static void displaySplashScreenIcon(Object self, Object splashScreenView, Object icon) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.splashscreen.R$id.splashscreen_icon_view;
                    splashScreenView = ((api.android.view.View) splashScreenView).findViewById(i0);
                    splashScreenView = bridge.Runtime.cast(splashScreenView, api.android.widget.ImageView.class);
                    i0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).hasBackground;
                    i1 = 0x3f2aaaab;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) splashScreenView).getContext();
                    i2 = api.androidx.core.splashscreen.R$drawable.icon_background;
                    o0 = ((api.android.content.Context) o0).getDrawable(i2);
                    o2 = ((api.android.view.View) splashScreenView).getResources();
                    i3 = api.androidx.core.splashscreen.R$dimen.splashscreen_icon_size_with_background;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Resources) o2).getDimension(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.androidx.core.splashscreen.MaskedDrawable.$allocate();
                    ((api.androidx.core.splashscreen.MaskedDrawable) o1).$init(o0, Float.intBitsToFloat(i2));
                    ((api.android.view.View) splashScreenView).setBackground(o1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.android.view.View) splashScreenView).getResources();
                    i2 = api.androidx.core.splashscreen.R$dimen.splashscreen_icon_size_no_background;
                    i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(i2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                case 4:
                    o0 = api.androidx.core.splashscreen.MaskedDrawable.$allocate();
                    ((api.androidx.core.splashscreen.MaskedDrawable) o0).$init(icon, Float.intBitsToFloat(i2));
                    ((api.android.widget.ImageView) splashScreenView).setImageDrawable(o0);
                    return;
            }
        }
    }

    /** splashScreenWaitPredicate$lambda-0()Z */
    public static int splashScreenWaitPredicate$lambda$u002d0() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** dispatchOnExitAnimation(Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void dispatchOnExitAnimation(Object self, Object splashScreenViewProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "splashScreenViewProvider";
                    api.kotlin.jvm.internal.Intrinsics.f(splashScreenViewProvider, o0);
                    o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).animationListener;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).animationListener = o1;
                    o1 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) splashScreenViewProvider).getView();
                    o2 = api.androidx.core.splashscreen.b.$allocate();
                    ((api.androidx.core.splashscreen.b) o2).$init(splashScreenViewProvider, o0);
                    ((api.android.view.View) o1).postOnAnimation(o2);
                    return;
            }
        }
    }

    /** getActivity()Landroid/app/Activity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
        return o0;
    }

    /** getBackgroundColor()Ljava/lang/Integer; */
    public static Object getBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundColor;
        return o0;
    }

    /** getBackgroundResId()Ljava/lang/Integer; */
    public static Object getBackgroundResId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundResId;
        return o0;
    }

    /** getFinalThemeId()I */
    public static int getFinalThemeId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).finalThemeId;
        return i0;
    }

    /** getHasBackground()Z */
    public static int getHasBackground(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).hasBackground;
        return i0;
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).icon;
        return o0;
    }

    /** getSplashScreenWaitPredicate()Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition; */
    public static Object getSplashScreenWaitPredicate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).splashScreenWaitPredicate;
        return o0;
    }

    /** install()V */
    public static void install(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.androidx.core.splashscreen.R$attr.windowSplashScreenBackground;
                    i3 = 1;
                    i2 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.android.util.TypedValue) o0).resourceId;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundResId = o2;
                    i2 = ((api.android.util.TypedValue) o0).data;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundColor = o2;
                case 2:
                    i2 = api.androidx.core.splashscreen.R$attr.windowSplashScreenAnimatedIcon;
                    i2 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.util.TypedValue) o0).resourceId;
                    o2 = ((api.android.content.res.Resources$Theme) o1).getDrawable(i2);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).icon = o2;
                case 4:
                    i2 = api.androidx.core.splashscreen.R$attr.splashScreenIconSize;
                    i2 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    i2 = ((api.android.util.TypedValue) o0).resourceId;
                    i4 = api.androidx.core.splashscreen.R$dimen.splashscreen_icon_size_with_background;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i3 = 0;
                    o3 = null;
                case 8:
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).hasBackground = i3;
                case 9:
                    o2 = "currentTheme";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).setPostSplashScreenTheme(o1, o0);
                    return;
            }
        }
    }

    /** setBackgroundColor(Ljava/lang/Integer;)V */
    public static void setBackgroundColor(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundColor = arg1;
        return;
    }

    /** setBackgroundResId(Ljava/lang/Integer;)V */
    public static void setBackgroundResId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundResId = arg1;
        return;
    }

    /** setFinalThemeId(I)V */
    public static void setFinalThemeId(Object self, int arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).finalThemeId = arg1;
        return;
    }

    /** setHasBackground(Z)V */
    public static void setHasBackground(Object self, int arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).hasBackground = arg1;
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).icon = arg1;
        return;
    }

    /** setKeepOnScreenCondition(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V */
    public static void setKeepOnScreenCondition(Object self, Object keepOnScreenCondition) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "keepOnScreenCondition";
        api.kotlin.jvm.internal.Intrinsics.f(keepOnScreenCondition, o0);
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).splashScreenWaitPredicate = keepOnScreenCondition;
        keepOnScreenCondition = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
        i0 = 0x1020002;
        keepOnScreenCondition = ((api.android.app.Activity) keepOnScreenCondition).findViewById(i0);
        o0 = ((api.android.view.View) keepOnScreenCondition).getViewTreeObserver();
        o1 = api.androidx.core.splashscreen.SplashScreen$Impl$setKeepOnScreenCondition$1.$allocate();
        ((api.androidx.core.splashscreen.SplashScreen$Impl$setKeepOnScreenCondition$1) o1).$init(self, keepOnScreenCondition);
        ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
        return;
    }

    /** setOnExitAnimationListener(Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V */
    public static void setOnExitAnimationListener(Object self, Object exitAnimationListener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "exitAnimationListener";
                    api.kotlin.jvm.internal.Intrinsics.f(exitAnimationListener, o0);
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).animationListener = exitAnimationListener;
                    exitAnimationListener = api.androidx.core.splashscreen.SplashScreenViewProvider.$allocate();
                    o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
                    ((api.androidx.core.splashscreen.SplashScreenViewProvider) exitAnimationListener).$init(o0);
                    o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundResId;
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).backgroundColor;
                    o2 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) exitAnimationListener).getView();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.java.lang.Integer) o0).intValue();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((api.android.view.View) o2).setBackgroundResource(i0);
                    block = 6; continue;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.view.View) o2).setBackgroundColor(i0);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o0 = ((api.android.view.View) o0).getBackground();
                    ((api.android.view.View) o2).setBackground(o0);
                case 6:
                    o0 = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).icon;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).displaySplashScreenIcon(o2, o0);
                case 8:
                    o0 = api.androidx.core.splashscreen.SplashScreen$Impl$setOnExitAnimationListener$2.$allocate();
                    ((api.androidx.core.splashscreen.SplashScreen$Impl$setOnExitAnimationListener$2) o0).$init(self, exitAnimationListener);
                    ((api.android.view.View) o2).addOnLayoutChangeListener(o0);
                    return;
            }
        }
    }

    /** setPostSplashScreenTheme(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V */
    public static void setPostSplashScreenTheme(Object self, Object currentTheme, Object typedValue) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "currentTheme";
                    api.kotlin.jvm.internal.Intrinsics.f(currentTheme, o0);
                    o0 = "typedValue";
                    api.kotlin.jvm.internal.Intrinsics.f(typedValue, o0);
                    i0 = api.androidx.core.splashscreen.R$attr.postSplashScreenTheme;
                    i1 = 1;
                    iA1 = ((api.android.content.res.Resources$Theme) currentTheme).resolveAttribute(i0, typedValue, i1);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.util.TypedValue) typedValue).resourceId;
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) self).finalThemeId = iA1;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    typedValue = ((api.androidx.core.splashscreen.SplashScreen$Impl) self).activity;
                    ((api.android.app.Activity) typedValue).setTheme(iA1);
                case 3:
                    return;
            }
        }
    }

    /** setSplashScreenWaitPredicate(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V */
    public static void setSplashScreenWaitPredicate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.core.splashscreen.SplashScreen$Impl) self).splashScreenWaitPredicate = arg1;
        return;
    }
}
