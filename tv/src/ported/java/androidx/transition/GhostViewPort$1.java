package androidx.transition;

/** GhostViewPort.java */
class GhostViewPort$1 implements android.view.ViewTreeObserver.OnPreDrawListener {
    final androidx.transition.GhostViewPort this$0;

    public GhostViewPort$1(androidx.transition.GhostViewPort ghostViewPort) {
        this.this$0 = ghostViewPort;
    }

    public boolean onPreDraw() {
        androidx.transition.GhostViewPort ghostViewPort = this.this$0;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) ghostViewPort);
        androidx.transition.GhostViewPort ghostViewPort2 = this.this$0;
        android.view.ViewGroup viewGroup = ghostViewPort2.mStartParent;
        if (viewGroup == null) {
            return true;
        }
        android.view.View view = ghostViewPort2.mStartView;
        if (view == null) {
            return true;
        }
        viewGroup.endViewTransition(view);
        androidx.transition.GhostViewPort ghostViewPort3 = this.this$0;
        android.view.ViewGroup viewGroup2 = ghostViewPort3.mStartParent;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation((android.view.View) viewGroup2);
        androidx.transition.GhostViewPort ghostViewPort4 = this.this$0;
        ghostViewPort4.mStartParent = null;
        ghostViewPort4.mStartView = null;
        return true;
    }
}
