package lowered.com.google.android.material.slider;

/** com.google.android.material.slider.BaseSlider$1 */
public final class BaseSlider$1 {
    /** Lcom/google/android/material/slider/BaseSlider; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/slider/BaseSlider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onAnimationUpdate(Landroid/animation/ValueAnimator;)V */
    public static void onAnimationUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    o0 = ((api.com.google.android.material.slider.BaseSlider$1) self).this$0;
                    o0 = api.com.google.android.material.slider.BaseSlider.access$000(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) o1).setRevealFraction(Float.intBitsToFloat(iA1));
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider$1) self).this$0;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(arg1);
                    return;
            }
        }
    }
}
