package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private boolean mExtrapolate = true;
    double[] mSlopeTemp;
    private double[] mT;
    private double[][] mTangent;
    private double[][] mY;

    public MonotonicCurveFit(double[] values, double[][] values2) {
        int number = values.length;
        int number2 = values2[0].length;
        this.mSlopeTemp = new double[number2];
        int number3 = number - 1;
        Class type = double.class;
        double[][] values3 = (double[][])Array.newInstance(type, number3, number2);
        double[][] values4 = (double[][])Array.newInstance(type, number, number2);

        for (int index = 0; index < number2; index++) {
            int number4 = 0;

            while (number4 < number3) {
                int number5 = number4 + 1;
                double amount = values[number5];
                double amount2 = values[number4];
                double[] values5 = values3[number4];
                amount2 = (values2[number5][index] - values2[number4][index]) / (amount - amount2);
                values5[index] = amount2;
                if (number4 == 0) {
                    values4[number4][index] = amount2;
                } else {
                    values4[number4][index] = (values3[number4 - 1][index] + amount2) * 0.5;
                }

                number4 = number5;
            }

            values4[number3][index] = values3[number - 2][index];
        }

        for (int index2 = 0; index2 < number3; index2++) {
            for (int index3 = 0; index3 < number2; index3++) {
                double amount3 = values3[index2][index3];
                if (amount3 == 0.0) {
                    values4[index2][index3] = 0.0;
                    values4[index2 + 1][index3] = 0.0;
                } else {
                    double amount4 = values4[index2][index3] / amount3;
                    int number6 = index2 + 1;
                    amount3 = values4[number6][index3] / amount3;
                    double amount5 = Math.hypot(amount4, amount3);
                    if (amount5 > 9.0) {
                        amount5 = 3.0 / amount5;
                        double[] values6 = values4[index2];
                        double[] values7 = values3[index2];
                        values6[index3] = amount4 * amount5 * values7[index3];
                        values4[number6][index3] = amount5 * amount3 * values7[index3];
                    }
                }
            }
        }

        this.mT = values;
        this.mY = values2;
        this.mTangent = values4;
    }

    public static MonotonicCurveFit buildWave(String text) {
        double[] values = new double[text.length() / 2];
        int number = text.indexOf(40) + 1;
        int number2 = text.indexOf(44, number);

        int number3;
        for (number3 = 0; number2 != -1; number3++) {
            values[number3] = Double.parseDouble(text.substring(number, number2).trim());
            number = number2 + 1;
            number2 = text.indexOf(44, number);
        }

        values[number3] = Double.parseDouble(text.substring(number, text.indexOf(41, number)).trim());
        return buildWave(Arrays.copyOf(values, number3 + 1));
    }

    private static MonotonicCurveFit buildWave(double[] values) {
        int number = values.length * 3 - 2;
        int number2 = values.length - 1;
        double amount = 1.0 / number2;
        double[][] values2 = new double[number][1];
        double[] values3 = new double[number];

        for (int index = 0; index < values.length; index++) {
            double amount2 = values[index];
            int number3 = index + number2;
            values2[number3][0] = amount2;
            double amount3 = index * amount;
            values3[number3] = amount3;
            if (index > 0) {
                number3 = number2 * 2 + index;
                values2[number3][0] = amount2 + 1.0;
                values3[number3] = amount3 + 1.0;
                number3 = index - 1;
                values2[number3][0] = amount2 - 1.0 - amount;
                values3[number3] = amount3 - 1.0 - amount;
            }
        }

        return new MonotonicCurveFit(values3, values2);
    }

    private static double diff(double amount, double amount2, double amount3, double amount4, double amount5, double amount6) {
        double amount7 = amount2 * amount2;
        double amount8 = amount2 * 6.0;
        double amount9 = 3.0 * amount;
        return -6.0 * amount7 * amount4
            + amount8 * amount4
            + 6.0 * amount7 * amount3
            - amount8 * amount3
            + amount9 * amount6 * amount7
            + amount9 * amount5 * amount7
            - 2.0 * amount * amount6 * amount2
            - 4.0 * amount * amount5 * amount2
            + amount * amount5;
    }

    private static double interpolate(double amount, double amount2, double amount3, double amount4, double amount5, double amount6) {
        double amount7 = amount2 * amount2;
        double amount8 = amount7 * amount2;
        double amount9 = 3.0 * amount7;
        amount6 = amount * amount6;
        double amount10 = amount * amount5;
        return -2.0 * amount8 * amount4
            + amount9 * amount4
            + amount8 * 2.0 * amount3
            - amount9 * amount3
            + amount3
            + amount6 * amount8
            + amount8 * amount10
            - amount6 * amount7
            - amount * 2.0 * amount5 * amount7
            + amount10 * amount2;
    }

    public double getPos(double slope, int number) {
        double[] values = this.mT;
        int number2 = values.length;
        boolean mExtrapolate = this.mExtrapolate;
        int number3 = 0;
        if (mExtrapolate) {
            double amount = values[0];
            if (slope <= amount) {
                double amount2 = this.mY[0][number];
                double amount3 = slope - amount;
                slope = this.getSlope(amount, number);
                return amount2 + amount3 * slope;
            }

            int number4 = number2 - 1;
            amount = values[number4];
            if (slope >= amount) {
                double amount4 = this.mY[number4][number];
                double amount5 = slope - amount;
                slope = this.getSlope(amount, number);
                return amount4 + amount5 * slope;
            }
        } else {
            if (slope <= values[0]) {
                return this.mY[0][number];
            }

            int number5 = number2 - 1;
            if (slope >= values[number5]) {
                return this.mY[number5][number];
            }
        }

        while (number3 < number2 - 1) {
            values = this.mT;
            double amount6 = values[number3];
            if (slope == amount6) {
                return this.mY[number3][number];
            }

            int number6 = number3 + 1;
            double amount7 = values[number6];
            if (slope < amount7) {
                amount7 -= amount6;
                amount6 = (slope - amount6) / amount7;
                double[][] values2 = this.mY;
                double amount8 = values2[number3][number];
                slope = values2[number6][number];
                double[][] mTangent = this.mTangent;
                return interpolate(amount7, amount6, amount8, slope, mTangent[number3][number], mTangent[number6][number]);
            }

            number3 = number6;
        }

        return 0.0;
    }

    public void getPos(double amount, double[] values) {
        double[] values2 = this.mT;
        int number = values2.length;
        double[][] mTangent = this.mY;
        int number2 = 0;
        byte octet = 0;
        int number3 = 0;
        int number4 = mTangent[0].length;
        if (this.mExtrapolate) {
            double amount2 = values2[0];
            if (amount <= amount2) {
                this.getSlope(amount2, this.mSlopeTemp);

                for (int index = 0; index < number4; index++) {
                    values[index] = this.mY[0][index] + (amount - this.mT[0]) * this.mSlopeTemp[index];
                }

                return;
            }

            number2 = number - 1;
            amount2 = values2[number2];
            if (amount >= amount2) {
                this.getSlope(amount2, this.mSlopeTemp);

                while (number3 < number4) {
                    values[number3] = this.mY[number2][number3] + (amount - this.mT[number2]) * this.mSlopeTemp[number3];
                    number3++;
                }

                return;
            }
        } else {
            if (amount <= values2[0]) {
                for (int index2 = 0; index2 < number4; index2++) {
                    values[index2] = this.mY[0][index2];
                }

                return;
            }

            int number5 = number - 1;
            if (amount >= values2[number5]) {
                for (int index3 = number2; index3 < number4; index3++) {
                    values[index3] = this.mY[number5][index3];
                }

                return;
            }
        }

        number3 = 0;

        while (number3 < number - 1) {
            if (amount == this.mT[number3]) {
                for (int index4 = 0; index4 < number4; index4++) {
                    values[index4] = this.mY[number3][index4];
                }
            }

            double[] values3 = this.mT;
            int number6 = number3 + 1;
            double amount3 = values3[number6];
            if (amount < amount3) {
                double amount4 = values3[number3];
                amount3 -= amount4;
                amount4 = (amount - amount4) / amount3;

                for (int index5 = octet; index5 < number4; index5++) {
                    mTangent = this.mY;
                    double amount5 = mTangent[number3][index5];
                    amount = mTangent[number6][index5];
                    mTangent = this.mTangent;
                    values[index5] = interpolate(amount3, amount4, amount5, amount, mTangent[number3][index5], mTangent[number6][index5]);
                }

                return;
            }

            number3 = number6;
        }
    }

    public void getPos(double amount, float[] values) {
        double[] values2 = this.mT;
        int number = values2.length;
        double[][] values3 = this.mY;
        int number2 = 0;
        byte octet = 0;
        int number3 = 0;
        int number4 = values3[0].length;
        if (this.mExtrapolate) {
            double amount2 = values2[0];
            if (amount <= amount2) {
                this.getSlope(amount2, this.mSlopeTemp);

                for (int index = 0; index < number4; index++) {
                    values[index] = (float)(this.mY[0][index] + (amount - this.mT[0]) * this.mSlopeTemp[index]);
                }

                return;
            }

            number2 = number - 1;
            amount2 = values2[number2];
            if (amount >= amount2) {
                this.getSlope(amount2, this.mSlopeTemp);

                while (number3 < number4) {
                    values[number3] = (float)(this.mY[number2][number3] + (amount - this.mT[number2]) * this.mSlopeTemp[number3]);
                    number3++;
                }

                return;
            }
        } else {
            if (amount <= values2[0]) {
                for (int index2 = 0; index2 < number4; index2++) {
                    values[index2] = (float)this.mY[0][index2];
                }

                return;
            }

            int number5 = number - 1;
            if (amount >= values2[number5]) {
                for (int index3 = number2; index3 < number4; index3++) {
                    values[index3] = (float)this.mY[number5][index3];
                }

                return;
            }
        }

        number3 = 0;

        while (number3 < number - 1) {
            if (amount == this.mT[number3]) {
                for (int index4 = 0; index4 < number4; index4++) {
                    values[index4] = (float)this.mY[number3][index4];
                }
            }

            values2 = this.mT;
            int number6 = number3 + 1;
            double amount3 = values2[number6];
            if (amount < amount3) {
                double amount4 = values2[number3];
                amount3 -= amount4;
                amount4 = (amount - amount4) / amount3;

                for (int index5 = octet; index5 < number4; index5++) {
                    double[][] values4 = this.mY;
                    double amount5 = values4[number3][index5];
                    amount = values4[number6][index5];
                    double[][] mTangent = this.mTangent;
                    values[index5] = (float)interpolate(amount3, amount4, amount5, amount, mTangent[number3][index5], mTangent[number6][index5]);
                }

                return;
            }

            number3 = number6;
        }
    }

    public double getSlope(double amount, int number) {
        double[] values = this.mT;
        int number2 = values.length;
        int number3 = 0;
        double amount2 = values[0];
        if (amount < amount2) {
            amount = amount2;
        } else {
            amount2 = values[number2 - 1];
            if (amount >= amount2) {
                amount = amount2;
            }
        }

        while (number3 < number2 - 1) {
            values = this.mT;
            int number4 = number3 + 1;
            amount2 = values[number4];
            if (amount <= amount2) {
                double amount3 = values[number3];
                amount2 -= amount3;
                double amount4 = (amount - amount3) / amount2;
                double[][] values2 = this.mY;
                amount3 = values2[number3][number];
                amount = values2[number4][number];
                double[][] mTangent = this.mTangent;
                return diff(amount2, amount4, amount3, amount, mTangent[number3][number], mTangent[number4][number]) / amount2;
            }

            number3 = number4;
        }

        return 0.0;
    }

    public void getSlope(double amount, double[] values) {
        double[] values2 = this.mT;
        int number = values2.length;
        double[][] values3 = this.mY;
        int number2 = 0;
        int number3 = values3[0].length;
        double amount2 = values2[0];
        if (amount <= amount2) {
            amount = amount2;
        } else {
            amount2 = values2[number - 1];
            if (amount >= amount2) {
                amount = amount2;
            }
        }

        int number4 = 0;

        while (number4 < number - 1) {
            values2 = this.mT;
            int number5 = number4 + 1;
            amount2 = values2[number5];
            if (amount <= amount2) {
                double amount3 = values2[number4];
                amount2 -= amount3;

                for (double amount4 = (amount - amount3) / amount2; number2 < number3; number2++) {
                    double[][] values4 = this.mY;
                    amount = values4[number4][number2];
                    double amount5 = values4[number5][number2];
                    double[][] mTangent = this.mTangent;
                    values[number2] = diff(amount2, amount4, amount, amount5, mTangent[number4][number2], mTangent[number5][number2]) / amount2;
                }
                break;
            }

            number4 = number5;
        }
    }

    public double[] getTimePoints() {
        return this.mT;
    }
}
