package lowered.androidx.core.view;

/** ViewConfigurationCompat.java (androidx.core.view.ViewConfigurationCompat) */
public final class ViewConfigurationCompat {
    public static final int NO_FLING_MAX_VELOCITY = -2147483648;
    public static final int NO_FLING_MIN_VELOCITY = 2147483647;
    public static final int RESOURCE_ID_NOT_SUPPORTED = -1;
    public static final int RESOURCE_ID_SUPPORTED_BUT_NOT_FOUND = 0;
    public static final String TAG = "ViewConfigCompat";
    /** Ljava/lang/reflect/Method; */
    public static Object sGetScaledScrollFactorMethod;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCompatFlingVelocityThreshold(Landroid/content/res/Resources;ILandroidx/core/util/Supplier;I)I */
    public static int getCompatFlingVelocityThreshold(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg2 == i0) { block = 6; continue; }
                case 1:
                    if (arg2 == 0) { block = 5; continue; }
                case 2:
                    iA0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg2);
                    if (iA0 >= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg4 = iA0;
                case 5:
                    return arg4;
                case 6:
                    arg1 = ((api.androidx.core.util.Supplier) arg3).get();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    return iA0;
            }
        }
    }

    /** getLegacyScrollFactor(Landroid/view/ViewConfiguration;Landroid/content/Context;)F */
    public static float getLegacyScrollFactor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewConfigurationCompat.sGetScaledScrollFactorMethod;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                        iA0 = ((api.java.lang.Integer) arg1).intValue();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    return Float.intBitsToFloat(iA0);
                case 4:
                    arg1 = "ViewConfigCompat";
                    o0 = "Could not find method getScaledScrollFactor() on ViewConfiguration";
                    api.android.util.Log.i(arg1, o0);
                case 5:
                    arg1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) arg1).$init();
                    o0 = ((api.android.content.Context) arg2).getTheme();
                    i1 = 0x101004d;
                    i2 = 1;
                    i0 = ((api.android.content.res.Resources$Theme) o0).resolveAttribute(i1, arg1, i2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.android.content.Context) arg2).getResources();
                    arg2 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
                    iA0 = Float.floatToRawIntBits(((api.android.util.TypedValue) arg1).getDimension(arg2));
                    return Float.intBitsToFloat(iA0);
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA0);
            }
        }
    }

    /** getPlatformResId(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;)I */
    public static int getPlatformResId(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "android";
        iA0 = ((api.android.content.res.Resources) arg1).getIdentifier(arg2, arg3, o0);
        return iA0;
    }

    /** getPreApi34MaximumFlingVelocityResId(Landroid/content/res/Resources;II)I */
    public static int getPreApi34MaximumFlingVelocityResId(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x400000;
                    if (arg2 != i0) { block = 3; continue; }
                case 1:
                    arg2 = 26;
                    if (arg3 != arg2) { block = 3; continue; }
                case 2:
                    oA1 = "config_viewMaxRotaryEncoderFlingVelocity";
                    oA2 = "dimen";
                    iA0 = api.androidx.core.view.ViewConfigurationCompat.getPlatformResId(arg1, oA1, oA2);
                    return iA0;
                case 3:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** getPreApi34MinimumFlingVelocityResId(Landroid/content/res/Resources;II)I */
    public static int getPreApi34MinimumFlingVelocityResId(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x400000;
                    if (arg2 != i0) { block = 3; continue; }
                case 1:
                    arg2 = 26;
                    if (arg3 != arg2) { block = 3; continue; }
                case 2:
                    oA1 = "config_viewMinRotaryEncoderFlingVelocity";
                    oA2 = "dimen";
                    iA0 = api.androidx.core.view.ViewConfigurationCompat.getPlatformResId(arg1, oA1, oA2);
                    return iA0;
                case 3:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** getScaledHorizontalScrollFactor(Landroid/view/ViewConfiguration;Landroid/content/Context;)F */
    public static float getScaledHorizontalScrollFactor(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.ViewConfigurationCompat$Api26Impl.getScaledHorizontalScrollFactor(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getScaledHoverSlop(Landroid/view/ViewConfiguration;)I */
    public static int getScaledHoverSlop(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewConfigurationCompat$Api28Impl.getScaledHoverSlop(arg1);
        return iA0;
    }

    /** getScaledMaximumFlingVelocity(Landroid/content/Context;Landroid/view/ViewConfiguration;III)I */
    public static int getScaledMaximumFlingVelocity(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.view.ViewConfigurationCompat$Api34Impl.getScaledMaximumFlingVelocity(arg2, arg3, arg4, arg5);
                    return iA0;
                case 2:
                    arg3 = api.androidx.core.view.ViewConfigurationCompat.isInputDeviceInfoValid(arg3, arg4, arg5);
                    i0 = -2147483648;
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg3 = api.androidx.core.view.ViewConfigurationCompat.getPreApi34MaximumFlingVelocityResId(arg1, arg5, arg4);
                    api.java.util.Objects.requireNonNull(arg2);
                    oA3 = api.androidx.core.view.F.$allocate();
                    ((api.androidx.core.view.F) oA3).$init(arg2);
                    iA0 = api.androidx.core.view.ViewConfigurationCompat.getCompatFlingVelocityThreshold(arg1, arg3, oA3, i0);
                    return iA0;
            }
        }
    }

    /** getScaledMinimumFlingVelocity(Landroid/content/Context;Landroid/view/ViewConfiguration;III)I */
    public static int getScaledMinimumFlingVelocity(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.view.ViewConfigurationCompat$Api34Impl.getScaledMinimumFlingVelocity(arg2, arg3, arg4, arg5);
                    return iA0;
                case 2:
                    arg3 = api.androidx.core.view.ViewConfigurationCompat.isInputDeviceInfoValid(arg3, arg4, arg5);
                    i0 = 0x7fffffff;
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg3 = api.androidx.core.view.ViewConfigurationCompat.getPreApi34MinimumFlingVelocityResId(arg1, arg5, arg4);
                    api.java.util.Objects.requireNonNull(arg2);
                    oA3 = api.androidx.core.view.G.$allocate();
                    ((api.androidx.core.view.G) oA3).$init(arg2);
                    iA0 = api.androidx.core.view.ViewConfigurationCompat.getCompatFlingVelocityThreshold(arg1, arg3, oA3, i0);
                    return iA0;
            }
        }
    }

    /** getScaledPagingTouchSlop(Landroid/view/ViewConfiguration;)I */
    public static int getScaledPagingTouchSlop(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.ViewConfiguration) arg1).getScaledPagingTouchSlop();
        return iA0;
    }

    /** getScaledVerticalScrollFactor(Landroid/view/ViewConfiguration;Landroid/content/Context;)F */
    public static float getScaledVerticalScrollFactor(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.ViewConfigurationCompat$Api26Impl.getScaledVerticalScrollFactor(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** hasPermanentMenuKey(Landroid/view/ViewConfiguration;)Z */
    public static int hasPermanentMenuKey(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.ViewConfiguration) arg1).hasPermanentMenuKey();
        return iA0;
    }

    /** isInputDeviceInfoValid(III)Z */
    public static int isInputDeviceInfoValid(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA0 = api.android.view.InputDevice.getDevice(arg1);
                    if (oA0 == null) { block = 3; continue; }
                case 1:
                    oA0 = ((api.android.view.InputDevice) oA0).getMotionRange(arg2, arg3);
                    if (oA0 == null) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** shouldShowMenuShortcutsWhenKeyboardPresent(Landroid/view/ViewConfiguration;Landroid/content/Context;)Z */
    public static int shouldShowMenuShortcutsWhenKeyboardPresent(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewConfigurationCompat$Api28Impl.shouldShowMenuShortcutsWhenKeyboardPresent(arg1);
        return iA0;
    }
}
