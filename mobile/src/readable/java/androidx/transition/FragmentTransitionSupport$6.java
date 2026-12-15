package androidx.transition;

import android.graphics.Rect;
import androidx.transition.Transition$EpicenterCallback;

/** FragmentTransitionSupport.java */
class FragmentTransitionSupport$6 extends Transition$EpicenterCallback {
    final FragmentTransitionSupport this$0;
    final Rect val$epicenter;

    public FragmentTransitionSupport$6(FragmentTransitionSupport this$0, Rect val$epicenter) {
        this.this$0 = this$0;
        this.val$epicenter = val$epicenter;
    }

    public Rect onGetEpicenter(Transition transition) {
        Rect rect = this.val$epicenter;
        return rect != null && !rect.isEmpty() ? this.val$epicenter : null;
    }
}
