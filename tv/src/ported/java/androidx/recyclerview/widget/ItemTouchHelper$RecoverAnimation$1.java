package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$RecoverAnimation$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation this$0;

    public ItemTouchHelper$RecoverAnimation$1(androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation) {
        this.this$0 = recoverAnimation;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation = this.this$0;
        float value = valueAnimator.getAnimatedFraction();
        recoverAnimation.setFraction(value);
    }
}
