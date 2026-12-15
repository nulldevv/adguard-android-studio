package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar;
import androidx.constraintlayout.core.motion.utils.SplineSet$CoreSpline;
import androidx.constraintlayout.core.motion.utils.SplineSet$CustomSet;
import androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline;
import androidx.constraintlayout.core.motion.utils.SplineSet$Sort;
import java.text.DecimalFormat;
import java.util.Arrays;

public abstract class SplineSet {
    private static final String TAG = "SplineSet";
    private int count;
    protected CurveFit mCurveFit;
    protected int[] mTimePoints = new int[10];
    private String mType;
    protected float[] mValues = new float[10];

    public static SplineSet makeCustomSpline(String text, KeyFrameArray$CustomArray customArray) {
        return new SplineSet$CustomSet(text, customArray);
    }

    public static SplineSet makeCustomSplineSet(String text, KeyFrameArray$CustomVar customVar) {
        return new SplineSet$CustomSpline(text, customVar);
    }

    public static SplineSet makeSpline(String text, long number) {
        return new SplineSet$CoreSpline(text, number);
    }

    public float get(float amount) {
        return (float)this.mCurveFit.getPos(amount, 0);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float amount) {
        return (float)this.mCurveFit.getSlope(amount, 0);
    }

    public void setPoint(int number, float amount) {
        int[] mTimePoints = this.mTimePoints;
        if (mTimePoints.length < this.count + 1) {
            this.mTimePoints = Arrays.copyOf(mTimePoints, mTimePoints.length * 2);
            float[] mValues = this.mValues;
            this.mValues = Arrays.copyOf(mValues, mValues.length * 2);
        }

        mTimePoints = this.mTimePoints;
        int count = this.count;
        mTimePoints[count] = number;
        this.mValues[count] = amount;
        this.count = count + 1;
    }

    public void setProperty(TypedValues typedValues, float amount) {
        typedValues.setValue(TypedValues$Attributes.getId(this.mType), this.get(amount));
    }

    public void setType(String mType) {
        this.mType = mType;
    }

    public void setup(int number) {
        int count = this.count;
        if (count != 0) {
            SplineSet$Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, count - 1);
            int number2 = 1;
            int number3 = 1;

            while (number2 < this.count) {
                int[] mTimePoints = this.mTimePoints;
                count = number3;
                if (mTimePoints[number2 - 1] != mTimePoints[number2]) {
                    count = number3 + 1;
                }

                number2++;
                number3 = count;
            }

            double[] values = new double[number3];
            double[][] values2 = new double[number3][1];
            count = 0;

            for (int index = 0; count < this.count; count++) {
                if (count > 0) {
                    int[] mTimePoints2 = this.mTimePoints;
                    if (mTimePoints2[count] == mTimePoints2[count - 1]) {
                        continue;
                    }
                }

                values[index] = this.mTimePoints[count] * 0.01;
                values2[index][0] = this.mValues[count];
                index++;
            }

            this.mCurveFit = CurveFit.get(number, values, values2);
        }
    }

    public String toString() {
        String mType = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");

        for (int index = 0; index < this.count; index++) {
            StringBuilder builder = new StringBuilder();
            builder.append(mType);
            builder.append("[");
            builder.append(this.mTimePoints[index]);
            builder.append(" , ");
            builder.append(decimalFormat.format((double)this.mValues[index]));
            builder.append("] ");
            mType = builder.toString();
        }

        return mType;
    }
}
