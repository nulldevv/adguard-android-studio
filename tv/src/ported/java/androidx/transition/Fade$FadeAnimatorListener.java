package androidx.transition;

/** Fade.java */
class Fade$FadeAnimatorListener extends android.animation.AnimatorListenerAdapter {
    private boolean mLayerTypeChanged;
    private final android.view.View mView;

    public Fade$FadeAnimatorListener(android.view.View view) {
        super();
        this.mLayerTypeChanged = false;
        this.mView = view;
    }

    public void onAnimationEnd(android.animation.Animator animator) {
        android.view.View view = this.mView;
        androidx.transition.ViewUtils.setTransitionAlpha(view, 1.0f);
        boolean flag = this.mLayerTypeChanged;
        if (!flag) {
            return;
        }
        android.view.View view2 = this.mView;
        view2.setLayerType(0, (android.graphics.Paint) null);
    }

    public void onAnimationStart(android.animation.Animator animator) {
        android.view.View view = this.mView;
        boolean flag = androidx.core.view.ViewCompat.hasOverlappingRendering(view);
        if (!flag) {
            return;
        }
        android.view.View view2 = this.mView;
        int value = view2.getLayerType();
        if (value != 0) {
            return;
        }
        this.mLayerTypeChanged = true;
        android.view.View view3 = this.mView;
        view3.setLayerType(2, (android.graphics.Paint) null);
    }
}
