package com.google.android.material.shape;

/** ShapeAppearanceModel.java */
public final class ShapeAppearanceModel$Builder {
    private com.google.android.material.shape.EdgeTreatment bottomEdge;
    private com.google.android.material.shape.CornerTreatment bottomLeftCorner;
    private com.google.android.material.shape.CornerSize bottomLeftCornerSize;
    private com.google.android.material.shape.CornerTreatment bottomRightCorner;
    private com.google.android.material.shape.CornerSize bottomRightCornerSize;
    private com.google.android.material.shape.EdgeTreatment leftEdge;
    private com.google.android.material.shape.EdgeTreatment rightEdge;
    private com.google.android.material.shape.EdgeTreatment topEdge;
    private com.google.android.material.shape.CornerTreatment topLeftCorner;
    private com.google.android.material.shape.CornerSize topLeftCornerSize;
    private com.google.android.material.shape.CornerTreatment topRightCorner;
    private com.google.android.material.shape.CornerSize topRightCornerSize;

    public ShapeAppearanceModel$Builder() {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.topLeftCorner = cornerTreatment;
        com.google.android.material.shape.CornerTreatment cornerTreatment2 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.topRightCorner = cornerTreatment2;
        com.google.android.material.shape.CornerTreatment cornerTreatment3 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomRightCorner = cornerTreatment3;
        com.google.android.material.shape.CornerTreatment cornerTreatment4 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomLeftCorner = cornerTreatment4;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.topLeftCornerSize = absoluteCornerSize;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize2 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.topRightCornerSize = absoluteCornerSize2;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize3 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.bottomRightCornerSize = absoluteCornerSize3;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize4 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.bottomLeftCornerSize = absoluteCornerSize4;
        com.google.android.material.shape.EdgeTreatment edgeTreatment = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.topEdge = edgeTreatment;
        com.google.android.material.shape.EdgeTreatment edgeTreatment2 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.rightEdge = edgeTreatment2;
        com.google.android.material.shape.EdgeTreatment edgeTreatment3 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.bottomEdge = edgeTreatment3;
        com.google.android.material.shape.EdgeTreatment edgeTreatment4 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.leftEdge = edgeTreatment4;
    }

    public ShapeAppearanceModel$Builder(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.topLeftCorner = cornerTreatment;
        com.google.android.material.shape.CornerTreatment cornerTreatment2 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.topRightCorner = cornerTreatment2;
        com.google.android.material.shape.CornerTreatment cornerTreatment3 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomRightCorner = cornerTreatment3;
        com.google.android.material.shape.CornerTreatment cornerTreatment4 = com.google.android.material.shape.MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomLeftCorner = cornerTreatment4;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.topLeftCornerSize = absoluteCornerSize;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize2 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.topRightCornerSize = absoluteCornerSize2;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize3 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.bottomRightCornerSize = absoluteCornerSize3;
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize4 = new com.google.android.material.shape.AbsoluteCornerSize(0.0f);
        this.bottomLeftCornerSize = absoluteCornerSize4;
        com.google.android.material.shape.EdgeTreatment edgeTreatment = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.topEdge = edgeTreatment;
        com.google.android.material.shape.EdgeTreatment edgeTreatment2 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.rightEdge = edgeTreatment2;
        com.google.android.material.shape.EdgeTreatment edgeTreatment3 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.bottomEdge = edgeTreatment3;
        com.google.android.material.shape.EdgeTreatment edgeTreatment4 = com.google.android.material.shape.MaterialShapeUtils.createDefaultEdgeTreatment();
        this.leftEdge = edgeTreatment4;
        com.google.android.material.shape.CornerTreatment cornerTreatment5 = shapeAppearanceModel.topLeftCorner;
        this.topLeftCorner = cornerTreatment5;
        com.google.android.material.shape.CornerTreatment cornerTreatment6 = shapeAppearanceModel.topRightCorner;
        this.topRightCorner = cornerTreatment6;
        com.google.android.material.shape.CornerTreatment cornerTreatment7 = shapeAppearanceModel.bottomRightCorner;
        this.bottomRightCorner = cornerTreatment7;
        com.google.android.material.shape.CornerTreatment cornerTreatment8 = shapeAppearanceModel.bottomLeftCorner;
        this.bottomLeftCorner = cornerTreatment8;
        com.google.android.material.shape.CornerSize cornerSize = shapeAppearanceModel.topLeftCornerSize;
        this.topLeftCornerSize = cornerSize;
        com.google.android.material.shape.CornerSize cornerSize2 = shapeAppearanceModel.topRightCornerSize;
        this.topRightCornerSize = cornerSize2;
        com.google.android.material.shape.CornerSize cornerSize3 = shapeAppearanceModel.bottomRightCornerSize;
        this.bottomRightCornerSize = cornerSize3;
        com.google.android.material.shape.CornerSize cornerSize4 = shapeAppearanceModel.bottomLeftCornerSize;
        this.bottomLeftCornerSize = cornerSize4;
        com.google.android.material.shape.EdgeTreatment edgeTreatment5 = shapeAppearanceModel.topEdge;
        this.topEdge = edgeTreatment5;
        com.google.android.material.shape.EdgeTreatment edgeTreatment6 = shapeAppearanceModel.rightEdge;
        this.rightEdge = edgeTreatment6;
        com.google.android.material.shape.EdgeTreatment edgeTreatment7 = shapeAppearanceModel.bottomEdge;
        this.bottomEdge = edgeTreatment7;
        com.google.android.material.shape.EdgeTreatment edgeTreatment8 = shapeAppearanceModel.leftEdge;
        this.leftEdge = edgeTreatment8;
    }

