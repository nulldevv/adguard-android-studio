package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;

/** ChangeBounds.java */
class ChangeBounds$10 extends AnimatorListenerAdapter {
    final ChangeBounds this$0;
    final BitmapDrawable val$drawable;
    final ViewGroup val$sceneRoot;
    final float val$transitionAlpha;
    final View val$view;

    public ChangeBounds$10(ChangeBounds this$0, ViewGroup val$sceneRoot, BitmapDrawable val$drawable, View val$view, float val$transitionAlpha) {
        this.this$0 = this$0;
        this.val$sceneRoot = val$sceneRoot;
        this.val$drawable = val$drawable;
        this.val$view = val$view;
        this.val$transitionAlpha = val$transitionAlpha;
    }

    public void onAnimationEnd(Animator animator) {
        ViewUtils.getOverlay(this.val$sceneRoot).remove(this.val$drawable);
        ViewUtils.setTransitionAlpha(this.val$view, this.val$transitionAlpha);
    }
}
