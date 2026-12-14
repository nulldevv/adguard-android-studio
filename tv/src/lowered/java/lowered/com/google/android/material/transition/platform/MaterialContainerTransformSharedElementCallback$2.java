package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2 */
public final class MaterialContainerTransformSharedElementCallback$2 {
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransformSharedElementCallback; */
    public Object this$0;
    /** Landroid/app/Activity; */
    public Object val$activity;

    /** <init>(Lcom/google/android/material/transition/platform/MaterialContainerTransformSharedElementCallback;Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2) self).this$0 = arg1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2) self).val$activity = arg2;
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
                    arg1 = api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.access$200();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.access$200();
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = 0x3f800000;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    iA1 = 0;
                    arg1 = null;
                    api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.access$202(arg1);
                case 3:
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2) self).val$activity;
                    ((api.android.app.Activity) arg1).finish();
                    arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback$2) self).val$activity;
                    i0 = 0;
                    o0 = null;
                    ((api.android.app.Activity) arg1).overridePendingTransition(i0, i0);
                    return;
            }
        }
    }
}
