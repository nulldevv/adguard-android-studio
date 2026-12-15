package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import android.graphics.Path.Op;
import com.google.android.material.shape.ShapeAppearancePathProvider$Lazy;
import com.google.android.material.shape.ShapeAppearancePathProvider$PathListener;
import com.google.android.material.shape.ShapeAppearancePathProvider$ShapeAppearancePathSpec;

public class ShapeAppearancePathProvider {
    private final Path boundsPath;
    private final Path cornerPath;
    private final ShapePath[] cornerPaths = new ShapePath[4];
    private final Matrix[] cornerTransforms = new Matrix[4];
    private boolean edgeIntersectionCheckEnabled;
    private final Path edgePath;
    private final Matrix[] edgeTransforms = new Matrix[4];
    private final Path overlappedEdgePath;
    private final PointF pointF = new PointF();
    private final float[] scratch;
    private final float[] scratch2;
    private final ShapePath shapePath;

    public ShapeAppearancePathProvider() {
        this.overlappedEdgePath = new Path();
        this.boundsPath = new Path();
        this.shapePath = new ShapePath();
        this.scratch = new float[2];
        this.scratch2 = new float[2];
        this.edgePath = new Path();
        this.cornerPath = new Path();
        this.edgeIntersectionCheckEnabled = true;

        for (int index = 0; index < 4; index++) {
            this.cornerPaths[index] = new ShapePath();
            this.cornerTransforms[index] = new Matrix();
            this.edgeTransforms[index] = new Matrix();
        }
    }

    private float angleOfEdge(int number) {
        return (number + 1) % 4 * 90;
    }

    private void appendCornerPath(ShapeAppearancePathProvider$ShapeAppearancePathSpec shapeAppearancePathSpec, int number) {
        this.scratch[0] = this.cornerPaths[number].getStartX();
        this.scratch[1] = this.cornerPaths[number].getStartY();
        this.cornerTransforms[number].mapPoints(this.scratch);
        if (number == 0) {
            Path path = shapeAppearancePathSpec.path;
            float[] scratch = this.scratch;
            path.moveTo(scratch[0], scratch[1]);
        } else {
            Path path2 = shapeAppearancePathSpec.path;
            float[] scratch2 = this.scratch;
            path2.lineTo(scratch2[0], scratch2[1]);
        }

        this.cornerPaths[number].applyToPath(this.cornerTransforms[number], shapeAppearancePathSpec.path);
        ShapeAppearancePathProvider$PathListener pathListener = shapeAppearancePathSpec.pathListener;
        if (pathListener != null) {
            pathListener.onCornerPathCreated(this.cornerPaths[number], this.cornerTransforms[number], number);
        }
    }

