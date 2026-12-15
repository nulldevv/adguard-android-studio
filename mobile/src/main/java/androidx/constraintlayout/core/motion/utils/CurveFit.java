package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.CurveFit$Constant;

public abstract class CurveFit {
    public static final int CONSTANT = 2;
    public static final int LINEAR = 1;
    public static final int SPLINE = 0;

    public static CurveFit get(int number, double[] values, double[][] values2) {
        if (values.length == 1) {
            number = 2;
        }

        if (number != 0) {
            return (CurveFit)(number != 2 ? new LinearCurveFit(values, values2) : new CurveFit$Constant(values[0], values2[0]));
        } else {
            return new MonotonicCurveFit(values, values2);
        }
    }

    public static CurveFit getArc(int[] indices, double[] values, double[][] values2) {
        return new ArcCurveFit(indices, values, values2);
    }

    public abstract double getPos(double amount, int number);

    public abstract void getPos(double amount, double[] values);

    public abstract void getPos(double amount, float[] values);

    public abstract double getSlope(double amount, int number);

    public abstract void getSlope(double amount, double[] values);

    public abstract double[] getTimePoints();
}
