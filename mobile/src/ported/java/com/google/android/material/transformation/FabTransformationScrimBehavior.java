package com.google.android.material.transformation;

/** FabTransformationScrimBehavior.java */
public class FabTransformationScrimBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {
    public static final long COLLAPSE_DELAY = 0L;
    public static final long COLLAPSE_DURATION = 150L;
    public static final long EXPAND_DELAY = 75L;
    public static final long EXPAND_DURATION = 150L;
    private final com.google.android.material.animation.MotionTiming collapseTiming;
    private final com.google.android.material.animation.MotionTiming expandTiming;

    public FabTransformationScrimBehavior() {
        super();
        com.google.android.material.animation.MotionTiming motionTiming = new com.google.android.material.animation.MotionTiming(75L, 150L);
        this.expandTiming = motionTiming;
        com.google.android.material.animation.MotionTiming motionTiming2 = new com.google.android.material.animation.MotionTiming(0L, 150L);
        this.collapseTiming = motionTiming2;
    }

    public FabTransformationScrimBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        com.google.android.material.animation.MotionTiming motionTiming = new com.google.android.material.animation.MotionTiming(75L, 150L);
        this.expandTiming = motionTiming;
        com.google.android.material.animation.MotionTiming motionTiming2 = new com.google.android.material.animation.MotionTiming(0L, 150L);
        this.collapseTiming = motionTiming2;
    }

    private void createScrimAnimation(android.view.View view, boolean flag, boolean flag2, java.util.List list, java.util.List list2) {
        if (!flag) {
            com.google.android.material.animation.MotionTiming motionTiming = this.collapseTiming;
            if (!flag) {
                android.util.Property property = android.view.View.ALPHA;
                float[] array = new float[1];
                array[0] = 0.0f;
                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofFloat((Object) view, property, array);
                motionTiming.apply((android.animation.Animator) objectAnimator);
                list.add((Object) objectAnimator);
                return;
            }
            if (flag2) {
                android.util.Property property2 = android.view.View.ALPHA;
                float[] array2 = new float[1];
                array2[0] = 1.0f;
                android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofFloat((Object) view, property2, array2);
                motionTiming.apply((android.animation.Animator) objectAnimator2);
                list.add((Object) objectAnimator2);
                return;
            }
            view.setAlpha(0.0f);
            android.util.Property property3 = android.view.View.ALPHA;
            float[] array3 = new float[1];
            array3[0] = 1.0f;
            android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofFloat((Object) view, property3, array3);
            motionTiming.apply((android.animation.Animator) objectAnimator3);
            list.add((Object) objectAnimator3);
            return;
        }
        com.google.android.material.animation.MotionTiming motionTiming2 = this.expandTiming;
        if (!flag) {
            android.util.Property property4 = android.view.View.ALPHA;
            float[] array4 = new float[1];
            array4[0] = 0.0f;
            android.animation.ObjectAnimator objectAnimator4 = android.animation.ObjectAnimator.ofFloat((Object) view, property4, array4);
            motionTiming2.apply((android.animation.Animator) objectAnimator4);
            list.add((Object) objectAnimator4);
            return;
        }
        if (flag2) {
            android.util.Property property5 = android.view.View.ALPHA;
            float[] array5 = new float[1];
            array5[0] = 1.0f;
            android.animation.ObjectAnimator objectAnimator5 = android.animation.ObjectAnimator.ofFloat((Object) view, property5, array5);
            motionTiming2.apply((android.animation.Animator) objectAnimator5);
            list.add((Object) objectAnimator5);
            return;
        }
        view.setAlpha(0.0f);
        android.util.Property property6 = android.view.View.ALPHA;
        float[] array6 = new float[1];
        array6[0] = 1.0f;
        android.animation.ObjectAnimator objectAnimator6 = android.animation.ObjectAnimator.ofFloat((Object) view, property6, array6);
        motionTiming2.apply((android.animation.Animator) objectAnimator6);
        list.add((Object) objectAnimator6);
    }

    public boolean layoutDependsOn(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        return view2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton;
    }

    public android.animation.AnimatorSet onCreateExpandedStateChangeAnimation(android.view.View view, android.view.View view2, boolean flag, boolean flag2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.createScrimAnimation(view2, flag, flag2, (java.util.List) arrayList, (java.util.List) arrayList2);
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        com.google.android.material.animation.AnimatorSetCompat.playTogether(animatorSet, (java.util.List) arrayList);
        com.google.android.material.transformation.FabTransformationScrimBehavior$1 item = new com.google.android.material.transformation.FabTransformationScrimBehavior$1(this, flag, view2);
        ((android.animation.Animator) animatorSet).addListener((android.animation.Animator.AnimatorListener) item);
        return animatorSet;
    }

    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        return super.onTouchEvent(coordinatorLayout, view, motionEvent);
    }
}
