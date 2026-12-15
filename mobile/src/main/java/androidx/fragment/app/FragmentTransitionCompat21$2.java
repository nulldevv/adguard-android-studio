package androidx.fragment.app;

import android.transition.Transition;
import android.transition.Transition.TransitionListener;
import android.view.View;
import java.util.ArrayList;

/** FragmentTransitionCompat21.java */
class FragmentTransitionCompat21$2 implements TransitionListener {
    final FragmentTransitionCompat21 this$0;
    final ArrayList val$exitingViews;
    final View val$fragmentView;

    public FragmentTransitionCompat21$2(FragmentTransitionCompat21 this$0, View val$fragmentView, ArrayList val$exitingViews) {
        this.this$0 = this$0;
        this.val$fragmentView = val$fragmentView;
        this.val$exitingViews = val$exitingViews;
    }

    public void onTransitionCancel(Transition transition) {
    }

    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.val$fragmentView.setVisibility(8);
        int number = this.val$exitingViews.size();

        for (int index = 0; index < number; index++) {
            ((View)this.val$exitingViews.get(index)).setVisibility(0);
        }
    }

    public void onTransitionPause(Transition transition) {
    }

    public void onTransitionResume(Transition transition) {
    }

    public void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
