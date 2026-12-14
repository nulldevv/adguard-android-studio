package com.google.android.material.shape;

/** MaterialShapeDrawable.java */
class MaterialShapeDrawable$1 implements com.google.android.material.shape.ShapeAppearancePathProvider$PathListener {
    final com.google.android.material.shape.MaterialShapeDrawable this$0;

    public MaterialShapeDrawable$1(com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable) {
        this.this$0 = materialShapeDrawable;
    }

    public void onCornerPathCreated(com.google.android.material.shape.ShapePath shapePath, android.graphics.Matrix matrix, int value) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.this$0;
        java.util.BitSet bitSet = com.google.android.material.shape.MaterialShapeDrawable.access$000(materialShapeDrawable);
        boolean flag = shapePath.containsIncompatibleShadowOp();
        bitSet.set(value, flag);
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.this$0;
        com.google.android.material.shape.ShapePath$ShadowCompatOperation[] array = com.google.android.material.shape.MaterialShapeDrawable.access$100(materialShapeDrawable2);
        com.google.android.material.shape.ShapePath$ShadowCompatOperation shadowCompatOperation = shapePath.createShadowCompatOperation(matrix);
        array[value] = shadowCompatOperation;
    }

    public void onEdgePathCreated(com.google.android.material.shape.ShapePath shapePath, android.graphics.Matrix matrix, int value) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.this$0;
        java.util.BitSet bitSet = com.google.android.material.shape.MaterialShapeDrawable.access$000(materialShapeDrawable);
        int value2 = (value + 4);
        boolean flag = shapePath.containsIncompatibleShadowOp();
        bitSet.set(value2, flag);
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.this$0;
        com.google.android.material.shape.ShapePath$ShadowCompatOperation[] array = com.google.android.material.shape.MaterialShapeDrawable.access$200(materialShapeDrawable2);
        com.google.android.material.shape.ShapePath$ShadowCompatOperation shadowCompatOperation = shapePath.createShadowCompatOperation(matrix);
        array[value] = shadowCompatOperation;
    }
}
