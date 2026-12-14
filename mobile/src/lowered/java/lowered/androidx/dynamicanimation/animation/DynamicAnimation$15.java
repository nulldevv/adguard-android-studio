package lowered.androidx.dynamicanimation.animation;

/** androidx.dynamicanimation.animation.DynamicAnimation$15 */
public final class DynamicAnimation$15 {
    /** Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public Object this$0;
    /** Landroidx/dynamicanimation/animation/FloatValueHolder; */
    public Object val$floatValueHolder;

    /** <init>(Landroidx/dynamicanimation/animation/DynamicAnimation;Ljava/lang/String;Landroidx/dynamicanimation/animation/FloatValueHolder;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$15) self).this$0 = arg1;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$15) self).val$floatValueHolder = arg3;
        ((api.androidx.dynamicanimation.animation.FloatPropertyCompat) self).$init(arg2);
        return;
    }

    /** getValue(Ljava/lang/Object;)F */
    public static float getValue(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation$15) self).val$floatValueHolder;
        iA1 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.FloatValueHolder) arg1).getValue());
        return Float.intBitsToFloat(iA1);
    }

    /** setValue(Ljava/lang/Object;F)V */
    public static void setValue(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation$15) self).val$floatValueHolder;
        ((api.androidx.dynamicanimation.animation.FloatValueHolder) arg1).setValue(Float.intBitsToFloat(bits2));
        return;
    }
}
