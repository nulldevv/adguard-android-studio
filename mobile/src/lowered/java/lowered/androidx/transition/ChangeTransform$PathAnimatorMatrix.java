package lowered.androidx.transition;

/** androidx.transition.ChangeTransform$PathAnimatorMatrix */
public final class ChangeTransform$PathAnimatorMatrix {
    /** Landroid/graphics/Matrix; */
    public Object mMatrix;
    public float mTranslationX;
    public float mTranslationY;
    /** [F */
    public float[] mValues;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;[F)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mMatrix = o0;
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mView = arg1;
        arg1 = ((api.arrays.float$1) arg2).$clone();
        arg1 = bridge.Runtime.cast(arg1, float[].class);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mValues = arg1;
        iA2 = 2;
        iA2 = Float.floatToRawIntBits(((float[]) arg1)[iA2]);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationX = Float.intBitsToFloat(iA2);
        iA2 = 5;
        iA1 = Float.floatToRawIntBits(((float[]) arg1)[iA2]);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationY = Float.intBitsToFloat(iA1);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).setAnimationMatrix();
        return;
    }

    /** setAnimationMatrix()V */
    public static void setAnimationMatrix(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mValues;
        i1 = 2;
        i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationX);
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 5;
        i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationY);
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        o1 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mMatrix;
        ((api.android.graphics.Matrix) o1).setValues(o0);
        o0 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mView;
        o1 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mMatrix;
        api.androidx.transition.ViewUtils.setAnimationMatrix(o0, o1);
        return;
    }

    /** getMatrix()Landroid/graphics/Matrix; */
    public static Object getMatrix(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mMatrix;
        return o0;
    }

    /** setTranslation(Landroid/graphics/PointF;)V */
    public static void setTranslation(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationX = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mTranslationY = Float.intBitsToFloat(iA1);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).setAnimationMatrix();
        return;
    }

    /** setValues([F)V */
    public static void setValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).mValues;
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(arg1, i2, o0, i2, i1);
        ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) self).setAnimationMatrix();
        return;
    }
}
