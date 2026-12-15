package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R.id;

/** Visibility.java */
class Visibility$1 extends TransitionListenerAdapter {
    final Visibility this$0;
    final View val$finalOverlayView;
    final ViewGroup val$overlayHost;
    final View val$startView;

    public Visibility$1(Visibility this$0, ViewGroup val$overlayHost, View val$finalOverlayView, View val$startView) {
        this.this$0 = this$0;
        this.val$overlayHost = val$overlayHost;
        this.val$finalOverlayView = val$finalOverlayView;
        this.val$startView = val$startView;
    }

    public void onTransitionEnd(Transition transition) {
        this.val$startView.setTag(id.save_overlay_view, null);
        ViewGroupUtils.getOverlay(this.val$overlayHost).remove(this.val$finalOverlayView);
        transition.removeListener(this);
    }

    public void onTransitionPause(Transition transition) {
        ViewGroupUtils.getOverlay(this.val$overlayHost).remove(this.val$finalOverlayView);
    }

    public void onTransitionResume(Transition transition) {
        if (this.val$finalOverlayView.getParent() == null) {
            ViewGroupUtils.getOverlay(this.val$overlayHost).add(this.val$finalOverlayView);
        } else {
            this.this$0.cancel();
        }
    }
}
