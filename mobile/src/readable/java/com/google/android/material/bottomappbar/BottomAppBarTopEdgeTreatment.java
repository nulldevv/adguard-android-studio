package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75F;
    private float cradleVerticalOffset;
    private float fabCornerSize = -1.0F;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float fabMargin, float roundedCornerRadius, float amount) {
        this.fabMargin = fabMargin;
        this.roundedCornerRadius = roundedCornerRadius;
        this.setCradleVerticalOffset(amount);
        this.horizontalOffset = 0.0F;
    }

    public float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    public void getEdgePath(float amount, float amount2, float amount3, ShapePath shapePath) {
        float fabDiameter = this.fabDiameter;
        if (fabDiameter == 0.0F) {
            shapePath.lineTo(amount, 0.0F);
        } else {
            float amount4 = (this.fabMargin * 2.0F + fabDiameter) / 2.0F;
            float amount5 = amount3 * this.roundedCornerRadius;
            float fabMargin = amount2 + this.horizontalOffset;
            amount2 = this.cradleVerticalOffset * amount3 + (1.0F - amount3) * amount4;
            if (amount2 / amount4 >= 1.0F) {
                shapePath.lineTo(amount, 0.0F);
            } else {
                float fabCornerSize = this.fabCornerSize;
                float amount6 = fabCornerSize * amount3;
                boolean flag;
                if (fabCornerSize != -1.0F && !(Math.abs(fabCornerSize * 2.0F - fabDiameter) < 0.1F)) {
                    flag = false;
                } else {
                    flag = true;
                }

                if (!flag) {
                    amount3 = 1.75F;
                    amount2 = 0.0F;
                } else {
                    amount3 = 0.0F;
                }

                fabDiameter = amount4 + amount5;
                fabCornerSize = amount2 + amount5;
                float amount7 = (float)Math.sqrt(fabDiameter * fabDiameter - fabCornerSize * fabCornerSize);
                float fabMargin2 = fabMargin - amount7;
                fabDiameter = fabMargin + amount7;
                fabCornerSize = (float)Math.toDegrees(Math.atan(amount7 / fabCornerSize));
                amount3 = 90.0F - fabCornerSize + amount3;
                shapePath.lineTo(fabMargin2, 0.0F);
                amount7 = amount5 * 2.0F;
                shapePath.addArc(fabMargin2 - amount5, 0.0F, fabMargin2 + amount5, amount7, 270.0F, fabCornerSize);
                if (flag) {
                    shapePath.addArc(fabMargin - amount4, -amount4 - amount2, fabMargin + amount4, amount4 - amount2, 180.0F - amount3, amount3 * 2.0F - 180.0F);
                } else {
                    fabMargin2 = this.fabMargin;
                    amount2 = amount6 * 2.0F;
                    float amount8 = fabMargin - amount4;
                    shapePath.addArc(amount8, -(amount6 + fabMargin2), amount8 + (fabMargin2 + amount2), fabMargin2 + amount6, 180.0F - amount3, (amount3 * 2.0F - 180.0F) / 2.0F);
                    amount4 = fabMargin + amount4;
                    fabMargin = this.fabMargin;
                    shapePath.lineTo(amount4 - (fabMargin / 2.0F + amount6), fabMargin + amount6);
                    fabMargin = this.fabMargin;
                    shapePath.addArc(amount4 - (amount2 + fabMargin), -(amount6 + fabMargin), amount4, fabMargin + amount6, 90.0F, amount3 - 90.0F);
                }

                shapePath.addArc(fabDiameter - amount5, 0.0F, fabDiameter + amount5, amount7, 270.0F - fabCornerSize, fabCornerSize);
                shapePath.lineTo(amount, 0.0F);
            }
        }
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    public float getFabCradleMargin() {
        return this.fabMargin;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    public float getFabDiameter() {
        return this.fabDiameter;
    }

    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public void setCradleVerticalOffset(float cradleVerticalOffset2) {
        if (!(cradleVerticalOffset2 < 0.0F)) {
            this.cradleVerticalOffset = cradleVerticalOffset2;
        } else {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
    }

    public void setFabCornerSize(float fabCornerSize) {
        this.fabCornerSize = fabCornerSize;
    }

    public void setFabCradleMargin(float fabMargin) {
        this.fabMargin = fabMargin;
    }

    public void setFabCradleRoundedCornerRadius(float roundedCornerRadius) {
        this.roundedCornerRadius = roundedCornerRadius;
    }

    public void setFabDiameter(float fabDiameter) {
        this.fabDiameter = fabDiameter;
    }

    public void setHorizontalOffset(float horizontalOffset) {
        this.horizontalOffset = horizontalOffset;
    }
}
