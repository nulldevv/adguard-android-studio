package lowered.com.google.android.material.slider;

/** com.google.android.material.slider.BaseSlider$2 */
public final class BaseSlider$2 {
    /** Lcom/google/android/material/slider/BaseSlider; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/slider/BaseSlider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationEnd(arg1);
                    arg1 = ((api.com.google.android.material.slider.BaseSlider$2) self).this$0;
                    arg1 = api.com.google.android.material.internal.ViewUtils.getContentViewOverlay(arg1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider$2) self).this$0;
                    o0 = api.com.google.android.material.slider.BaseSlider.access$000(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    ((api.com.google.android.material.internal.ViewOverlayImpl) arg1).remove(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
