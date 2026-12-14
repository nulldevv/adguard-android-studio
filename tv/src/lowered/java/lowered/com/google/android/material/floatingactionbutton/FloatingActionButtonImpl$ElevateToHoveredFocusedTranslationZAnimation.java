package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation */
public final class FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation {
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation) self).this$0 = arg1;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).$init(arg1, o0);
        return;
    }

    /** getTargetShadowSize()F */
    public static float getTargetShadowSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation) self).this$0;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).elevation);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).hoveredFocusedTranslationZ);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }
}
