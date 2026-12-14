package com.google.android.material.transformation;

/** ExpandableTransformationBehavior.java */
public abstract class ExpandableTransformationBehavior extends com.google.android.material.transformation.ExpandableBehavior {
    private android.animation.AnimatorSet currentAnimation;

    public ExpandableTransformationBehavior() {
        super();
    }

    public ExpandableTransformationBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static android.animation.AnimatorSet access$002(com.google.android.material.transformation.ExpandableTransformationBehavior expandableTransformationBehavior, android.animation.AnimatorSet animatorSet) {
        expandableTransformationBehavior.currentAnimation = animatorSet;
        return animatorSet;
    }

    public abstract android.animation.AnimatorSet onCreateExpandedStateChangeAnimation(android.view.View view, android.view.View view2, boolean flag, boolean flag2);

    public boolean onExpandedStateChange(android.view.View view, android.view.View view2, boolean flag, boolean flag2) {
        android.animation.AnimatorSet animatorSet = this.currentAnimation;
        if (animatorSet == null) {
            if (0 == 0) {
                android.animation.AnimatorSet animatorSet2 = this.onCreateExpandedStateChangeAnimation(view, view2, flag, false);
                this.currentAnimation = animatorSet2;
                com.google.android.material.transformation.ExpandableTransformationBehavior$1 item = new com.google.android.material.transformation.ExpandableTransformationBehavior$1(this);
                ((android.animation.Animator) animatorSet2).addListener((android.animation.Animator.AnimatorListener) item);
                android.animation.AnimatorSet animatorSet3 = this.currentAnimation;
                animatorSet3.start();
                if (flag2) {
                    return true;
                }
                android.animation.AnimatorSet animatorSet4 = this.currentAnimation;
                animatorSet4.end();
                return true;
            }
            animatorSet.cancel();
            android.animation.AnimatorSet animatorSet5 = this.onCreateExpandedStateChangeAnimation(view, view2, flag, false);
            this.currentAnimation = animatorSet5;
            com.google.android.material.transformation.ExpandableTransformationBehavior$1 item2 = new com.google.android.material.transformation.ExpandableTransformationBehavior$1(this);
            ((android.animation.Animator) animatorSet5).addListener((android.animation.Animator.AnimatorListener) item2);
            android.animation.AnimatorSet animatorSet6 = this.currentAnimation;
            animatorSet6.start();
            if (flag2) {
                return true;
            }
            android.animation.AnimatorSet animatorSet7 = this.currentAnimation;
            animatorSet7.end();
            return true;
        }
        if (1 == 0) {
            android.animation.AnimatorSet animatorSet8 = this.onCreateExpandedStateChangeAnimation(view, view2, flag, true);
            this.currentAnimation = animatorSet8;
            com.google.android.material.transformation.ExpandableTransformationBehavior$1 item3 = new com.google.android.material.transformation.ExpandableTransformationBehavior$1(this);
            ((android.animation.Animator) animatorSet8).addListener((android.animation.Animator.AnimatorListener) item3);
            android.animation.AnimatorSet animatorSet9 = this.currentAnimation;
            animatorSet9.start();
            if (flag2) {
                return true;
            }
            android.animation.AnimatorSet animatorSet10 = this.currentAnimation;
            animatorSet10.end();
            return true;
        }
        animatorSet.cancel();
        android.animation.AnimatorSet animatorSet11 = this.onCreateExpandedStateChangeAnimation(view, view2, flag, true);
        this.currentAnimation = animatorSet11;
        com.google.android.material.transformation.ExpandableTransformationBehavior$1 item4 = new com.google.android.material.transformation.ExpandableTransformationBehavior$1(this);
        ((android.animation.Animator) animatorSet11).addListener((android.animation.Animator.AnimatorListener) item4);
        android.animation.AnimatorSet animatorSet12 = this.currentAnimation;
        animatorSet12.start();
        if (flag2) {
            return true;
        }
        android.animation.AnimatorSet animatorSet13 = this.currentAnimation;
        animatorSet13.end();
        return true;
    }
}