    public static com.google.android.material.shape.CornerTreatment access$100(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.topLeftCorner;
    }

    public static com.google.android.material.shape.EdgeTreatment access$1000(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.rightEdge;
    }

    public static com.google.android.material.shape.EdgeTreatment access$1100(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.bottomEdge;
    }

    public static com.google.android.material.shape.EdgeTreatment access$1200(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.leftEdge;
    }

    public static com.google.android.material.shape.CornerTreatment access$200(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.topRightCorner;
    }

    public static com.google.android.material.shape.CornerTreatment access$300(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.bottomRightCorner;
    }

    public static com.google.android.material.shape.CornerTreatment access$400(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.bottomLeftCorner;
    }

    public static com.google.android.material.shape.CornerSize access$500(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.topLeftCornerSize;
    }

    public static com.google.android.material.shape.CornerSize access$600(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.topRightCornerSize;
    }

    public static com.google.android.material.shape.CornerSize access$700(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.bottomRightCornerSize;
    }

    public static com.google.android.material.shape.CornerSize access$800(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.bottomLeftCornerSize;
    }

    public static com.google.android.material.shape.EdgeTreatment access$900(com.google.android.material.shape.ShapeAppearanceModel$Builder builder) {
        return builder.topEdge;
    }

    private static float compatCornerTreatmentSize(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        boolean flag = cornerTreatment instanceof com.google.android.material.shape.RoundedCornerTreatment;
        if (!flag) {
            boolean flag2 = cornerTreatment instanceof com.google.android.material.shape.CutCornerTreatment;
            if (!flag2) {
                return -1.0f;
            }
            com.google.android.material.shape.CutCornerTreatment cutCornerTreatment = (com.google.android.material.shape.CutCornerTreatment) cornerTreatment;
            return cutCornerTreatment.size;
        }
        com.google.android.material.shape.RoundedCornerTreatment roundedCornerTreatment = (com.google.android.material.shape.RoundedCornerTreatment) cornerTreatment;
        return roundedCornerTreatment.radius;
    }

