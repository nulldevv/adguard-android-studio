package androidx.transition;

import java.util.ArrayList;

/** FragmentTransitionSupport.java */
class FragmentTransitionSupport$3 extends TransitionListenerAdapter {
    final FragmentTransitionSupport this$0;
    final Object val$enterTransition;
    final ArrayList val$enteringViews;
    final Object val$exitTransition;
    final ArrayList val$exitingViews;
    final Object val$sharedElementTransition;
    final ArrayList val$sharedElementsIn;

    public FragmentTransitionSupport$3(FragmentTransitionSupport this$0, Object val$enterTransition, ArrayList val$enteringViews, Object val$exitTransition, ArrayList val$exitingViews, Object val$sharedElementTransition, ArrayList val$sharedElementsIn) {
        this.this$0 = this$0;
        this.val$enterTransition = val$enterTransition;
        this.val$enteringViews = val$enteringViews;
        this.val$exitTransition = val$exitTransition;
        this.val$exitingViews = val$exitingViews;
        this.val$sharedElementTransition = val$sharedElementTransition;
        this.val$sharedElementsIn = val$sharedElementsIn;
    }

    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    public void onTransitionStart(Transition transition) {
        Object value = this.val$enterTransition;
        if (value != null) {
            this.this$0.replaceTargets(value, this.val$enteringViews, null);
        }

        value = this.val$exitTransition;
        if (value != null) {
            this.this$0.replaceTargets(value, this.val$exitingViews, null);
        }

        value = this.val$sharedElementTransition;
        if (value != null) {
            this.this$0.replaceTargets(value, this.val$sharedElementsIn, null);
        }
    }
}