    private void appendEdgePath(ShapeAppearancePathProvider$ShapeAppearancePathSpec shapeAppearancePathSpec, int number) {
        int number2 = (number + 1) % 4;
        this.scratch[0] = this.cornerPaths[number].getEndX();
        this.scratch[1] = this.cornerPaths[number].getEndY();
        this.cornerTransforms[number].mapPoints(this.scratch);
        this.scratch2[0] = this.cornerPaths[number2].getStartX();
        this.scratch2[1] = this.cornerPaths[number2].getStartY();
        this.cornerTransforms[number2].mapPoints(this.scratch2);
        float[] scratch = this.scratch;
        float edgeCenterForIndex = scratch[0];
        float[] scratch2 = this.scratch2;
        float amount = Math.max((float)Math.hypot(edgeCenterForIndex - scratch2[0], scratch[1] - scratch2[1]) - 0.001F, 0.0F);
        edgeCenterForIndex = this.getEdgeCenterForIndex(shapeAppearancePathSpec.bounds, number);
        this.shapePath.reset(0.0F, 0.0F);
        EdgeTreatment edgeTreatmentForIndex = this.getEdgeTreatmentForIndex(number, shapeAppearancePathSpec.shapeAppearanceModel);
        edgeTreatmentForIndex.getEdgePath(amount, edgeCenterForIndex, shapeAppearancePathSpec.interpolation, this.shapePath);
        this.edgePath.reset();
        this.shapePath.applyToPath(this.edgeTransforms[number], this.edgePath);
        if (!this.edgeIntersectionCheckEnabled
            || !edgeTreatmentForIndex.forceIntersection() && !this.pathOverlapsCorner(this.edgePath, number) && !this.pathOverlapsCorner(this.edgePath, number2)) {
            this.shapePath.applyToPath(this.edgeTransforms[number], shapeAppearancePathSpec.path);
        } else {
            Path edgePath = this.edgePath;
            edgePath.op(edgePath, this.boundsPath, Op.DIFFERENCE);
            this.scratch[0] = this.shapePath.getStartX();
            this.scratch[1] = this.shapePath.getStartY();
            this.edgeTransforms[number].mapPoints(this.scratch);
            Path overlappedEdgePath = this.overlappedEdgePath;
            scratch2 = this.scratch;
            overlappedEdgePath.moveTo(scratch2[0], scratch2[1]);
            this.shapePath.applyToPath(this.edgeTransforms[number], this.overlappedEdgePath);
        }

        ShapeAppearancePathProvider$PathListener pathListener = shapeAppearancePathSpec.pathListener;
        if (pathListener != null) {
            pathListener.onEdgePathCreated(this.shapePath, this.edgeTransforms[number], number);
        }
    }

