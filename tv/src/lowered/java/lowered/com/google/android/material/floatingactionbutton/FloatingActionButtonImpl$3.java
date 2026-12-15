package lowered.com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImpl.java (com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3) */
public final class FloatingActionButtonImpl$3 {
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3) self).this$0 = arg1;
        ((api.com.google.android.material.animation.MatrixEvaluator) self).$init();
        return;
    }

    /** evaluate(FLandroid/graphics/Matrix;Landroid/graphics/Matrix;)Landroid/graphics/Matrix; */
    public static Object evaluate(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3) self).this$0;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$202(o0, Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.animation.MatrixEvaluator) self).$parent$evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }

    /** evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object evaluate$2(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.android.graphics.Matrix.class);
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Matrix.class);
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3) self).evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }
}
