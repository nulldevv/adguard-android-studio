package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.Theme;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import org.xmlpull.v1.XmlPullParser;

public class PathInterpolatorCompat implements Interpolator {
    public static final double EPSILON = 1.0E-5;
    public static final int MAX_NUM_POINTS = 3000;
    private static final float PRECISION = 0.002F;
    private float[] mX;
    private float[] mY;

    public PathInterpolatorCompat(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public PathInterpolatorCompat(Resources resources, Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArray = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, AndroidResources.STYLEABLE_PATH_INTERPOLATOR);
        this.parseInterpolatorFromTypeArray(typedArray, xmlPullParser);
        typedArray.recycle();
    }

    private void initCubic(float amount, float amount2, float amount3, float amount4) {
        Path path = new Path();
        path.moveTo(0.0F, 0.0F);
        path.cubicTo(amount, amount2, amount3, amount4, 1.0F, 1.0F);
        this.initPath(path);
    }

    private void initPath(Path path) {
        int number = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int number2 = Math.min(3000, (int)(length / 0.002F) + 1);
        if (number2 <= 0) {
            StringBuilder builder = new StringBuilder();
            builder.append("The Path has a invalid length ");
            builder.append(length);
            throw new IllegalArgumentException(builder.toString());
        } else {
            this.mX = new float[number2];
            this.mY = new float[number2];
            float[] values = new float[2];

            for (int index = 0; index < number2; index++) {
                pathMeasure.getPosTan(index * length / (number2 - 1), values, null);
                this.mX[index] = values[0];
                this.mY[index] = values[1];
            }

            if (!(Math.abs(this.mX[0]) > 1.0E-5) && !(Math.abs(this.mY[0]) > 1.0E-5)) {
                values = this.mX;
                int number3 = number2 - 1;
                if (!(Math.abs(values[number3] - 1.0F) > 1.0E-5) && !(Math.abs(this.mY[number3] - 1.0F) > 1.0E-5)) {
                    length = 0.0F;

                    for (int index2 = 0; number < number2; index2++) {
                        values = this.mX;
                        float amount = values[index2];
                        if (amount < length) {
                            StringBuilder builder2 = new StringBuilder();
                            builder2.append("The Path cannot loop back on itself, x :");
                            builder2.append(amount);
                            throw new IllegalArgumentException(builder2.toString());
                        }

                        values[number] = amount;
                        number++;
                        length = amount;
                    }

                    if (!pathMeasure.nextContour()) {
                        return;
                    }

                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
            }

            StringBuilder builder3 = new StringBuilder();
            builder3.append("The Path must start at (0,0) and end at (1,1) start: ");
            builder3.append(this.mX[0]);
            builder3.append(",");
            builder3.append(this.mY[0]);
            builder3.append(" end:");
            float[] values2 = this.mX;
            int number4 = number2 - 1;
            builder3.append(values2[number4]);
            builder3.append(",");
            builder3.append(this.mY[number4]);
            throw new IllegalArgumentException(builder3.toString());
        }
    }

    private void initQuad(float amount, float amount2) {
        Path path = new Path();
        path.moveTo(0.0F, 0.0F);
        path.quadTo(amount, amount2, 1.0F, 1.0F);
        this.initPath(path);
    }

    private void parseInterpolatorFromTypeArray(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (TypedArrayUtils.hasAttribute(xmlPullParser, "pathData")) {
            String namedString = TypedArrayUtils.getNamedString(typedArray, xmlPullParser, "pathData", 4);
            Path path = PathParser.createPathFromPathData(namedString);
            if (path == null) {
                StringBuilder builder = new StringBuilder();
                builder.append("The path is null, which is created from ");
                builder.append(namedString);
                throw new InflateException(builder.toString());
            }

            this.initPath(path);
        } else {
            if (!TypedArrayUtils.hasAttribute(xmlPullParser, "controlX1")) {
                throw new InflateException("pathInterpolator requires the controlX1 attribute");
            }

            if (!TypedArrayUtils.hasAttribute(xmlPullParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }

            float namedFloat = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "controlX1", 0, 0.0F);
            float namedFloat2 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "controlY1", 1, 0.0F);
            boolean flag = TypedArrayUtils.hasAttribute(xmlPullParser, "controlX2");
            if (flag != TypedArrayUtils.hasAttribute(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }

            if (!flag) {
                this.initQuad(namedFloat, namedFloat2);
            } else {
                this.initCubic(
                    namedFloat,
                    namedFloat2,
                    TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "controlX2", 2, 0.0F),
                    TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "controlY2", 3, 0.0F)
                );
            }
        }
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
