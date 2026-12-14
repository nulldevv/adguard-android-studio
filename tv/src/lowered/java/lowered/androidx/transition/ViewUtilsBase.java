package lowered.androidx.transition;

/** androidx.transition.ViewUtilsBase */
public final class ViewUtilsBase {
    public static final String TAG = "ViewUtilsBase";
    public static final int VISIBILITY_MASK = 12;
    public static boolean sSetFrameFetched;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetFrameMethod;
    /** Ljava/lang/reflect/Field; */
    public static Object sViewFlagsField;
    public static boolean sViewFlagsFieldFetched;
    /** [F */
    public float[] mMatrixValues;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** fetchSetFrame()V */
    public static void fetchSetFrame(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsBase.sSetFrameFetched;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o1 = api.android.view.View.class;
                        o2 = "setFrame";
                        o3 = api.java.lang.Integer.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o3, (api.java.lang.Class) o3, (api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.transition.ViewUtilsBase.sSetFrameMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "ViewUtilsBase";
                    o3 = "Failed to retrieve setFrame method";
                    api.android.util.Log.i(o2, o3, o1);
                case 5:
                    api.androidx.transition.ViewUtilsBase.sSetFrameFetched = i0;
                case 6:
                    return;
            }
        }
    }

    /** clearNonTransitionAlpha(Landroid/view/View;)V */
    public static void clearNonTransitionAlpha(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.transition.R$id.save_non_transition_alpha;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setTag(i0, o1);
                case 2:
                    return;
            }
        }
    }

    /** getTransitionAlpha(Landroid/view/View;)F */
    public static float getTransitionAlpha(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.R$id.save_non_transition_alpha;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** saveNonTransitionAlpha(Landroid/view/View;)V */
    public static void saveNonTransitionAlpha(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.R$id.save_non_transition_alpha;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.transition.R$id.save_non_transition_alpha;
                    i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    ((api.android.view.View) arg1).setTag(i0, o1);
                case 2:
                    return;
            }
        }
    }

    /** setAnimationMatrix(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void setAnimationMatrix(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        long l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0x3f800000;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == null) { block = 9; continue; }
                case 1:
                    i3 = ((api.android.graphics.Matrix) arg2).isIdentity();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o3 = ((api.androidx.transition.ViewUtilsBase) self).mMatrixValues;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i3 = 9;
                    o3 = new float[i3];
                    ((api.androidx.transition.ViewUtilsBase) self).mMatrixValues = o3;
                case 5:
                    ((api.android.graphics.Matrix) arg2).getValues(o3);
                    iA2 = 3;
                    iA2 = Float.floatToRawIntBits(((float[]) o3)[iA2]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l4)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    i4 = 0;
                    o4 = null;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    if (i5 >= 0) { block = 7; continue; }
                case 6:
                    i5 = -1;
                    block = 8; continue;
                case 7:
                    i5 = 1;
                case 8:
                    i5 = Float.floatToRawIntBits((float) i5);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7)));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l5)));
                    iA2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i1));
                    i5 = 4;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i1 = 5;
                    i1 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    ((api.android.view.View) arg1).setPivotX(Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setPivotY(Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i1));
                    ((api.android.view.View) arg1).setRotation(Float.intBitsToFloat(iA2));
                    ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(i4));
                    ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(i5));
                    block = 10; continue;
                case 9:
                    iA2 = ((api.android.view.View) arg1).getWidth();
                    iA2 = iA2 / i0;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.android.view.View) arg1).setPivotX(Float.intBitsToFloat(iA2));
                    iA2 = ((api.android.view.View) arg1).getHeight();
                    iA2 = iA2 / i0;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.android.view.View) arg1).setPivotY(Float.intBitsToFloat(iA2));
                    ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(i1));
                    ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(i1));
                    ((api.android.view.View) arg1).setRotation(Float.intBitsToFloat(i2));
                case 10:
                    return;
            }
        }
    }

    /** setLeftTopRightBottom(Landroid/view/View;IIII)V */
    public static void setLeftTopRightBottom(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null, oA4 = null, oA5 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.ViewUtilsBase) self).fetchSetFrame();
                    o0 = api.androidx.transition.ViewUtilsBase.sSetFrameMethod;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        oA3 = api.java.lang.Integer.valueOf(arg3);
                        oA4 = api.java.lang.Integer.valueOf(arg4);
                        oA5 = api.java.lang.Integer.valueOf(arg5);
                        oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) oA3, (api.java.lang.Object) oA4, (api.java.lang.Object) oA5};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, oA2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    oA2 = api.java.lang.RuntimeException.$allocate();
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    ((api.java.lang.RuntimeException) oA2).$init$2(arg1);
                    throw (Throwable) oA2;
                case 4:
                    return;
            }
        }
    }

    /** setTransitionAlpha(Landroid/view/View;F)V */
    public static void setTransitionAlpha(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.R$id.save_non_transition_alpha;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                case 3:
                    return;
            }
        }
    }

    /** setTransitionVisibility(Landroid/view/View;I)V */
    public static void setTransitionVisibility(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsBase.sViewFlagsFieldFetched;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o1 = api.android.view.View.class;
                        o2 = "mViewFlags";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        api.androidx.transition.ViewUtilsBase.sViewFlagsField = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = "ViewUtilsBase";
                    o2 = "fetchViewFlagsField: ";
                    api.android.util.Log.i(o1, o2);
                case 5:
                    api.androidx.transition.ViewUtilsBase.sViewFlagsFieldFetched = i0;
                case 6:
                    o0 = api.androidx.transition.ViewUtilsBase.sViewFlagsField;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    try {
                        i0 = ((api.java.lang.reflect.Field) o0).getInt(arg1);
                        o1 = api.androidx.transition.ViewUtilsBase.sViewFlagsField;
                        i0 = i0 & -13;
                        arg2 = arg2 | i0;
                        ((api.java.lang.reflect.Field) o1).setInt(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    return;
            }
        }
    }

    /** transformMatrixToGlobal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToGlobal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.androidx.transition.ViewUtilsBase) self).transformMatrixToGlobal(o0, arg2);
                    i1 = ((api.android.view.View) o0).getScrollX();
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = ((api.android.view.View) o0).getScrollY();
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.Matrix) arg2).preTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                case 2:
                    i0 = ((api.android.view.View) arg1).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) arg1).getTop();
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) arg2).preTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    arg1 = ((api.android.view.View) arg1).getMatrix();
                    i0 = ((api.android.graphics.Matrix) arg1).isIdentity();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.Matrix) arg2).preConcat(arg1);
                case 4:
                    return;
            }
        }
    }

    /** transformMatrixToLocal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToLocal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.androidx.transition.ViewUtilsBase) self).transformMatrixToLocal(o0, arg2);
                    i1 = ((api.android.view.View) o0).getScrollX();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = ((api.android.view.View) o0).getScrollY();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.Matrix) arg2).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                case 2:
                    i0 = ((api.android.view.View) arg1).getLeft();
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) arg1).getTop();
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) arg2).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    arg1 = ((api.android.view.View) arg1).getMatrix();
                    i0 = ((api.android.graphics.Matrix) arg1).isIdentity();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    iA1 = ((api.android.graphics.Matrix) arg1).invert(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.Matrix) arg2).postConcat(o0);
                case 5:
                    return;
            }
        }
    }
}
