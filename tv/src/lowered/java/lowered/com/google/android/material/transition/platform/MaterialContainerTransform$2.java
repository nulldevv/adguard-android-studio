package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialContainerTransform$2 */
public final class MaterialContainerTransform$2 {
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$drawingView;
    /** Landroid/view/View; */
    public Object val$endView;
    /** Landroid/view/View; */
    public Object val$startView;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$TransitionDrawable; */
    public Object val$transitionDrawable;

    /** <init>(Lcom/google/android/material/transition/platform/MaterialContainerTransform;Landroid/view/View;Lcom/google/android/material/transition/platform/MaterialContainerTransform$TransitionDrawable;Landroid/view/View;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).this$0 = arg1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$drawingView = arg2;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$transitionDrawable = arg3;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$startView = arg4;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$endView = arg5;
        ((api.com.google.android.material.transition.platform.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroid/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).this$0;
                    ((api.android.transition.Transition) arg1).removeListener(self);
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).this$0;
                    iA1 = api.com.google.android.material.transition.platform.MaterialContainerTransform.access$300(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$startView;
                    i0 = 0x3f800000;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$endView;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$drawingView;
                    arg1 = api.com.google.android.material.internal.ViewUtils.getOverlay(arg1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$transitionDrawable;
                    ((api.com.google.android.material.internal.ViewOverlayImpl) arg1).remove(o0);
                    return;
            }
        }
    }

    /** onTransitionStart(Landroid/transition/Transition;)V */
    public static void onTransitionStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$drawingView;
        arg1 = api.com.google.android.material.internal.ViewUtils.getOverlay(arg1);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$transitionDrawable;
        ((api.com.google.android.material.internal.ViewOverlayImpl) arg1).add(o0);
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$startView;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) self).val$endView;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
        return;
    }
}
