package lowered.androidx.transition;

/** ViewUtils.java (androidx.transition.ViewUtils) */
public final class ViewUtils {
    /** Landroid/util/Property; */
    public static Object CLIP_BOUNDS;
    /** Landroidx/transition/ViewUtilsBase; */
    public static Object IMPL;
    public static final String TAG = "ViewUtils";
    /** Landroid/util/Property; */
    public static Object TRANSITION_ALPHA;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.transition.ViewUtilsApi29.$allocate();
                    ((api.androidx.transition.ViewUtilsApi29) o0).$init();
                    api.androidx.transition.ViewUtils.IMPL = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.transition.ViewUtilsApi23.$allocate();
                    ((api.androidx.transition.ViewUtilsApi23) o0).$init();
                    api.androidx.transition.ViewUtils.IMPL = o0;
                case 3:
                    o0 = api.androidx.transition.ViewUtils$1.$allocate();
                    o1 = api.java.lang.Float.class;
                    o2 = "translationAlpha";
                    ((api.androidx.transition.ViewUtils$1) o0).$init(o1, o2);
                    api.androidx.transition.ViewUtils.TRANSITION_ALPHA = o0;
                    o0 = api.androidx.transition.ViewUtils$2.$allocate();
                    o1 = api.android.graphics.Rect.class;
                    o2 = "clipBounds";
                    ((api.androidx.transition.ViewUtils$2) o0).$init(o1, o2);
                    api.androidx.transition.ViewUtils.CLIP_BOUNDS = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** clearNonTransitionAlpha(Landroid/view/View;)V */
    public static void clearNonTransitionAlpha(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).clearNonTransitionAlpha(arg1);
        return;
    }

    /** getOverlay(Landroid/view/View;)Landroidx/transition/ViewOverlayImpl; */
    public static Object getOverlay(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewOverlayApi18.$allocate();
        ((api.androidx.transition.ViewOverlayApi18) o0).$init(arg1);
        return o0;
    }

    /** getTransitionAlpha(Landroid/view/View;)F */
    public static float getTransitionAlpha(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        iA0 = Float.floatToRawIntBits(((api.androidx.transition.ViewUtilsBase) o0).getTransitionAlpha(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getWindowId(Landroid/view/View;)Landroidx/transition/WindowIdImpl; */
    public static Object getWindowId(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.WindowIdApi18.$allocate();
        ((api.androidx.transition.WindowIdApi18) o0).$init(arg1);
        return o0;
    }

    /** saveNonTransitionAlpha(Landroid/view/View;)V */
    public static void saveNonTransitionAlpha(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).saveNonTransitionAlpha(arg1);
        return;
    }

    /** setAnimationMatrix(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void setAnimationMatrix(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).setAnimationMatrix(arg1, arg2);
        return;
    }

    /** setLeftTopRightBottom(Landroid/view/View;IIII)V */
    public static void setLeftTopRightBottom(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        ((api.androidx.transition.ViewUtilsBase) o0).setLeftTopRightBottom(o1, i2, i3, i4, i5);
        return;
    }

    /** setTransitionAlpha(Landroid/view/View;F)V */
    public static void setTransitionAlpha(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).setTransitionAlpha(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setTransitionVisibility(Landroid/view/View;I)V */
    public static void setTransitionVisibility(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).setTransitionVisibility(arg1, arg2);
        return;
    }

    /** transformMatrixToGlobal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToGlobal(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).transformMatrixToGlobal(arg1, arg2);
        return;
    }

    /** transformMatrixToLocal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToLocal(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewUtils.IMPL;
        ((api.androidx.transition.ViewUtilsBase) o0).transformMatrixToLocal(arg1, arg2);
        return;
    }
}
