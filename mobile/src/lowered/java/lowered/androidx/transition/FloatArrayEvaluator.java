package lowered.androidx.transition;

/** FloatArrayEvaluator.java (androidx.transition.FloatArrayEvaluator) */
public final class FloatArrayEvaluator {
    /** [F */
    public float[] mArray;

    /** <init>([F)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.transition.FloatArrayEvaluator) self).mArray = arg1;
        return;
    }

    /** evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object evaluate(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, float[].class);
        arg3 = bridge.Runtime.cast(arg3, float[].class);
        oA1 = ((api.androidx.transition.FloatArrayEvaluator) self).evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }

    /** evaluate(F[F[F)[F */
    public static Object evaluate$2(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.FloatArrayEvaluator) self).mArray;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o0 = new float[i0];
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    i3 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }
}
