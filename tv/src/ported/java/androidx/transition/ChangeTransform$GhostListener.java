package androidx.transition;

/** ChangeTransform.java */
class ChangeTransform$GhostListener extends androidx.transition.TransitionListenerAdapter {
    private androidx.transition.GhostView mGhostView;
    private android.view.View mView;

    public ChangeTransform$GhostListener(android.view.View view, androidx.transition.GhostView ghostView) {
        super();
        this.mView = view;
        this.mGhostView = ghostView;
    }

    public void onTransitionEnd(androidx.transition.Transition transition) {
        transition.removeListener((androidx.transition.Transition$TransitionListener) this);
        android.view.View view = this.mView;
        androidx.transition.GhostViewUtils.removeGhost(view);
        android.view.View view2 = this.mView;
        int value = androidx.transition.R.id.transition_transform;
        view2.setTag(value, (Object) null);
        android.view.View view3 = this.mView;
        int value2 = androidx.transition.R.id.parent_matrix;
        view3.setTag(value2, (Object) null);
    }

    public void onTransitionPause(androidx.transition.Transition transition) {
        androidx.transition.GhostView ghostView = this.mGhostView;
        ghostView.setVisibility(4);
    }

    public void onTransitionResume(androidx.transition.Transition transition) {
        androidx.transition.GhostView ghostView = this.mGhostView;
        ghostView.setVisibility(0);
    }
}
