package androidx.core.widget;

/** AutoScrollHelper.java */
class AutoScrollHelper$ScrollAnimationRunnable implements Runnable {
    final androidx.core.widget.AutoScrollHelper this$0;

    public AutoScrollHelper$ScrollAnimationRunnable(androidx.core.widget.AutoScrollHelper autoScrollHelper) {
        this.this$0 = autoScrollHelper;
    }

    public void run() {
        androidx.core.widget.AutoScrollHelper autoScrollHelper = this.this$0;
        boolean flag = autoScrollHelper.mAnimating;
        if (flag) {
            boolean flag2 = autoScrollHelper.mNeedsReset;
            if (!flag2) {
                androidx.core.widget.AutoScrollHelper autoScrollHelper2 = this.this$0;
                androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller = autoScrollHelper2.mScroller;
                boolean flag3 = clampedScroller.isFinished();
                if (flag3) {
                    androidx.core.widget.AutoScrollHelper autoScrollHelper3 = this.this$0;
                    autoScrollHelper3.mAnimating = false;
                    return;
                }
                androidx.core.widget.AutoScrollHelper autoScrollHelper4 = this.this$0;
                boolean flag4 = autoScrollHelper4.shouldAnimate();
                if (flag4) {
                    androidx.core.widget.AutoScrollHelper autoScrollHelper5 = this.this$0;
                    boolean flag5 = autoScrollHelper5.mNeedsCancel;
                    if (!flag5) {
                        clampedScroller.computeScrollDelta();
                        int value = clampedScroller.getDeltaX();
                        int value2 = clampedScroller.getDeltaY();
                        androidx.core.widget.AutoScrollHelper autoScrollHelper6 = this.this$0;
                        autoScrollHelper6.scrollTargetBy(value, value2);
                        androidx.core.widget.AutoScrollHelper autoScrollHelper7 = this.this$0;
                        android.view.View view = autoScrollHelper7.mTarget;
                        androidx.core.view.ViewCompat.postOnAnimation(view, (Runnable) this);
                        return;
                    }
                    autoScrollHelper5.mNeedsCancel = false;
                    autoScrollHelper5.cancelTargetTouch();
                    clampedScroller.computeScrollDelta();
                    int value3 = clampedScroller.getDeltaX();
                    int value4 = clampedScroller.getDeltaY();
                    androidx.core.widget.AutoScrollHelper autoScrollHelper8 = this.this$0;
                    autoScrollHelper8.scrollTargetBy(value3, value4);
                    androidx.core.widget.AutoScrollHelper autoScrollHelper9 = this.this$0;
                    android.view.View view2 = autoScrollHelper9.mTarget;
                    androidx.core.view.ViewCompat.postOnAnimation(view2, (Runnable) this);
                    return;
                }
                androidx.core.widget.AutoScrollHelper autoScrollHelper10 = this.this$0;
                autoScrollHelper10.mAnimating = false;
                return;
            }
            autoScrollHelper.mNeedsReset = false;
            androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller2 = autoScrollHelper.mScroller;
            clampedScroller2.start();
            androidx.core.widget.AutoScrollHelper autoScrollHelper11 = this.this$0;
            androidx.core.widget.AutoScrollHelper$ClampedScroller clampedScroller3 = autoScrollHelper11.mScroller;
            boolean flag6 = clampedScroller3.isFinished();
            if (flag6) {
                androidx.core.widget.AutoScrollHelper autoScrollHelper12 = this.this$0;
                autoScrollHelper12.mAnimating = false;
                return;
            }
            androidx.core.widget.AutoScrollHelper autoScrollHelper13 = this.this$0;
            boolean flag7 = autoScrollHelper13.shouldAnimate();
            if (flag7) {
                androidx.core.widget.AutoScrollHelper autoScrollHelper14 = this.this$0;
                boolean flag8 = autoScrollHelper14.mNeedsCancel;
                if (!flag8) {
                    clampedScroller3.computeScrollDelta();
                    int value5 = clampedScroller3.getDeltaX();
                    int value6 = clampedScroller3.getDeltaY();
                    androidx.core.widget.AutoScrollHelper autoScrollHelper15 = this.this$0;
                    autoScrollHelper15.scrollTargetBy(value5, value6);
                    androidx.core.widget.AutoScrollHelper autoScrollHelper16 = this.this$0;
                    android.view.View view3 = autoScrollHelper16.mTarget;
                    androidx.core.view.ViewCompat.postOnAnimation(view3, (Runnable) this);
                    return;
                }
                autoScrollHelper14.mNeedsCancel = false;
                autoScrollHelper14.cancelTargetTouch();
                clampedScroller3.computeScrollDelta();
                int value7 = clampedScroller3.getDeltaX();
                int value8 = clampedScroller3.getDeltaY();
                androidx.core.widget.AutoScrollHelper autoScrollHelper17 = this.this$0;
                autoScrollHelper17.scrollTargetBy(value7, value8);
                androidx.core.widget.AutoScrollHelper autoScrollHelper18 = this.this$0;
                android.view.View view4 = autoScrollHelper18.mTarget;
                androidx.core.view.ViewCompat.postOnAnimation(view4, (Runnable) this);
                return;
            }
            androidx.core.widget.AutoScrollHelper autoScrollHelper19 = this.this$0;
            autoScrollHelper19.mAnimating = false;
            return;
        }
    }
}
