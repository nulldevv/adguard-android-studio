package lowered.androidx.window.layout;

/** WindowMetricsCalculatorCompat.kt (androidx.window.layout.WindowMetricsCalculatorCompat) */
public final class WindowMetricsCalculatorCompat {
    /** Landroidx/window/layout/WindowMetricsCalculatorCompat; */
    public static Object INSTANCE;
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculatorCompat.$allocate();
        ((api.androidx.window.layout.WindowMetricsCalculatorCompat) o0).$init();
        api.androidx.window.layout.WindowMetricsCalculatorCompat.INSTANCE = o0;
        o0 = api.androidx.window.layout.WindowMetricsCalculatorCompat.class;
        o0 = ((api.java.lang.Class) o0).getSimpleName();
        o1 = "WindowMetricsCalculatorC\u2026at::class.java.simpleName";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCutoutForDisplay(Landroid/view/Display;)Landroid/view/DisplayCutout; */
    public static Object getCutoutForDisplay(Object self, Object display) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "android.view.DisplayInfo";
                        o1 = api.java.lang.Class.forName(o1);
                        o1 = ((api.java.lang.Class) o1).getConstructor(o0);
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o3 = ((api.java.lang.Object) display).$getClass();
                        o4 = "getDisplayInfo";
                        o5 = ((api.java.lang.Object) o1).$getClass();
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o5};
                        o3 = ((api.java.lang.Class) o3).getDeclaredMethod(o4, o5);
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i2);
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        ((api.java.lang.reflect.Method) o3).invoke(display, o4);
                        display = ((api.java.lang.Object) o1).$getClass();
                        o3 = "displayCutout";
                        display = ((api.java.lang.Class) display).getDeclaredField(o3);
                        ((api.java.lang.reflect.AccessibleObject) display).setAccessible(i2);
                        display = ((api.java.lang.reflect.Field) display).get(o1);
                        i1 = (display instanceof api.android.view.DisplayCutout ? 1 : 0);
                        if (i1 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        display = bridge.Runtime.cast(display, api.android.view.DisplayCutout.class);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o0 = display;
                    block = 16; continue;
                case 4:
                    display = caughtError;
                    block = 10; continue;
                case 5:
                    display = caughtError;
                    block = 11; continue;
                case 6:
                    display = caughtError;
                    block = 12; continue;
                case 7:
                    display = caughtError;
                    block = 13; continue;
                case 8:
                    display = caughtError;
                    block = 14; continue;
                case 9:
                    display = caughtError;
                    block = 15; continue;
                case 10:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                    block = 16; continue;
                case 11:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                    block = 16; continue;
                case 12:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                    block = 16; continue;
                case 13:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                    block = 16; continue;
                case 14:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                    block = 16; continue;
                case 15:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, display);
                case 16:
                    return o0;
            }
        }
    }

    /** getNavigationBarHeight(Landroid/content/Context;)I */
    public static int getNavigationBarHeight(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    context = ((api.android.content.Context) context).getResources();
                    o0 = "dimen";
                    o1 = "android";
                    o2 = "navigation_bar_height";
                    i0 = ((api.android.content.res.Resources) context).getIdentifier(o2, o0, o1);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.content.res.Resources) context).getDimensionPixelSize(i0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** getRectSizeFromDisplay(Landroid/app/Activity;Landroid/graphics/Rect;)V */
    public static void getRectSizeFromDisplay(Object self, Object activity, Object bounds) throws Throwable {
        activity = ((api.android.app.Activity) activity).getWindowManager();
        activity = ((api.android.view.WindowManager) activity).getDefaultDisplay();
        ((api.android.view.Display) activity).getRectSize(bounds);
        return;
    }

    /** computeCurrentWindowMetrics(Landroid/app/Activity;)Landroidx/window/layout/WindowMetrics; */
    public static Object computeCurrentWindowMetrics(Object self, Object activity) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.window.layout.ActivityCompatHelperApi30.INSTANCE;
                    activity = ((api.androidx.window.layout.ActivityCompatHelperApi30) o0).currentWindowBounds(activity);
                    block = 5; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    activity = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsQ(activity);
                    block = 5; continue;
                case 4:
                    activity = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsP(activity);
                case 5:
                    o0 = api.androidx.window.layout.WindowMetrics.$allocate();
                    ((api.androidx.window.layout.WindowMetrics) o0).$init$2(activity);
                    return o0;
            }
        }
    }

    /** computeMaximumWindowMetrics(Landroid/app/Activity;)Landroidx/window/layout/WindowMetrics; */
    public static Object computeMaximumWindowMetrics(Object self, Object activity) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.window.layout.ActivityCompatHelperApi30.INSTANCE;
                    activity = ((api.androidx.window.layout.ActivityCompatHelperApi30) o0).maximumWindowBounds(activity);
                    block = 3; continue;
                case 2:
                    activity = ((api.android.app.Activity) activity).getWindowManager();
                    activity = ((api.android.view.WindowManager) activity).getDefaultDisplay();
                    o0 = "display";
                    api.kotlin.jvm.internal.Intrinsics.e(activity, o0);
                    activity = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRealSizeForDisplay(activity);
                    o0 = api.android.graphics.Rect.$allocate();
                    i1 = ((api.android.graphics.Point) activity).x;
                    iA1 = ((api.android.graphics.Point) activity).y;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Rect) o0).$init(i2, i2, i1, iA1);
                    activity = o0;
                case 3:
                    o0 = api.androidx.window.layout.WindowMetrics.$allocate();
                    ((api.androidx.window.layout.WindowMetrics) o0).$init$2(activity);
                    return o0;
            }
        }
    }

    /** computeWindowBoundsIceCreamSandwich$window_release(Landroid/app/Activity;)Landroid/graphics/Rect; */
    public static Object computeWindowBoundsIceCreamSandwich(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    activity = ((api.android.app.Activity) activity).getWindowManager();
                    activity = ((api.android.view.WindowManager) activity).getDefaultDisplay();
                    o0 = "defaultDisplay";
                    api.kotlin.jvm.internal.Intrinsics.e(activity, o0);
                    o0 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRealSizeForDisplay(activity);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    i2 = ((api.android.graphics.Point) o0).x;
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.graphics.Point) o0).y;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.graphics.Rect) o1).right = i2;
                    ((api.android.graphics.Rect) o1).bottom = i0;
                    block = 5; continue;
                case 4:
                    ((api.android.view.Display) activity).getRectSize(o1);
                case 5:
                    return o1;
            }
        }
    }

    /** computeWindowBoundsN$window_release(Landroid/app/Activity;)Landroid/graphics/Rect; */
    public static Object computeWindowBoundsN(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = ((api.android.app.Activity) activity).getWindowManager();
                    o1 = ((api.android.view.WindowManager) o1).getDefaultDisplay();
                    ((api.android.view.Display) o1).getRectSize(o0);
                    o2 = api.androidx.window.layout.ActivityCompatHelperApi24.INSTANCE;
                    i2 = ((api.androidx.window.layout.ActivityCompatHelperApi24) o2).isInMultiWindowMode(activity);
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    o2 = "defaultDisplay";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRealSizeForDisplay(o1);
                    iA1 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getNavigationBarHeight(activity);
                    i2 = ((api.android.graphics.Rect) o0).bottom;
                    i3 = i2 + iA1;
                    i4 = ((api.android.graphics.Point) o1).y;
                    if (i3 != i4) { block = 3; continue; }
                case 2:
                    i2 = i2 + iA1;
                    ((api.android.graphics.Rect) o0).bottom = i2;
                    block = 5; continue;
                case 3:
                    i2 = ((api.android.graphics.Rect) o0).right;
                    i3 = i2 + iA1;
                    i1 = ((api.android.graphics.Point) o1).x;
                    if (i3 != i1) { block = 5; continue; }
                case 4:
                    i2 = i2 + iA1;
                    ((api.android.graphics.Rect) o0).right = i2;
                case 5:
                    return o0;
            }
        }
    }

    /** computeWindowBoundsP$window_release(Landroid/app/Activity;)Landroid/graphics/Rect; */
    public static Object computeWindowBoundsP(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = ((api.android.content.Context) activity).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                case 1:
                    try {
                        o2 = api.android.content.res.Configuration.class;
                        o3 = "windowConfiguration";
                        o2 = ((api.java.lang.Class) o2).getDeclaredField(o3);
                        i3 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i3);
                        o1 = ((api.java.lang.reflect.Field) o2).get(o1);
                        o2 = api.androidx.window.layout.ActivityCompatHelperApi24.INSTANCE;
                        i2 = ((api.androidx.window.layout.ActivityCompatHelperApi24) o2).isInMultiWindowMode(activity);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o3 = "null cannot be cast to non-null type android.graphics.Rect";
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 10; continue; }
                case 3:
                    try {
                        o2 = ((api.java.lang.Object) o1).$getClass();
                        o5 = "getBounds";
                        o2 = ((api.java.lang.Class) o2).getDeclaredMethod(o5, o4);
                        o1 = ((api.java.lang.reflect.Method) o2).invoke(o1, o4);
                        if (o1 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.android.graphics.Rect.class);
                        ((api.android.graphics.Rect) o0).set(o1);
                        block = 17; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o1 = api.java.lang.NullPointerException.$allocate();
                        ((api.java.lang.NullPointerException) o1).$init(o3);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.java.lang.Object) o1).$getClass();
                        o5 = "getAppBounds";
                        o2 = ((api.java.lang.Class) o2).getDeclaredMethod(o5, o4);
                        o1 = ((api.java.lang.reflect.Method) o2).invoke(o1, o4);
                        if (o1 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.android.graphics.Rect.class);
                        ((api.android.graphics.Rect) o0).set(o1);
                        block = 17; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o1 = api.java.lang.NullPointerException.$allocate();
                        ((api.java.lang.NullPointerException) o1).$init(o3);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    o2 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o2, o1);
                    ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRectSizeFromDisplay(activity, o0);
                    block = 17; continue;
                case 14:
                    o2 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o2, o1);
                    ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRectSizeFromDisplay(activity, o0);
                    block = 17; continue;
                case 15:
                    o2 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o2, o1);
                    ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRectSizeFromDisplay(activity, o0);
                    block = 17; continue;
                case 16:
                    o2 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o2, o1);
                    ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getRectSizeFromDisplay(activity, o0);
                case 17:
                    o1 = ((api.android.app.Activity) activity).getWindowManager();
                    o1 = ((api.android.view.WindowManager) o1).getDefaultDisplay();
                    o2 = api.android.graphics.Point.$allocate();
                    ((api.android.graphics.Point) o2).$init();
                    o3 = api.androidx.window.layout.DisplayCompatHelperApi17.INSTANCE;
                    o4 = "currentDisplay";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    ((api.androidx.window.layout.DisplayCompatHelperApi17) o3).getRealSize(o1, o2);
                    o3 = api.androidx.window.layout.ActivityCompatHelperApi24.INSTANCE;
                    i4 = ((api.androidx.window.layout.ActivityCompatHelperApi24) o3).isInMultiWindowMode(activity);
                    i5 = 0;
                    o5 = null;
                    if (i4 != 0) { block = 24; continue; }
                case 18:
                    i4 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getNavigationBarHeight(activity);
                    i6 = ((api.android.graphics.Rect) o0).bottom;
                    i7 = i6 + i4;
                    i8 = ((api.android.graphics.Point) o2).y;
                    if (i7 != i8) { block = 20; continue; }
                case 19:
                    i6 = i6 + i4;
                    ((api.android.graphics.Rect) o0).bottom = i6;
                    block = 24; continue;
                case 20:
                    i6 = ((api.android.graphics.Rect) o0).right;
                    i7 = i6 + i4;
                    i8 = ((api.android.graphics.Point) o2).x;
                    if (i7 != i8) { block = 22; continue; }
                case 21:
                    i6 = i6 + i4;
                    ((api.android.graphics.Rect) o0).right = i6;
                    block = 24; continue;
                case 22:
                    i6 = ((api.android.graphics.Rect) o0).left;
                    if (i6 != i4) { block = 24; continue; }
                case 23:
                    ((api.android.graphics.Rect) o0).left = i5;
                case 24:
                    i4 = ((api.android.graphics.Rect) o0).width();
                    i6 = ((api.android.graphics.Point) o2).x;
                    if (i4 < i6) { block = 26; continue; }
                case 25:
                    i4 = ((api.android.graphics.Rect) o0).height();
                    i6 = ((api.android.graphics.Point) o2).y;
                    if (i4 >= i6) { block = 36; continue; }
                case 26:
                    iA1 = ((api.androidx.window.layout.ActivityCompatHelperApi24) o3).isInMultiWindowMode(activity);
                    if (iA1 != 0) { block = 36; continue; }
                case 27:
                    activity = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).getCutoutForDisplay(o1);
                    if (activity == null) { block = 36; continue; }
                case 28:
                    i1 = ((api.android.graphics.Rect) o0).left;
                    o3 = api.androidx.window.layout.DisplayCompatHelperApi28.INSTANCE;
                    i4 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetLeft(activity);
                    if (i1 != i4) { block = 30; continue; }
                case 29:
                    ((api.android.graphics.Rect) o0).left = i5;
                case 30:
                    i1 = ((api.android.graphics.Point) o2).x;
                    i4 = ((api.android.graphics.Rect) o0).right;
                    i1 = i1 - i4;
                    i4 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetRight(activity);
                    if (i1 != i4) { block = 32; continue; }
                case 31:
                    i1 = ((api.android.graphics.Rect) o0).right;
                    i4 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetRight(activity);
                    i1 = i1 + i4;
                    ((api.android.graphics.Rect) o0).right = i1;
                case 32:
                    i1 = ((api.android.graphics.Rect) o0).top;
                    i4 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetTop(activity);
                    if (i1 != i4) { block = 34; continue; }
                case 33:
                    ((api.android.graphics.Rect) o0).top = i5;
                case 34:
                    i1 = ((api.android.graphics.Point) o2).y;
                    i2 = ((api.android.graphics.Rect) o0).bottom;
                    i1 = i1 - i2;
                    i2 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetBottom(activity);
                    if (i1 != i2) { block = 36; continue; }
                case 35:
                    i1 = ((api.android.graphics.Rect) o0).bottom;
                    iA1 = ((api.androidx.window.layout.DisplayCompatHelperApi28) o3).safeInsetBottom(activity);
                    i1 = i1 + iA1;
                    ((api.android.graphics.Rect) o0).bottom = i1;
                case 36:
                    return o0;
            }
        }
    }

    /** computeWindowBoundsQ$window_release(Landroid/app/Activity;)Landroid/graphics/Rect; */
    public static Object computeWindowBoundsQ(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.android.content.Context) activity).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                case 1:
                    try {
                        o1 = api.android.content.res.Configuration.class;
                        o2 = "windowConfiguration";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o0 = ((api.java.lang.reflect.Field) o1).get(o0);
                        o1 = ((api.java.lang.Object) o0).$getClass();
                        o2 = "getBounds";
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        o2 = api.android.graphics.Rect.$allocate();
                        o0 = ((api.java.lang.reflect.Method) o1).invoke(o0, o3);
                        if (o0 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                        ((api.android.graphics.Rect) o2).$init(o0);
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.lang.NullPointerException.$allocate();
                        o1 = "null cannot be cast to non-null type android.graphics.Rect";
                        ((api.java.lang.NullPointerException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, o0);
                    o2 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsP(activity);
                    block = 12; continue;
                case 9:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, o0);
                    o2 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsP(activity);
                    block = 12; continue;
                case 10:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, o0);
                    o2 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsP(activity);
                    block = 12; continue;
                case 11:
                    o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, o0);
                    o2 = ((api.androidx.window.layout.WindowMetricsCalculatorCompat) self).computeWindowBoundsP(activity);
                case 12:
                    return o2;
            }
        }
    }

    /** getRealSizeForDisplay$window_release(Landroid/view/Display;)Landroid/graphics/Point; */
    public static Object getRealSizeForDisplay(Object self, Object display) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "display";
        api.kotlin.jvm.internal.Intrinsics.f(display, o0);
        o0 = api.android.graphics.Point.$allocate();
        ((api.android.graphics.Point) o0).$init();
        o1 = api.androidx.window.layout.DisplayCompatHelperApi17.INSTANCE;
        ((api.androidx.window.layout.DisplayCompatHelperApi17) o1).getRealSize(display, o0);
        return o0;
    }
}
