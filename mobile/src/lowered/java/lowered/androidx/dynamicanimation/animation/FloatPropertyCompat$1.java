package lowered.androidx.dynamicanimation.animation;

/** androidx.dynamicanimation.animation.FloatPropertyCompat$1 */
public final class FloatPropertyCompat$1 {
    /** Landroid/util/FloatProperty; */
    public Object val$property;

    /** <init>(Ljava/lang/String;Landroid/util/FloatProperty;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.dynamicanimation.animation.FloatPropertyCompat$1) self).val$property = arg2;
        ((api.androidx.dynamicanimation.animation.FloatPropertyCompat) self).$init(arg1);
        return;
    }

    /** getValue(Ljava/lang/Object;)F */
    public static float getValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.dynamicanimation.animation.FloatPropertyCompat$1) self).val$property;
        arg1 = ((api.android.util.Property) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        return Float.intBitsToFloat(iA1);
    }

    /** setValue(Ljava/lang/Object;F)V */
    public static void setValue(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.dynamicanimation.animation.FloatPropertyCompat$1) self).val$property;
        ((api.android.util.FloatProperty) o0).setValue(arg1, Float.intBitsToFloat(bits2));
        return;
    }
}
