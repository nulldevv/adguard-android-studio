package androidx.constraintlayout.core.motion.utils;

/** Schlick.java */
public class Schlick extends androidx.constraintlayout.core.motion.utils.Easing {
    private static final boolean DEBUG = false;
    double eps;
    double mS;
    double mT;

    public Schlick(String text) {
        super();
        this.str = text;
        int value = text.indexOf(40);
        int value2 = text.indexOf(44, value);
        int value3 = (value + 1);
        String text2 = text.substring(value3, value2);
        String text3 = text2.trim();
        double value4 = Double.parseDouble(text3);
        this.mS = value4;
        int value5 = (value2 + 1);
        int value6 = text.indexOf(44, value5);
        String text4 = text.substring(value5, value6);
        String text5 = text4.trim();
        double value7 = Double.parseDouble(text5);
        this.mT = value7;
    }

    private double dfunc(double value) {
        double value2 = this.mT;
        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value3 >= 0) {
            double value4 = this.mS;
            double value5 = (value2 - 1.0d);
            double value6 = (value5 * value4);
            double value7 = (value2 - 1.0d);
            double value8 = (value6 * value7);
            double value9 = -value4;
            double value10 = (value2 - value);
            double value11 = (value9 * value10);
            double value12 = (value11 - value);
            double value13 = (value12 + 1.0d);
            double value14 = -value4;
            double value15 = (value2 - value);
            double value16 = (value14 * value15);
            double value17 = (value16 - value);
            double value18 = (value17 + 1.0d);
            double value19 = (value13 * value18);
            return (value8 / value19);
        }
        double value20 = this.mS;
        double value21 = (value20 * value2);
        double value22 = (value21 * value2);
        double value23 = (value2 - value);
        double value24 = (value23 * value20);
        double value25 = (value24 + value);
        double value26 = (value2 - value);
        double value27 = (value20 * value26);
        double value28 = (value27 + value);
        double value29 = (value25 * value28);
        return (value22 / value29);
    }

    private double func(double value) {
        double value2 = this.mT;
        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value3 >= 0) {
            double value4 = (1.0d - value2);
            double value5 = (value - 1.0d);
            double value6 = (value4 * value5);
            double value7 = (1.0d - value);
            double value8 = this.mS;
            double value9 = (value2 - value);
            double value10 = (value8 * value9);
            double value11 = (value7 - value10);
            return (value6 / value11);
        }
        double value12 = (value2 * value);
        double value13 = this.mS;
        double value14 = (value2 - value);
        double value15 = (value13 * value14);
        double value16 = (value + value15);
        return (value12 / value16);
    }

    public double get(double value) {
        return this.func(value);
    }

    public double getDiff(double value) {
        return this.dfunc(value);
    }
}
