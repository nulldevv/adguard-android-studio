package androidx.appcompat.graphics.drawable;

/** AnimatedStateListDrawableCompat.java */
class AnimatedStateListDrawableCompat$AnimationDrawableTransition extends androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition {
    private final android.animation.ObjectAnimator mAnim;
    private final boolean mHasReversibleFlag;

    public AnimatedStateListDrawableCompat$AnimationDrawableTransition(android.graphics.drawable.AnimationDrawable animationDrawable, boolean flag, boolean flag2) {
        super((androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$1) null);
        int value = animationDrawable.getNumberOfFrames();
        if (!flag) {
            if (!flag) {
                int value2 = (value + -1);
                androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator frameInterpolator = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator(animationDrawable, flag);
                int[] array = new int[] {0, value2};
                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofInt((Object) animationDrawable, "currentIndex", array);
                objectAnimator.setAutoCancel(true);
                int value3 = frameInterpolator.getTotalDuration();
                long value4 = (long) value3;
                objectAnimator.setDuration(value4);
                ((android.animation.Animator) objectAnimator).setInterpolator((android.animation.TimeInterpolator) frameInterpolator);
                this.mHasReversibleFlag = flag2;
                this.mAnim = objectAnimator;
                return;
            }
            androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator frameInterpolator2 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator(animationDrawable, flag);
            int[] array2 = new int[] {0, 0};
            android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofInt((Object) animationDrawable, "currentIndex", array2);
            objectAnimator2.setAutoCancel(true);
            int value5 = frameInterpolator2.getTotalDuration();
            long value6 = (long) value5;
            objectAnimator2.setDuration(value6);
            ((android.animation.Animator) objectAnimator2).setInterpolator((android.animation.TimeInterpolator) frameInterpolator2);
            this.mHasReversibleFlag = flag2;
            this.mAnim = objectAnimator2;
            return;
        }
        int value7 = (value + -1);
        if (!flag) {
            int value8 = (value + -1);
            androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator frameInterpolator3 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator(animationDrawable, flag);
            int[] array3 = new int[] {value7, value8};
            android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofInt((Object) animationDrawable, "currentIndex", array3);
            objectAnimator3.setAutoCancel(true);
            int value9 = frameInterpolator3.getTotalDuration();
            long value10 = (long) value9;
            objectAnimator3.setDuration(value10);
            ((android.animation.Animator) objectAnimator3).setInterpolator((android.animation.TimeInterpolator) frameInterpolator3);
            this.mHasReversibleFlag = flag2;
            this.mAnim = objectAnimator3;
            return;
        }
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator frameInterpolator4 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator(animationDrawable, flag);
        int[] array4 = new int[] {value7, 0};
        android.animation.ObjectAnimator objectAnimator4 = android.animation.ObjectAnimator.ofInt((Object) animationDrawable, "currentIndex", array4);
        objectAnimator4.setAutoCancel(true);
        int value11 = frameInterpolator4.getTotalDuration();
        long value12 = (long) value11;
        objectAnimator4.setDuration(value12);
        ((android.animation.Animator) objectAnimator4).setInterpolator((android.animation.TimeInterpolator) frameInterpolator4);
        this.mHasReversibleFlag = flag2;
        this.mAnim = objectAnimator4;
    }

    public boolean canReverse() {
        return this.mHasReversibleFlag;
    }

    public void reverse() {
        android.animation.ObjectAnimator objectAnimator = this.mAnim;
        ((android.animation.ValueAnimator) objectAnimator).reverse();
    }

    public void start() {
        android.animation.ObjectAnimator objectAnimator = this.mAnim;
        objectAnimator.start();
    }

    public void stop() {
        android.animation.ObjectAnimator objectAnimator = this.mAnim;
        ((android.animation.Animator) objectAnimator).cancel();
    }
}
