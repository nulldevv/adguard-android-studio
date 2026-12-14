package com.google.android.material.shape;

/** ShapePathModel.java */
public class ShapePathModel extends com.google.android.material.shape.ShapeAppearanceModel {
    public ShapePathModel() {
        super();
    }

    public void setAllCorners(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.topLeftCorner = cornerTreatment;
        this.topRightCorner = cornerTreatment;
        this.bottomRightCorner = cornerTreatment;
        this.bottomLeftCorner = cornerTreatment;
    }

    public void setAllEdges(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.leftEdge = edgeTreatment;
        this.topEdge = edgeTreatment;
        this.rightEdge = edgeTreatment;
        this.bottomEdge = edgeTreatment;
    }

    public void setBottomEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.bottomEdge = edgeTreatment;
    }

    public void setBottomLeftCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.bottomLeftCorner = cornerTreatment;
    }

    public void setBottomRightCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.bottomRightCorner = cornerTreatment;
    }

    public void setCornerTreatments(com.google.android.material.shape.CornerTreatment cornerTreatment, com.google.android.material.shape.CornerTreatment cornerTreatment2, com.google.android.material.shape.CornerTreatment cornerTreatment3, com.google.android.material.shape.CornerTreatment cornerTreatment4) {
        this.topLeftCorner = cornerTreatment;
        this.topRightCorner = cornerTreatment2;
        this.bottomRightCorner = cornerTreatment3;
        this.bottomLeftCorner = cornerTreatment4;
    }

    public void setEdgeTreatments(com.google.android.material.shape.EdgeTreatment edgeTreatment, com.google.android.material.shape.EdgeTreatment edgeTreatment2, com.google.android.material.shape.EdgeTreatment edgeTreatment3, com.google.android.material.shape.EdgeTreatment edgeTreatment4) {
        this.leftEdge = edgeTreatment;
        this.topEdge = edgeTreatment2;
        this.rightEdge = edgeTreatment3;
        this.bottomEdge = edgeTreatment4;
    }

    public void setLeftEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.leftEdge = edgeTreatment;
    }

    public void setRightEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.rightEdge = edgeTreatment;
    }

    public void setTopEdge(com.google.android.material.shape.EdgeTreatment edgeTreatment) {
        this.topEdge = edgeTreatment;
    }

    public void setTopLeftCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.topLeftCorner = cornerTreatment;
    }

    public void setTopRightCorner(com.google.android.material.shape.CornerTreatment cornerTreatment) {
        this.topRightCorner = cornerTreatment;
    }
}
