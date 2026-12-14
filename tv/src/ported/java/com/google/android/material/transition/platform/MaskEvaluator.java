package com.google.android.material.transition.platform;

/** MaskEvaluator.java */
class MaskEvaluator {
    private com.google.android.material.shape.ShapeAppearanceModel currentShapeAppearanceModel;
    private final android.graphics.Path endPath;
    private final android.graphics.Path path;
    private final com.google.android.material.shape.ShapeAppearancePathProvider pathProvider;
    private final android.graphics.Path startPath;

    public MaskEvaluator() {
        android.graphics.Path path = new android.graphics.Path();
        this.path = path;
        android.graphics.Path path2 = new android.graphics.Path();
        this.startPath = path2;
        android.graphics.Path path3 = new android.graphics.Path();
        this.endPath = path3;
        com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider = com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
        this.pathProvider = shapeAppearancePathProvider;
    }

    public void clip(android.graphics.Canvas canvas) {
        android.graphics.Path path2 = this.path;
        canvas.clipPath(path2);
    }

    public void evaluate(float value, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2, android.graphics.RectF rectF, android.graphics.RectF rectF2, android.graphics.RectF rectF3, com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds progressThresholds) {
        float value2 = progressThresholds.getStart();
        float value3 = progressThresholds.getEnd();
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = com.google.android.material.transition.platform.TransitionUtils.lerp(shapeAppearanceModel, shapeAppearanceModel2, rectF, rectF3, value2, value3, value);
        this.currentShapeAppearanceModel = shapeAppearanceModel3;
        com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
        android.graphics.Path path = this.startPath;
        shapeAppearancePathProvider.calculatePath(shapeAppearanceModel3, 1.0f, rectF2, path);
        com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider2 = this.pathProvider;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel4 = this.currentShapeAppearanceModel;
        android.graphics.Path path2 = this.endPath;
        shapeAppearancePathProvider2.calculatePath(shapeAppearanceModel4, 1.0f, rectF3, path2);
        android.graphics.Path path3 = this.path;
        android.graphics.Path path4 = this.startPath;
        android.graphics.Path path5 = this.endPath;
        android.graphics.Path.Op item = android.graphics.Path.Op.UNION;
        path3.op(path4, path5, item);
    }

    public com.google.android.material.shape.ShapeAppearanceModel getCurrentShapeAppearanceModel() {
        return this.currentShapeAppearanceModel;
    }

    public android.graphics.Path getPath() {
        return this.path;
    }
}