    public com.google.android.material.shape.ShapeAppearanceModel build() {
        return new com.google.android.material.shape.ShapeAppearanceModel(this, (com.google.android.material.shape.ShapeAppearanceModel$1) null);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setAllCornerSizes(float value) {
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopLeftCornerSize(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder2 = builder.setTopRightCornerSize(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder3 = builder2.setBottomRightCornerSize(value);
        return builder3.setBottomLeftCornerSize(value);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setAllCornerSizes(com.google.android.material.shape.CornerSize cornerSize) {
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopLeftCornerSize(cornerSize);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder2 = builder.setTopRightCornerSize(cornerSize);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder3 = builder2.setBottomRightCornerSize(cornerSize);
        return builder3.setBottomLeftCornerSize(cornerSize);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setAllCorners(int value, float value2) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setAllCorners(cornerTreatment);
        return builder.setAllCornerSizes(value2);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setAllCorners(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopLeftCorner(cornerTreatment);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder2 = builder.setTopRightCorner(cornerTreatment);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder3 = builder2.setBottomRightCorner(cornerTreatment);
        return builder3.setBottomLeftCorner(cornerTreatment);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setAllEdges(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setLeftEdge(edgeTreatment);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder2 = builder.setTopEdge(edgeTreatment);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder3 = builder2.setRightEdge(edgeTreatment);
        return builder3.setBottomEdge(edgeTreatment);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.bottomEdge = edgeTreatment;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomLeftCorner(int value, float value2) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setBottomLeftCorner(cornerTreatment);
        return builder.setBottomLeftCornerSize(value2);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomLeftCorner(int value, com.google.android.material.shape.CornerSize cornerSize) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setBottomLeftCorner(cornerTreatment);
        return builder.setBottomLeftCornerSize(cornerSize);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomLeftCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.bottomLeftCorner = cornerTreatment;
        float value = com.google.android.material.shape.ShapeAppearanceModel$Builder.compatCornerTreatmentSize(cornerTreatment);
        int value2 = (value == -1.0f ? 0 : value > -1.0f ? 1 : -1);
        if (value2 == 0) {
            return this;
        }
        this.setBottomLeftCornerSize(value);
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomLeftCornerSize(float value) {
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(value);
        this.bottomLeftCornerSize = absoluteCornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomLeftCornerSize(com.google.android.material.shape.CornerSize cornerSize) {
        this.bottomLeftCornerSize = cornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomRightCorner(int value, float value2) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setBottomRightCorner(cornerTreatment);
        return builder.setBottomRightCornerSize(value2);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomRightCorner(int value, com.google.android.material.shape.CornerSize cornerSize) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setBottomRightCorner(cornerTreatment);
        return builder.setBottomRightCornerSize(cornerSize);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomRightCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.bottomRightCorner = cornerTreatment;
        float value = com.google.android.material.shape.ShapeAppearanceModel$Builder.compatCornerTreatmentSize(cornerTreatment);
        int value2 = (value == -1.0f ? 0 : value > -1.0f ? 1 : -1);
        if (value2 == 0) {
            return this;
        }
        this.setBottomRightCornerSize(value);
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomRightCornerSize(float value) {
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(value);
        this.bottomRightCornerSize = absoluteCornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setBottomRightCornerSize(com.google.android.material.shape.CornerSize cornerSize) {
        this.bottomRightCornerSize = cornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setLeftEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.leftEdge = edgeTreatment;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setRightEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.rightEdge = edgeTreatment;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.topEdge = edgeTreatment;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopLeftCorner(int value, float value2) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopLeftCorner(cornerTreatment);
        return builder.setTopLeftCornerSize(value2);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopLeftCorner(int value, com.google.android.material.shape.CornerSize cornerSize) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopLeftCorner(cornerTreatment);
        return builder.setTopLeftCornerSize(cornerSize);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopLeftCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.topLeftCorner = cornerTreatment;
        float value = com.google.android.material.shape.ShapeAppearanceModel$Builder.compatCornerTreatmentSize(cornerTreatment);
        int value2 = (value == -1.0f ? 0 : value > -1.0f ? 1 : -1);
        if (value2 == 0) {
            return this;
        }
        this.setTopLeftCornerSize(value);
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopLeftCornerSize(float value) {
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(value);
        this.topLeftCornerSize = absoluteCornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopLeftCornerSize(com.google.android.material.shape.CornerSize cornerSize) {
        this.topLeftCornerSize = cornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopRightCorner(int value, float value2) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopRightCorner(cornerTreatment);
        return builder.setTopRightCornerSize(value2);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopRightCorner(int value, com.google.android.material.shape.CornerSize cornerSize) {
        com.google.android.material.shape.CornerTreatment cornerTreatment = com.google.android.material.shape.MaterialShapeUtils.createCornerTreatment(value);
        com.google.android.material.shape.ShapeAppearanceModel$Builder builder = this.setTopRightCorner(cornerTreatment);
        return builder.setTopRightCornerSize(cornerSize);
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopRightCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.topRightCorner = cornerTreatment;
        float value = com.google.android.material.shape.ShapeAppearanceModel$Builder.compatCornerTreatmentSize(cornerTreatment);
        int value2 = (value == -1.0f ? 0 : value > -1.0f ? 1 : -1);
        if (value2 == 0) {
            return this;
        }
        this.setTopRightCornerSize(value);
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopRightCornerSize(float value) {
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(value);
        this.topRightCornerSize = absoluteCornerSize;
        return this;
    }

    public com.google.android.material.shape.ShapeAppearanceModel$Builder setTopRightCornerSize(com.google.android.material.shape.CornerSize cornerSize) {
        this.topRightCornerSize = cornerSize;
        return this;
    }
}
