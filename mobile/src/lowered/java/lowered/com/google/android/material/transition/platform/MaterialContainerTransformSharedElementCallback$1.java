package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1 */
public final class MaterialContainerTransformSharedElementCallback$1 {
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransformSharedElementCallback; */
    public Object this$0;
    /** Landroid/view/Window; */
    public Object val$window;

    /** <init>(Lcom/google/android/material/transition/platform/MaterialContainerTransformSharedElementCallback;Landroid/view/Window;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1) self).this$0 = arg1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1) self).val$window = arg2;
        ((api.com.google.android.material.transition.platform.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroid/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1) self).val$window;
        api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.access$100(arg1);
        return;
    }

    /** onTransitionStart(Landroid/transition/Transition;)V */
    public static void onTransitionStart(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$1) self).val$window;
        api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.access$000(arg1);
        return;
    }
}
