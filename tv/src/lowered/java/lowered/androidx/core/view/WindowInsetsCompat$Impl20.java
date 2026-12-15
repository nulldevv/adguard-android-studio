package lowered.androidx.core.view;

/** WindowInsetsCompat.java (androidx.core.view.WindowInsetsCompat$Impl20) */
public final class WindowInsetsCompat$Impl20 {
    /** Ljava/lang/Class; */
    public static Object sAttachInfoClass;
    /** Ljava/lang/reflect/Field; */
    public static Object sAttachInfoField;
    /** Ljava/lang/reflect/Method; */
    public static Object sGetViewRootImplMethod;
    /** Ljava/lang/reflect/Field; */
    public static Object sVisibleInsetsField;
    public static boolean sVisibleRectReflectionFetched;
    /** [Landroidx/core/graphics/Insets; */
    public Object[] mOverriddenInsets;
    /** Landroid/view/WindowInsets; */
    public Object mPlatformInsets;
    /** Landroidx/core/graphics/Insets; */
    public Object mRootViewVisibleInsets;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mRootWindowInsets;
    /** Landroidx/core/graphics/Insets; */
    public Object mSystemWindowInsets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;Landroid/view/WindowInsets;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mSystemWindowInsets = arg1;
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets = arg2;
        return;
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat$Impl20;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.view.WindowInsets.$allocate();
        arg2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) arg2).mPlatformInsets;
        ((api.android.view.WindowInsets) o0).$init(arg2);
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).$init$2(arg1, o0);
        return;
    }

    /** getInsets(IZ)Landroidx/core/graphics/Insets; */
    public static Object getInsets(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.Insets.NONE;
                    i1 = 1;
                case 1:
                    i2 = 256;
                    if (i1 > i2) { block = 6; continue; }
                case 2:
                    i2 = arg1 & i1;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getInsetsForType(i1, arg2);
                    o0 = api.androidx.core.graphics.Insets.max(o0, o2);
                case 5:
                    i1 = i1 << 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** getRootStableInsets()Landroidx/core/graphics/Insets; */
    public static Object getRootStableInsets(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootWindowInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getStableInsets();
                    return o0;
                case 2:
                    o0 = api.androidx.core.graphics.Insets.NONE;
                    return o0;
            }
        }
    }

    /** getVisibleInsets(Landroid/view/View;)Landroidx/core/graphics/Insets; */
    public static Object getVisibleInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "WindowInsetsCompat";
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 30;
                    if (i1 >= i2) { block = 15; continue; }
                case 1:
                    i1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleRectReflectionFetched;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    api.androidx.core.view.WindowInsetsCompat$Impl20.loadReflectionField();
                case 3:
                    o1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sGetViewRootImplMethod;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 14; continue; }
                case 4:
                    o3 = api.androidx.core.view.WindowInsetsCompat$Impl20.sAttachInfoClass;
                    if (o3 == null) { block = 14; continue; }
                case 5:
                    o3 = api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleInsetsField;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                        if (arg1 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden";
                        o1 = api.java.lang.NullPointerException.$allocate();
                        ((api.java.lang.NullPointerException) o1).$init();
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o0, arg1, o1);
                        return o2;
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sAttachInfoField;
                        arg1 = ((api.java.lang.reflect.Field) o1).get(arg1);
                        o1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleInsetsField;
                        arg1 = ((api.java.lang.reflect.Field) o1).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Rect.class);
                        if (arg1 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o2 = api.androidx.core.graphics.Insets.of(arg1);
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    return o2;
                case 13:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed to get visible insets. (Reflection error). ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, arg1);
                case 14:
                    return o2;
                case 15:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** loadReflectionField()V */
    public static void loadReflectionField() throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    try {
                        o1 = api.android.view.View.class;
                        o2 = "getViewRootImpl";
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.core.view.WindowInsetsCompat$Impl20.sGetViewRootImplMethod = o1;
                        o1 = "android.view.View$AttachInfo";
                        o1 = api.java.lang.Class.forName(o1);
                        api.androidx.core.view.WindowInsetsCompat$Impl20.sAttachInfoClass = o1;
                        o2 = "mVisibleInsets";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleInsetsField = o1;
                        o1 = "android.view.ViewRootImpl";
                        o1 = api.java.lang.Class.forName(o1);
                        o2 = "mAttachInfo";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        api.androidx.core.view.WindowInsetsCompat$Impl20.sAttachInfoField = o1;
                        o1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleInsetsField;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                        o1 = api.androidx.core.view.WindowInsetsCompat$Impl20.sAttachInfoField;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get visible insets. (Reflection error). ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Throwable) o1).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = "WindowInsetsCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o2, o1);
                case 4:
                    api.androidx.core.view.WindowInsetsCompat$Impl20.sVisibleRectReflectionFetched = i0;
                    return;
            }
        }
    }

    /** copyRootViewBounds(Landroid/view/View;)V */
    public static void copyRootViewBounds(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getVisibleInsets(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.graphics.Insets.NONE;
                case 2:
                    ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).setRootViewData(arg1);
                    return;
            }
        }
    }

    /** copyWindowDataInto(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void copyWindowDataInto(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootWindowInsets;
        ((api.androidx.core.view.WindowInsetsCompat) arg1).setRootWindowInsets(o0);
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets;
        ((api.androidx.core.view.WindowInsetsCompat) arg1).setRootViewData(o0);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).$parent$$equals(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.WindowInsetsCompat$Impl20.class);
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets;
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) arg1).mRootViewVisibleInsets;
                    iA1 = api.java.util.Objects.$equals(o0, arg1);
                    return iA1;
            }
        }
    }

    /** getInsets(I)Landroidx/core/graphics/Insets; */
    public static Object getInsets$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getInsets(arg1, i0);
        return oA1;
    }

    /** getInsetsForType(IZ)Landroidx/core/graphics/Insets; */
    public static Object getInsetsForType(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == i0) { block = 35; continue; }
                case 1:
                    i0 = 2;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == i0) { block = 28; continue; }
                case 2:
                    arg2 = 8;
                    if (arg1 == arg2) { block = 17; continue; }
                case 3:
                    arg2 = 16;
                    if (arg1 == arg2) { block = 16; continue; }
                case 4:
                    arg2 = 32;
                    if (arg1 == arg2) { block = 15; continue; }
                case 5:
                    arg2 = 64;
                    if (arg1 == arg2) { block = 14; continue; }
                case 6:
                    arg2 = 128;
                    if (arg1 == arg2) { block = 8; continue; }
                case 7:
                    oA1 = api.androidx.core.graphics.Insets.NONE;
                    return oA1;
                case 8:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootWindowInsets;
                    if (oA1 == null) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat) oA1).getDisplayCutout();
                    block = 11; continue;
                case 10:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getDisplayCutout();
                case 11:
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    arg2 = ((api.androidx.core.view.DisplayCutoutCompat) oA1).getSafeInsetLeft();
                    i0 = ((api.androidx.core.view.DisplayCutoutCompat) oA1).getSafeInsetTop();
                    i1 = ((api.androidx.core.view.DisplayCutoutCompat) oA1).getSafeInsetRight();
                    arg1 = ((api.androidx.core.view.DisplayCutoutCompat) oA1).getSafeInsetBottom();
                    oA1 = api.androidx.core.graphics.Insets.of(arg2, i0, i1, arg1);
                    return oA1;
                case 13:
                    oA1 = api.androidx.core.graphics.Insets.NONE;
                    return oA1;
                case 14:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getTappableElementInsets();
                    return oA1;
                case 15:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getMandatorySystemGestureInsets();
                    return oA1;
                case 16:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getSystemGestureInsets();
                    return oA1;
                case 17:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mOverriddenInsets;
                    if (oA1 == null) { block = 19; continue; }
                case 18:
                    arg2 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(arg2);
                    o2 = ((Object[]) oA1)[arg2];
                case 19:
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    return o2;
                case 21:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getSystemWindowInsets();
                    oA2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getRootStableInsets();
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).bottom;
                    i0 = ((api.androidx.core.graphics.Insets) oA2).bottom;
                    if (arg1 <= i0) { block = 23; continue; }
                case 22:
                    oA1 = api.androidx.core.graphics.Insets.of(i1, i1, i1, arg1);
                    return oA1;
                case 23:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets;
                    if (oA1 == null) { block = 27; continue; }
                case 24:
                    o0 = api.androidx.core.graphics.Insets.NONE;
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).$equals(o0);
                    if (arg1 != 0) { block = 27; continue; }
                case 25:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets;
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).bottom;
                    arg2 = ((api.androidx.core.graphics.Insets) oA2).bottom;
                    if (arg1 <= arg2) { block = 27; continue; }
                case 26:
                    oA1 = api.androidx.core.graphics.Insets.of(i1, i1, i1, arg1);
                    return oA1;
                case 27:
                    oA1 = api.androidx.core.graphics.Insets.NONE;
                    return oA1;
                case 28:
                    if (arg2 == 0) { block = 30; continue; }
                case 29:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getRootStableInsets();
                    oA2 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getStableInsets();
                    i0 = ((api.androidx.core.graphics.Insets) oA1).left;
                    i2 = ((api.androidx.core.graphics.Insets) oA2).left;
                    i0 = api.java.lang.Math.max(i0, i2);
                    i2 = ((api.androidx.core.graphics.Insets) oA1).right;
                    i3 = ((api.androidx.core.graphics.Insets) oA2).right;
                    i2 = api.java.lang.Math.max(i2, i3);
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).bottom;
                    arg2 = ((api.androidx.core.graphics.Insets) oA2).bottom;
                    arg1 = api.java.lang.Math.max(arg1, arg2);
                    oA1 = api.androidx.core.graphics.Insets.of(i0, i1, i2, arg1);
                    return oA1;
                case 30:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getSystemWindowInsets();
                    oA2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootWindowInsets;
                    if (oA2 == null) { block = 32; continue; }
                case 31:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) oA2).getStableInsets();
                case 32:
                    arg2 = ((api.androidx.core.graphics.Insets) oA1).bottom;
                    if (o2 == null) { block = 34; continue; }
                case 33:
                    i0 = ((api.androidx.core.graphics.Insets) o2).bottom;
                    arg2 = api.java.lang.Math.min(arg2, i0);
                case 34:
                    i0 = ((api.androidx.core.graphics.Insets) oA1).left;
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).right;
                    oA1 = api.androidx.core.graphics.Insets.of(i0, i1, arg1, arg2);
                    return oA1;
                case 35:
                    if (arg2 == 0) { block = 37; continue; }
                case 36:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getRootStableInsets();
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).top;
                    oA2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getSystemWindowInsets();
                    arg2 = ((api.androidx.core.graphics.Insets) oA2).top;
                    arg1 = api.java.lang.Math.max(arg1, arg2);
                    oA1 = api.androidx.core.graphics.Insets.of(i1, arg1, i1, i1);
                    return oA1;
                case 37:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getSystemWindowInsets();
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).top;
                    oA1 = api.androidx.core.graphics.Insets.of(i1, arg1, i1, i1);
                    return oA1;
            }
        }
    }

    /** getInsetsIgnoringVisibility(I)Landroidx/core/graphics/Insets; */
    public static Object getInsetsIgnoringVisibility(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = 1;
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getInsets(arg1, i0);
        return oA1;
    }

    /** getSystemWindowInsets()Landroidx/core/graphics/Insets; */
    public static Object getSystemWindowInsets(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mSystemWindowInsets;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
                    i0 = ((api.android.view.WindowInsets) o0).getSystemWindowInsetLeft();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
                    i1 = ((api.android.view.WindowInsets) o1).getSystemWindowInsetTop();
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
                    i2 = ((api.android.view.WindowInsets) o2).getSystemWindowInsetRight();
                    o3 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
                    i3 = ((api.android.view.WindowInsets) o3).getSystemWindowInsetBottom();
                    o0 = api.androidx.core.graphics.Insets.of(i0, i1, i2, i3);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mSystemWindowInsets = o0;
                case 2:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mSystemWindowInsets;
                    return o0;
            }
        }
    }

    /** inset(IIII)Landroidx/core/view/WindowInsetsCompat; */
    public static Object inset(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
        o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
        o1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o1);
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).$init(o1);
        o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getSystemWindowInsets();
        o1 = api.androidx.core.view.WindowInsetsCompat.insetInsets(o1, arg1, arg2, arg3, arg4);
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setSystemWindowInsets(o1);
        o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) self).getStableInsets();
        oA1 = api.androidx.core.view.WindowInsetsCompat.insetInsets(o1, arg1, arg2, arg3, arg4);
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setStableInsets(oA1);
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).build();
        return oA1;
    }

    /** isRound()Z */
    public static int isRound(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
        i0 = ((api.android.view.WindowInsets) o0).isRound();
        return i0;
    }

    /** isTypeVisible(I)Z */
    public static int isTypeVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 == i1) { block = 7; continue; }
                case 1:
                    i2 = 2;
                    if (arg1 == i2) { block = 7; continue; }
                case 2:
                    i2 = 4;
                    if (arg1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 8;
                    if (arg1 == i2) { block = 7; continue; }
                case 4:
                    i2 = 128;
                    if (arg1 == i2) { block = 7; continue; }
                case 5:
                    return i1;
                case 6:
                    return i0;
                case 7:
                    oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).getInsetsForType(arg1, i0);
                    o0 = api.androidx.core.graphics.Insets.NONE;
                    arg1 = ((api.androidx.core.graphics.Insets) oA1).$equals(o0);
                    arg1 = arg1 ^ i1;
                    return arg1;
            }
        }
    }

    /** isVisible(I)Z */
    public static int isVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0;
                case 1:
                    i2 = 256;
                    if (i1 > i2) { block = 7; continue; }
                case 2:
                    i2 = arg1 & i1;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).isTypeVisible(i1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 6:
                    i1 = i1 << 1;
                    block = 1; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** setOverriddenInsets([Landroidx/core/graphics/Insets;)V */
    public static void setOverriddenInsets(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mOverriddenInsets = arg1;
        return;
    }

    /** setRootViewData(Landroidx/core/graphics/Insets;)V */
    public static void setRootViewData(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets = arg1;
        return;
    }

    /** setRootWindowInsets(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void setRootWindowInsets(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootWindowInsets = arg1;
        return;
    }
}
