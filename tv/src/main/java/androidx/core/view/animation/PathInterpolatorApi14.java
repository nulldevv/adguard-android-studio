package androidx.core.view.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

class PathInterpolatorApi14 implements Interpolator {
    private static final float PRECISION = 0.002F;
    private final float[] mX;
    private final float[] mY;

    public PathInterpolatorApi14(float amount, float amount2) {
        this(createQuad(amount, amount2));
    }

    public PathInterpolatorApi14(float amount, float amount2, float amount3, float amount4) {
        this(createCubic(amount, amount2, amount3, amount4));
    }

    public PathInterpolatorApi14(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int number = (int)(length / 0.002F);
        int number2 = number + 1;
        this.mX = new float[number2];
        this.mY = new float[number2];
        float[] values = new float[2];

        for (int index = 0; index < number2; index++) {
            pathMeasure.getPosTan(index * length / number, values, null);
            this.mX[index] = values[0];
            this.mY[index] = values[1];
        }
    }

    private static Path createCubic(float amount, float amount2, float amount3, float amount4) {
        Path path = new Path();
        path.moveTo(0.0F, 0.0F);
        path.cubicTo(amount, amount2, amount3, amount4, 1.0F, 1.0F);
        return path;
    }

    private static Path createQuad(float amount, float amount2) {
        Path path = new Path();
        path.moveTo(0.0F, 0.0F);
        path.quadTo(amount, amount2, 1.0F, 1.0F);
        return path;
    }

    public float getInterpolation(float amount) {
        if (amount <= 0.0F) {
            return 0.0F;
        } else if (amount >= 1.0F) {
            return 1.0F;
        } else {
            int number = this.mX.length - 1;
            int number2 = 0;

            while (number - number2 > 1) {
                int number3 = (number2 + number) / 2;
                if (amount < this.mX[number3]) {
                    number = number3;
                } else {
                    number2 = number3;
                }
            }

            float[] values = this.mX;
            float amount2 = values[number];
            float amount3 = values[number2];
            amount2 -= amount3;
            if (amount2 == 0.0F) {
                return this.mY[number2];
            } else {
                amount = (amount - amount3) / amount2;
                values = this.mY;
                amount3 = values[number2];
                return amount3 + amount * (values[number] - amount3);
            }
        }
    }
}
