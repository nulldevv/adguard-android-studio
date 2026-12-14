package com.google.android.material.shape;

/** MaterialShapeDrawable.java */
class MaterialShapeDrawable$2 implements com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator {
    final com.google.android.material.shape.MaterialShapeDrawable this$0;
    final float val$strokeInsetLength;

    public MaterialShapeDrawable$2(com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable, float value) {
        this.this$0 = materialShapeDrawable;
        this.val$strokeInsetLength = value;
    }

    public com.google.android.material.shape.CornerSize apply(com.google.android.material.shape.CornerSize cornerSize) {
        boolean flag = cornerSize instanceof com.google.android.material.shape.RelativeCornerSize;
        if (!flag) {
            float value = this.val$strokeInsetLength;
            com.google.android.material.shape.AdjustedCornerSize adjustedCornerSize = new com.google.android.material.shape.AdjustedCornerSize(value, cornerSize);
            return adjustedCornerSize;
        }
        return cornerSize;
    }
}
