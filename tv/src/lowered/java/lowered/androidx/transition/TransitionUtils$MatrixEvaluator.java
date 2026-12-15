package lowered.androidx.transition;

/** TransitionUtils.java (androidx.transition.TransitionUtils$MatrixEvaluator) */
public final class TransitionUtils$MatrixEvaluator {
    /** [F */
    public float[] mTempEndValues;
    /** Landroid/graphics/Matrix; */
    public Object mTempMatrix;
    /** [F */
    public float[] mTempStartValues;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 9;
        o1 = new float[i0];
        ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempStartValues = o1;
        o0 = new float[i0];
        ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempEndValues = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempMatrix = o0;
        return;
    }

    /** evaluate(FLandroid/graphics/Matrix;Landroid/graphics/Matrix;)Landroid/graphics/Matrix; */
    public static Object evaluate(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempStartValues;
                    ((api.android.graphics.Matrix) arg2).getValues(o0);
                    arg2 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempEndValues;
                    ((api.android.graphics.Matrix) arg3).getValues(arg2);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    iA3 = 9;
                    if (iA2 >= iA3) { block = 3; continue; }
                case 2:
                    arg3 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempEndValues;
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[iA2]);
                    o1 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempStartValues;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[iA2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    ((float[]) arg3)[iA2] = Float.intBitsToFloat(i1);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempMatrix;
                    arg2 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempEndValues;
                    ((api.android.graphics.Matrix) oA1).setValues(arg2);
                    oA1 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).mTempMatrix;
                    return oA1;
            }
        }
    }

    /** evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object evaluate$2(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.android.graphics.Matrix.class);
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Matrix.class);
        oA1 = ((api.androidx.transition.TransitionUtils$MatrixEvaluator) self).evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }
}
