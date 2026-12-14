package com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$2 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final com.google.android.material.bottomsheet.BottomSheetBehavior this$0;

    public BottomSheetBehavior$2(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior) {
        this.this$0 = bottomSheetBehavior;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = this.this$0;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = com.google.android.material.bottomsheet.BottomSheetBehavior.access$200(bottomSheetBehavior);
        if (materialShapeDrawable == null) {
            return;
        }
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = this.this$0;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = com.google.android.material.bottomsheet.BottomSheetBehavior.access$200(bottomSheetBehavior2);
        materialShapeDrawable2.setInterpolation(value);
    }
}
