package androidx.transition;

import androidx.collection.ArrayMap;
import androidx.transition.TransitionManager$MultiListener;
import java.util.ArrayList;

/** TransitionManager.java */
class TransitionManager$MultiListener$1 extends TransitionListenerAdapter {
    final TransitionManager$MultiListener this$0;
    final ArrayMap val$runningTransitions;

    public TransitionManager$MultiListener$1(TransitionManager$MultiListener this$0, ArrayMap val$runningTransitions) {
        this.this$0 = this$0;
        this.val$runningTransitions = val$runningTransitions;
    }

    public void onTransitionEnd(Transition transition) {
        ((ArrayList)this.val$runningTransitions.get(this.this$0.mSceneRoot)).remove(transition);
        transition.removeListener(this);
    }
}
