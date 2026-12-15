package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.Transition.EpicenterCallback;

/** FragmentTransitionCompat21.java */
class FragmentTransitionCompat21$1 extends EpicenterCallback {
    final FragmentTransitionCompat21 this$0;
    final Rect val$epicenter;

    public FragmentTransitionCompat21$1(FragmentTransitionCompat21 this$0, Rect val$epicenter) {
        this.this$0 = this$0;
        this.val$epicenter = val$epicenter;
    }

    public Rect onGetEpicenter(Transition transition) {
        return this.val$epicenter;
    }
}
