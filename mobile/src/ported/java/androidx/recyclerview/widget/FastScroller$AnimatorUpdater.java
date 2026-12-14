package androidx.recyclerview.widget;

/** FastScroller.java */
class FastScroller$AnimatorUpdater implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final androidx.recyclerview.widget.FastScroller this$0;

    public FastScroller$AnimatorUpdater(androidx.recyclerview.widget.FastScroller fastScroller) {
        this.this$0 = fastScroller;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        float value2 = (value * 255.0f);
        int value3 = (int) value2;
        androidx.recyclerview.widget.FastScroller fastScroller = this.this$0;
        android.graphics.drawable.StateListDrawable stateListDrawable = fastScroller.mVerticalThumbDrawable;
        ((android.graphics.drawable.Drawable) stateListDrawable).setAlpha(value3);
        androidx.recyclerview.widget.FastScroller fastScroller2 = this.this$0;
        android.graphics.drawable.Drawable drawable = fastScroller2.mVerticalTrackDrawable;
        drawable.setAlpha(value3);
        androidx.recyclerview.widget.FastScroller fastScroller3 = this.this$0;
        fastScroller3.requestRedraw();
    }
}
