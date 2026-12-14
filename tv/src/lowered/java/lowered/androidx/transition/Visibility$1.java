package lowered.androidx.transition;

/** androidx.transition.Visibility$1 */
public final class Visibility$1 {
    /** Landroidx/transition/Visibility; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$finalOverlayView;
    /** Landroid/view/ViewGroup; */
    public Object val$overlayHost;
    /** Landroid/view/View; */
    public Object val$startView;

    /** <init>(Landroidx/transition/Visibility;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.transition.Visibility$1) self).this$0 = arg1;
        ((api.androidx.transition.Visibility$1) self).val$overlayHost = arg2;
        ((api.androidx.transition.Visibility$1) self).val$finalOverlayView = arg3;
        ((api.androidx.transition.Visibility$1) self).val$startView = arg4;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.transition.Visibility$1) self).val$startView;
        i1 = api.androidx.transition.R$id.save_overlay_view;
        i2 = 0;
        o2 = null;
        ((api.android.view.View) o0).setTag(i1, o2);
        o0 = ((api.androidx.transition.Visibility$1) self).val$overlayHost;
        o0 = api.androidx.transition.ViewGroupUtils.getOverlay(o0);
        o1 = ((api.androidx.transition.Visibility$1) self).val$finalOverlayView;
        ((api.androidx.transition.ViewGroupOverlayImpl) o0).remove(o1);
        ((api.androidx.transition.Transition) arg1).removeListener(self);
        return;
    }

    /** onTransitionPause(Landroidx/transition/Transition;)V */
    public static void onTransitionPause(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.transition.Visibility$1) self).val$overlayHost;
        arg1 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
        o0 = ((api.androidx.transition.Visibility$1) self).val$finalOverlayView;
        ((api.androidx.transition.ViewGroupOverlayImpl) arg1).remove(o0);
        return;
    }

    /** onTransitionResume(Landroidx/transition/Transition;)V */
    public static void onTransitionResume(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.transition.Visibility$1) self).val$finalOverlayView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.transition.Visibility$1) self).val$overlayHost;
                    arg1 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
                    o0 = ((api.androidx.transition.Visibility$1) self).val$finalOverlayView;
                    ((api.androidx.transition.ViewGroupOverlayImpl) arg1).add(o0);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.transition.Visibility$1) self).this$0;
                    ((api.androidx.transition.Transition) arg1).cancel();
                case 3:
                    return;
            }
        }
    }
}
