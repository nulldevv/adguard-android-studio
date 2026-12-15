package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic;

public class HyperSpline {
    double[][] mCtl;
    HyperSpline$Cubic[][] mCurve;
    double[] mCurveLength;
    int mDimensionality;
    int mPoints;
    double mTotalLength;

    public HyperSpline() {
    }

    public HyperSpline(double[][] values) {
        this.setup(values);
    }

    public static HyperSpline$Cubic[] calcNaturalCubic(int number, double[] values) {
        double[] values2 = new double[number];
        double[] values3 = new double[number];
        double[] values4 = new double[number];
        int number2 = number - 1;
        byte octet = 0;
        values2[0] = 0.5;
        int number3 = 1;

        for (int index = 1; index < number2; index++) {
            values2[index] = 1.0 / (4.0 - values2[index - 1]);
        }

        int number4 = number - 2;
        values2[number2] = 1.0 / (2.0 - values2[number4]);
        values3[0] = (values[1] - values[0]) * 3.0 * values2[0];
        number = number3;

        while (number < number2) {
            number3 = number + 1;
            double amount = values[number3];
            int number5 = number - 1;
            values3[number] = ((amount - values[number5]) * 3.0 - values3[number5]) * values2[number];
            number = number3;
        }

        double amount2 = ((values[number2] - values[number4]) * 3.0 - values3[number4]) * values2[number2];
        values3[number2] = amount2;
        values4[number2] = amount2;

        for (int index2 = number4; index2 >= 0; index2--) {
            values4[index2] = values3[index2] - values2[index2] * values4[index2 + 1];
        }

        HyperSpline$Cubic[] values5 = new HyperSpline$Cubic[number2];
        number = octet;

        while (number < number2) {
            double amount3 = values[number];
            double amount4 = (float)amount3;
            amount2 = values4[number];
            number4 = number + 1;
            double amount5 = values[number4];
            double amount6 = values4[number4];
            values5[number] = new HyperSpline$Cubic(amount4, amount2, (amount5 - amount3) * 3.0 - amount2 * 2.0 - amount6, (amount3 - amount5) * 2.0 + amount2 + amount6);
            number = number4;
        }

        return values5;
    }

    public double approxLength(HyperSpline$Cubic[] values) {
        int number = values.length;
        double[] values2 = new double[values.length];
        double amount = 0.0;
        double amount2 = 0.0;
        double amount3 = 0.0;

        while (true) {
            number = 0;
            byte octet = 0;
            double amount4 = amount;
            if (!(amount2 < 1.0)) {
                while (number < values.length) {
                    double amount5 = values2[number];
                    amount2 = values[number].eval(1.0);
                    values2[number] = amount2;
                    amount2 = amount5 - amount2;
                    amount4 += amount2 * amount2;
                    number++;
                }

                return amount3 + Math.sqrt(amount4);
            }

            amount4 = 0.0;

            for (int index = octet; index < values.length; index++) {
                double amount6 = values2[index];
                double amount7 = values[index].eval(amount2);
                values2[index] = amount7;
                amount7 = amount6 - amount7;
                amount4 += amount7 * amount7;
            }

            double amount8 = amount3;
            if (amount2 > 0.0) {
                amount8 = amount3 + Math.sqrt(amount4);
            }

            amount2 += 0.1;
            amount3 = amount8;
        }
    }

    public double getPos(double amount, int number) {
        amount *= this.mTotalLength;
        int number2 = 0;

        double[] mCurveLength;
        while (true) {
            mCurveLength = this.mCurveLength;
            if (number2 >= mCurveLength.length - 1) {
                break;
            }

            double amount2 = mCurveLength[number2];
            if (!(amount2 < amount)) {
                break;
            }

            amount -= amount2;
            number2++;
        }

        return this.mCurve[number][number2].eval(amount / mCurveLength[number2]);
    }

    public void getPos(double amount, double[] values) {
        amount *= this.mTotalLength;
        byte octet = 0;
        int number = 0;

        int number2;
        while (true) {
            double[] mCurveLength = this.mCurveLength;
            number2 = octet;
            if (number >= mCurveLength.length - 1) {
                break;
            }

            double amount2 = mCurveLength[number];
            number2 = octet;
            if (!(amount2 < amount)) {
                break;
            }

            amount -= amount2;
            number++;
        }

        while (number2 < values.length) {
            values[number2] = this.mCurve[number2][number].eval(amount / this.mCurveLength[number]);
            number2++;
        }
    }

    public void getPos(double amount, float[] values) {
        amount *= this.mTotalLength;
        byte octet = 0;
        int number = 0;

        int number2;
        while (true) {
            double[] mCurveLength = this.mCurveLength;
            number2 = octet;
            if (number >= mCurveLength.length - 1) {
                break;
            }

            double amount2 = mCurveLength[number];
            number2 = octet;
            if (!(amount2 < amount)) {
                break;
            }

            amount -= amount2;
            number++;
        }

        while (number2 < values.length) {
            values[number2] = (float)this.mCurve[number2][number].eval(amount / this.mCurveLength[number]);
            number2++;
        }
    }

    public void getVelocity(double amount, double[] values) {
        amount *= this.mTotalLength;
        byte octet = 0;
        int number = 0;

        int number2;
        while (true) {
            double[] mCurveLength = this.mCurveLength;
            number2 = octet;
            if (number >= mCurveLength.length - 1) {
                break;
            }

            double amount2 = mCurveLength[number];
            number2 = octet;
            if (!(amount2 < amount)) {
                break;
            }

            amount -= amount2;
            number++;
        }

        while (number2 < values.length) {
            values[number2] = this.mCurve[number2][number].vel(amount / this.mCurveLength[number]);
            number2++;
        }
    }

    public void setup(double[][] values) {
        int mDimensionality = values[0].length;
        this.mDimensionality = mDimensionality;
        int number = values.length;
        this.mPoints = number;
        this.mCtl = new double[mDimensionality][number];
        this.mCurve = new HyperSpline$Cubic[this.mDimensionality][];

        for (int index = 0; index < this.mDimensionality; index++) {
            for (int index2 = 0; index2 < this.mPoints; index2++) {
                this.mCtl[index][index2] = values[index2][index];
            }
        }

        number = 0;

        while (true) {
            mDimensionality = this.mDimensionality;
            if (number >= mDimensionality) {
                this.mCurveLength = new double[this.mPoints - 1];
                this.mTotalLength = 0.0;
                HyperSpline$Cubic[] values2 = new HyperSpline$Cubic[mDimensionality];

                for (int index3 = 0; index3 < this.mCurveLength.length; index3++) {
                    for (int index4 = 0; index4 < this.mDimensionality; index4++) {
                        values2[index4] = this.mCurve[index4][index3];
                    }

                    double mTotalLength = this.mTotalLength;
                    double[] mCurveLength = this.mCurveLength;
                    double amount = this.approxLength(values2);
                    mCurveLength[index3] = amount;
                    this.mTotalLength = mTotalLength + amount;
                }

                return;
            }

            HyperSpline$Cubic[][] mCurve = this.mCurve;
            double[] values3 = this.mCtl[number];
            mCurve[number] = calcNaturalCubic(values3.length, values3);
            number++;
        }
    }
}
