package lowered.com.google.android.material.animation;

/** MatrixEvaluator.java (com.google.android.material.animation.MatrixEvaluator) */
public final class MatrixEvaluator {
    /** [F */
    public float[] tempEndValues;
    /** Landroid/graphics/Matrix; */
    public Object tempMatrix;
    /** [F */
    public float[] tempStartValues;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 9;
        o1 = new float[i0];
        ((api.com.google.android.material.animation.MatrixEvaluator) self).tempStartValues = o1;
        o0 = new float[i0];
        ((api.com.google.android.material.animation.MatrixEvaluator) self).tempEndValues = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.com.google.android.material.animation.MatrixEvaluator) self).tempMatrix = o0;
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
                    o0 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempStartValues;
                    ((api.android.graphics.Matrix) arg2).getValues(o0);
                    arg2 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempEndValues;
                    ((api.android.graphics.Matrix) arg3).getValues(arg2);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    iA3 = 9;
                    if (iA2 >= iA3) { block = 3; continue; }
                case 2:
                    arg3 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempEndValues;
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[iA2]);
                    o1 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempStartValues;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[iA2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    ((float[]) arg3)[iA2] = Float.intBitsToFloat(i1);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempMatrix;
                    arg2 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempEndValues;
                    ((api.android.graphics.Matrix) oA1).setValues(arg2);
                    oA1 = ((api.com.google.android.material.animation.MatrixEvaluator) self).tempMatrix;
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
        oA1 = ((api.com.google.android.material.animation.MatrixEvaluator) self).evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }
}
