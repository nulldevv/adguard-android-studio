package lowered.com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImpl.java (com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) */
public abstract class FloatingActionButtonImpl$ShadowAnimatorImpl {
    public float shadowSizeEnd;
    public float shadowSizeStart;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object this$0;
    public boolean validValues;

    /** getTargetShadowSize()F */
    public abstract float getTargetShadowSize();

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).$init(arg1);
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).this$0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).shadowSizeEnd);
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).updateShapeElevation(Float.intBitsToFloat(i0));
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).validValues = iA1;
        return;
    }

    /** onAnimationUpdate(Landroid/animation/ValueAnimator;)V */
    public static void onAnimationUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).validValues;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).this$0;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).shapeDrawable;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getElevation());
                case 4:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).shadowSizeStart = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).getTargetShadowSize());
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).shadowSizeEnd = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).validValues = i0;
                case 5:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).this$0;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).shadowSizeStart);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl) self).shadowSizeEnd);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.animation.ValueAnimator) arg1).getAnimatedFraction());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(iA1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).updateShapeElevation(Float.intBitsToFloat(iA1));
                    return;
            }
        }
    }
}
