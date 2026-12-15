package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import com.google.android.material.color.MaterialColors;

final class CircularDrawingDelegate extends DrawingDelegate {
    private float adjustedRadius;
    private int arcDirectionFactor = 1;
    private float displayedCornerRadius;
    private float displayedTrackThickness;

    public CircularDrawingDelegate(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
    }

    private void drawRoundedEnd(Canvas canvas, Paint paint, float amount, float amount2, float adjustedRadius) {
        canvas.save();
        canvas.rotate(adjustedRadius);
        adjustedRadius = this.adjustedRadius;
        amount /= 2.0F;
        canvas.drawRoundRect(new RectF(adjustedRadius - amount, amount2, adjustedRadius + amount, -amount2), amount2, amount2, paint);
        canvas.restore();
    }

    private int getSize() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = super.spec;
        return ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorSize + ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorInset * 2;
    }

    public void adjustCanvas(Canvas canvas, Rect rect, float amount) {
        float amount2 = (float)rect.width() / this.getPreferredWidth();
        float amount3 = (float)rect.height() / this.getPreferredHeight();
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = super.spec;
        float amount4 = ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorSize / 2.0F + ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorInset;
        canvas.translate(amount4 * amount2 + rect.left, amount4 * amount3 + rect.top);
        canvas.scale(amount2, amount3);
        canvas.rotate(-90.0F);
        amount2 = -amount4;
        canvas.clipRect(amount2, amount2, amount4, amount4);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec2 = super.spec;
        byte octet;
        if (((CircularProgressIndicatorSpec)baseProgressIndicatorSpec2).indicatorDirection == 0) {
            octet = 1;
        } else {
            octet = -1;
        }

        this.arcDirectionFactor = octet;
        this.displayedTrackThickness = ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec2).trackThickness * amount;
        this.displayedCornerRadius = ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec2).trackCornerRadius * amount;
        this.adjustedRadius = (((CircularProgressIndicatorSpec)baseProgressIndicatorSpec2).indicatorSize - ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec2).trackThickness) / 2.0F;
        if ((!super.drawable.isShowing() || ((CircularProgressIndicatorSpec)super.spec).showAnimationBehavior != 2)
            && (!super.drawable.isHiding() || ((CircularProgressIndicatorSpec)super.spec).hideAnimationBehavior != 1)) {
            if (super.drawable.isShowing() && ((CircularProgressIndicatorSpec)super.spec).showAnimationBehavior == 1
                || super.drawable.isHiding() && ((CircularProgressIndicatorSpec)super.spec).hideAnimationBehavior == 2) {
                this.adjustedRadius = this.adjustedRadius - (1.0F - amount) * ((CircularProgressIndicatorSpec)super.spec).trackThickness / 2.0F;
            }
        } else {
            this.adjustedRadius = this.adjustedRadius + (1.0F - amount) * ((CircularProgressIndicatorSpec)super.spec).trackThickness / 2.0F;
        }
    }

    public void fillIndicator(Canvas canvas, Paint paint, float adjustedRadius, float amount, int arcDirectionFactor) {
        if (adjustedRadius != amount) {
            paint.setStyle(Style.STROKE);
            paint.setStrokeCap(Cap.BUTT);
            paint.setAntiAlias(true);
            paint.setColor(arcDirectionFactor);
            paint.setStrokeWidth(this.displayedTrackThickness);
            arcDirectionFactor = this.arcDirectionFactor;
            float amount2 = adjustedRadius * 360.0F * arcDirectionFactor;
            if (amount >= adjustedRadius) {
                adjustedRadius = amount - adjustedRadius;
            } else {
                adjustedRadius = 1.0F + amount - adjustedRadius;
            }

            amount = adjustedRadius * 360.0F * arcDirectionFactor;
            adjustedRadius = this.adjustedRadius;
            canvas.drawArc(new RectF(-adjustedRadius, -adjustedRadius, adjustedRadius, adjustedRadius), amount2, amount, false, paint);
            if (this.displayedCornerRadius > 0.0F && Math.abs(amount) < 360.0F) {
                paint.setStyle(Style.FILL);
                this.drawRoundedEnd(canvas, paint, this.displayedTrackThickness, this.displayedCornerRadius, amount2);
                this.drawRoundedEnd(canvas, paint, this.displayedTrackThickness, this.displayedCornerRadius, amount2 + amount);
            }
        }
    }

    public void fillTrack(Canvas canvas, Paint paint) {
        int number = MaterialColors.compositeARGBWithAlpha(((CircularProgressIndicatorSpec)super.spec).trackColor, super.drawable.getAlpha());
        paint.setStyle(Style.STROKE);
        paint.setStrokeCap(Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(number);
        paint.setStrokeWidth(this.displayedTrackThickness);
        float adjustedRadius = this.adjustedRadius;
        canvas.drawArc(new RectF(-adjustedRadius, -adjustedRadius, adjustedRadius, adjustedRadius), 0.0F, 360.0F, false, paint);
    }

    public int getPreferredHeight() {
        return this.getSize();
    }

    public int getPreferredWidth() {
        return this.getSize();
    }
}