    private void getCoordinatesOfCorner(int number, RectF rectF, PointF pointF) {
        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    pointF.set(rectF.right, rectF.top);
                } else {
                    pointF.set(rectF.left, rectF.top);
                }
            } else {
                pointF.set(rectF.left, rectF.bottom);
            }
        } else {
            pointF.set(rectF.right, rectF.bottom);
        }
    }

    private CornerSize getCornerSizeForIndex(int number, ShapeAppearanceModel shapeAppearanceModel) {
        if (number != 1) {
            if (number != 2) {
                return number != 3 ? shapeAppearanceModel.getTopRightCornerSize() : shapeAppearanceModel.getTopLeftCornerSize();
            } else {
                return shapeAppearanceModel.getBottomLeftCornerSize();
            }
        } else {
            return shapeAppearanceModel.getBottomRightCornerSize();
        }
    }

    private CornerTreatment getCornerTreatmentForIndex(int number, ShapeAppearanceModel shapeAppearanceModel) {
        if (number != 1) {
            if (number != 2) {
                return number != 3 ? shapeAppearanceModel.getTopRightCorner() : shapeAppearanceModel.getTopLeftCorner();
            } else {
                return shapeAppearanceModel.getBottomLeftCorner();
            }
        } else {
            return shapeAppearanceModel.getBottomRightCorner();
        }
    }

    private float getEdgeCenterForIndex(RectF rectF, int number) {
        float[] scratch = this.scratch;
        ShapePath shapePath = this.cornerPaths[number];
        scratch[0] = shapePath.endX;
        scratch[1] = shapePath.endY;
        this.cornerTransforms[number].mapPoints(scratch);
        return number != 1 && number != 3 ? Math.abs(rectF.centerY() - this.scratch[1]) : Math.abs(rectF.centerX() - this.scratch[0]);
    }

    private EdgeTreatment getEdgeTreatmentForIndex(int number, ShapeAppearanceModel shapeAppearanceModel) {
        if (number != 1) {
            if (number != 2) {
                return number != 3 ? shapeAppearanceModel.getRightEdge() : shapeAppearanceModel.getTopEdge();
            } else {
                return shapeAppearanceModel.getLeftEdge();
            }
        } else {
            return shapeAppearanceModel.getBottomEdge();
        }
    }

    public static ShapeAppearancePathProvider getInstance() {
        return ShapeAppearancePathProvider$Lazy.INSTANCE;
    }

    private boolean pathOverlapsCorner(Path path, int number) {
        this.cornerPath.reset();
        this.cornerPaths[number].applyToPath(this.cornerTransforms[number], this.cornerPath);
        RectF rectF = new RectF();
        boolean flag = true;
        path.computeBounds(rectF, true);
        this.cornerPath.computeBounds(rectF, true);
        path.op(this.cornerPath, Op.INTERSECT);
        path.computeBounds(rectF, true);
        boolean flag2 = flag;
        if (rectF.isEmpty()) {
            if (rectF.width() > 1.0F && rectF.height() > 1.0F) {
                flag2 = flag;
            } else {
                flag2 = false;
            }
        }

        return flag2;
    }

    private void setCornerPathAndTransform(ShapeAppearancePathProvider$ShapeAppearancePathSpec shapeAppearancePathSpec, int number) {
        CornerSize cornerSizeForIndex = this.getCornerSizeForIndex(number, shapeAppearancePathSpec.shapeAppearanceModel);
        this.getCornerTreatmentForIndex(number, shapeAppearancePathSpec.shapeAppearanceModel).getCornerPath(this.cornerPaths[number], 90.0F, shapeAppearancePathSpec.interpolation, shapeAppearancePathSpec.bounds, cornerSizeForIndex);
        float amount = this.angleOfEdge(number);
        this.cornerTransforms[number].reset();
        this.getCoordinatesOfCorner(number, shapeAppearancePathSpec.bounds, this.pointF);
        Matrix matrix = this.cornerTransforms[number];
        PointF pointF = this.pointF;
        matrix.setTranslate(pointF.x, pointF.y);
        this.cornerTransforms[number].preRotate(amount);
    }

    private void setEdgePathAndTransform(int number) {
        this.scratch[0] = this.cornerPaths[number].getEndX();
        this.scratch[1] = this.cornerPaths[number].getEndY();
        this.cornerTransforms[number].mapPoints(this.scratch);
        float amount = this.angleOfEdge(number);
        this.edgeTransforms[number].reset();
        Matrix matrix = this.edgeTransforms[number];
        float[] scratch = this.scratch;
        matrix.setTranslate(scratch[0], scratch[1]);
        this.edgeTransforms[number].preRotate(amount);
    }

    public void calculatePath(ShapeAppearanceModel shapeAppearanceModel, float amount, RectF rectF, Path path) {
        this.calculatePath(shapeAppearanceModel, amount, rectF, null, path);
    }

    public void calculatePath(ShapeAppearanceModel shapeAppearanceModel, float amount, RectF rectF, ShapeAppearancePathProvider$PathListener pathListener, Path path) {
        path.rewind();
        this.overlappedEdgePath.rewind();
        this.boundsPath.rewind();
        this.boundsPath.addRect(rectF, Direction.CW);
        ShapeAppearancePathProvider$ShapeAppearancePathSpec shapeAppearancePathSpec = new ShapeAppearancePathProvider$ShapeAppearancePathSpec(shapeAppearanceModel, amount, rectF, pathListener, path);
        byte octet = 0;
        int number = 0;

        while (true) {
            int number2 = octet;
            if (number >= 4) {
                while (number2 < 4) {
                    this.appendCornerPath(shapeAppearancePathSpec, number2);
                    this.appendEdgePath(shapeAppearancePathSpec, number2);
                    number2++;
                }

                path.close();
                this.overlappedEdgePath.close();
                if (!this.overlappedEdgePath.isEmpty()) {
                    path.op(this.overlappedEdgePath, Op.UNION);
                }

                return;
            }

            this.setCornerPathAndTransform(shapeAppearancePathSpec, number);
            this.setEdgePathAndTransform(number);
            number++;
        }
    }

    public void setEdgeIntersectionCheckEnable(boolean edgeIntersectionCheckEnabled) {
        this.edgeIntersectionCheckEnabled = edgeIntersectionCheckEnabled;
    }
}
