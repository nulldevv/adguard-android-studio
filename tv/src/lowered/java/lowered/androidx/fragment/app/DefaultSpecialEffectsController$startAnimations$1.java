package lowered.androidx.fragment.app;

/** androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1 */
public final class DefaultSpecialEffectsController$startAnimations$1 {
    /** Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo; */
    public Object $animationInfo;
    public boolean $isHideOperation;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation; */
    public Object $operation;
    /** Landroid/view/View; */
    public Object $viewToAnimate;
    /** Landroidx/fragment/app/DefaultSpecialEffectsController; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/DefaultSpecialEffectsController;Landroid/view/View;ZLandroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).this$0 = arg1;
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$viewToAnimate = arg2;
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$isHideOperation = arg3;
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$operation = arg4;
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$animationInfo = arg5;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "anim";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).this$0;
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController) arg1).getContainer();
                    o0 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$viewToAnimate;
                    ((api.android.view.ViewGroup) arg1).endViewTransition(o0);
                    iA1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$isHideOperation;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$operation;
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg1).getFinalState();
                    o0 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$viewToAnimate;
                    o1 = "viewToAnimate";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) arg1).applyState(o0);
                case 2:
                    arg1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$animationInfo;
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) arg1).completeSpecialEffect();
                    iA1 = 2;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Animator from operation ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) self).$operation;
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = " has ended.";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.v(o0, arg1);
                case 4:
                    return;
            }
        }
    }
}
