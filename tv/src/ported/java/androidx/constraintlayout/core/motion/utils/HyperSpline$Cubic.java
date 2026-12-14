package androidx.constraintlayout.core.motion.utils;

/** HyperSpline.java */
public class HyperSpline$Cubic {
    public static final double HALF = 0.5;
    public static final double THIRD = 0.3333333333333333;
    double mA;
    double mB;
    double mC;
    double mD;

    public HyperSpline$Cubic(double value, double value2, double value3, double value4) {
        this.mA = value;
        this.mB = value2;
        this.mC = value3;
        this.mD = value4;
    }

    public double eval(double value) {
        double value2 = this.mD;
        double value3 = (value2 * value);
        double value4 = this.mC;
        double value5 = (value3 + value4);
        double value6 = (value5 * value);
        double value7 = this.mB;
        double value8 = (value6 + value7);
        double value9 = (value8 * value);
        double value10 = this.mA;
        return (value9 + value10);
    }

    public double vel(double value) {
        double value2 = this.mD;
        double value3 = (value2 * 0.3333333333333333d);
        double value4 = (value3 * value);
        double value5 = this.mC;
        double value6 = (value5 * 0.5d);
        double value7 = (value4 + value6);
        double value8 = (value7 * value);
        double value9 = this.mB;
        return (value8 + value9);
    }
}
