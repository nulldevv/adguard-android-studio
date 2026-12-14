package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.ViewTransitionController$1 */
public final class ViewTransitionController$1 {
    /** Landroidx/constraintlayout/motion/widget/ViewTransitionController; */
    public Object this$0;
    public boolean val$isSet;
    public int val$listen_for_id;
    public int val$listen_for_value;
    /** Landroidx/constraintlayout/motion/widget/ViewTransition; */
    public Object val$viewTransition;

    /** <init>(Landroidx/constraintlayout/motion/widget/ViewTransitionController;Landroidx/constraintlayout/motion/widget/ViewTransition;IZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0 = arg1;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition = arg2;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$listen_for_id = arg3;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$isSet = arg4;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$listen_for_value = arg5;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onNewValue(III)V */
    public static void onNewValue(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    arg3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) oA3).getSharedValueCurrent();
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o0).setSharedValueCurrent(arg2);
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$listen_for_id;
                    if (i0 != arg1) { block = 15; continue; }
                case 1:
                    if (arg3 == arg2) { block = 15; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$isSet;
                    arg3 = 0;
                    oA3 = null;
                    if (arg1 == 0) { block = 9; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$listen_for_value;
                    if (arg1 != arg2) { block = 15; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    oA1 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(oA1);
                    arg1 = ((api.android.view.ViewGroup) oA1).getChildCount();
                case 5:
                    if (arg3 >= arg1) { block = 15; continue; }
                case 6:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    oA2 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(oA2);
                    oA2 = ((api.android.view.ViewGroup) oA2).getChildAt(arg3);
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o0).matchesView(oA2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o0);
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getCurrentState();
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o0);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getConstraintSet(i4);
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    o2 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o3 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o2);
                    o6 = new api.android.view.View[] {(api.android.view.View) oA2};
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).applyTransition(o2, o3, i4, o5, o6);
                case 8:
                    arg3 = arg3 + 1;
                    block = 5; continue;
                case 9:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$listen_for_value;
                    if (arg1 == arg2) { block = 15; continue; }
                case 10:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    oA1 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(oA1);
                    arg1 = ((api.android.view.ViewGroup) oA1).getChildCount();
                case 11:
                    if (arg3 >= arg1) { block = 15; continue; }
                case 12:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    oA2 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(oA2);
                    oA2 = ((api.android.view.ViewGroup) oA2).getChildAt(arg3);
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o0).matchesView(oA2);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o0);
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getCurrentState();
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o0);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getConstraintSet(i4);
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).val$viewTransition;
                    o2 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) self).this$0;
                    o3 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.access$000(o2);
                    o6 = new api.android.view.View[] {(api.android.view.View) oA2};
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).applyTransition(o2, o3, i4, o5, o6);
                case 14:
                    arg3 = arg3 + 1;
                    block = 11; continue;
                case 15:
                    return;
            }
        }
    }
}
