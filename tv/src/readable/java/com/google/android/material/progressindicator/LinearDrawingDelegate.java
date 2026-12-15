package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import com.google.android.material.color.MaterialColors;

final class LinearDrawingDelegate extends DrawingDelegate {
    private float displayedCornerRadius;
    private Path displayedTrackPath;
    private float displayedTrackThickness;
    private float trackLength = 300.0F;

    public LinearDrawingDelegate(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
    }

    public void adjustCanvas(Canvas canvas, Rect rect, float amount) {
        this.trackLength = rect.width();
        float amount2 = ((LinearProgressIndicatorSpec)super.spec).trackThickness;
        canvas.translate(
            rect.left + rect.width() / 2.0F,
            rect.top + rect.height() / 2.0F + Math.max(0.0F, (rect.height() - ((LinearProgressIndicatorSpec)super.spec).trackThickness) / 2.0F)
        );
        if (((LinearProgressIndicatorSpec)super.spec).drawHorizontallyInverse) {
            canvas.scale(-1.0F, 1.0F);
        }

        if (super.drawable.isShowing() && ((LinearProgressIndicatorSpec)super.spec).showAnimationBehavior == 1
            || super.drawable.isHiding() && ((LinearProgressIndicatorSpec)super.spec).hideAnimationBehavior == 2) {
            canvas.scale(1.0F, -1.0F);
        }

        if (super.drawable.isShowing() || super.drawable.isHiding()) {
            canvas.translate(0.0F, ((LinearProgressIndicatorSpec)super.spec).trackThickness * (amount - 1.0F) / 2.0F);
        }

        float trackLength = this.trackLength;
        canvas.clipRect(-trackLength / 2.0F, -amount2 / 2.0F, trackLength / 2.0F, amount2 / 2.0F);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = super.spec;
        this.displayedTrackThickness = ((LinearProgressIndicatorSpec)baseProgressIndicatorSpec).trackThickness * amount;
        this.displayedCornerRadius = ((LinearProgressIndicatorSpec)baseProgressIndicatorSpec).trackCornerRadius * amount;
    }

    public void fillIndicator(Canvas canvas, Paint paint, float displayedCornerRadius, float amount, int number) {
        if (displayedCornerRadius != amount) {
            float trackLength = this.trackLength;
            float amount2 = -trackLength / 2.0F;
            float displayedCornerRadius2 = this.displayedCornerRadius;
            paint.setStyle(Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(number);
            canvas.save();
            canvas.clipPath(this.displayedTrackPath);
            float displayedTrackThickness = this.displayedTrackThickness;
            RectF rectF = new RectF(displayedCornerRadius * trackLength + amount2 - displayedCornerRadius2 * 2.0F, -displayedTrackThickness / 2.0F, amount2 + amount * trackLength, displayedTrackThickness / 2.0F);
            displayedCornerRadius = this.displayedCornerRadius;
            canvas.drawRoundRect(rectF, displayedCornerRadius, displayedCornerRadius, paint);
            canvas.restore();
        }
    }

    public void fillTrack(Canvas canvas, Paint paint) {
        int number = MaterialColors.compositeARGBWithAlpha(((LinearProgressIndicatorSpec)super.spec).trackColor, super.drawable.getAlpha());
        paint.setStyle(Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(number);
        Path path = new Path();
        this.displayedTrackPath = path;
        float trackLength = this.trackLength;
        float displayedCornerRadius = -trackLength / 2.0F;
        float displayedTrackThickness = this.displayedTrackThickness;
        RectF rectF = new RectF(displayedCornerRadius, -displayedTrackThickness / 2.0F, trackLength / 2.0F, displayedTrackThickness / 2.0F);
        displayedCornerRadius = this.displayedCornerRadius;
        path.addRoundRect(rectF, displayedCornerRadius, displayedCornerRadius, Direction.CCW);
        canvas.drawPath(this.displayedTrackPath, paint);
    }

    public int getPreferredHeight() {
        return ((LinearProgressIndicatorSpec)super.spec).trackThickness;
    }

    public int getPreferredWidth() {
        return -1;
    }
}
