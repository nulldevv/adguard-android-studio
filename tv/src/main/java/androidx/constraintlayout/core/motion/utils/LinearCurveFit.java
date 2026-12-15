package androidx.constraintlayout.core.motion.utils;

public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private boolean mExtrapolate;
    double[] mSlopeTemp;
    private double[] mT;
    private double mTotalLength = Double.NaN;
    private double[][] mY;

    public LinearCurveFit(double[] values, double[][] values2) {
        this.mExtrapolate = true;
        int number = values.length;
        number = values2[0].length;
        this.mSlopeTemp = new double[number];
        this.mT = values;
        this.mY = values2;
        if (number > 2) {
            number = 0;
            double amount = 0.0;

            while (number < values.length) {
                double amount2 = values2[number][0];
                if (number > 0) {
                    Math.hypot(amount2 - amount, amount2 - amount);
                }

                number++;
                amount = amount2;
            }

            this.mTotalLength = 0.0;
        }
    }

    private double getLength2D(double amount) {
        if (Double.isNaN(this.mTotalLength)) {
            return 0.0;
        } else {
            double[] values = this.mT;
            int number = values.length;
            if (amount <= values[0]) {
                return 0.0;
            } else {
                int number2 = number - 1;
                if (amount >= values[number2]) {
                    return this.mTotalLength;
                } else {
                    double amount2 = 0.0;
                    double amount3 = 0.0;
                    double amount4 = amount3;
                    number = 0;

                    while (number < number2) {
                        values = this.mY[number];
                        double amount5 = values[0];
                        double amount6 = values[1];
                        double amount7 = amount2;
                        if (number > 0) {
                            amount7 = amount2 + Math.hypot(amount5 - amount3, amount6 - amount4);
                        }

                        values = this.mT;
                        amount2 = values[number];
                        if (amount == amount2) {
                            return amount7;
                        }

                        int number3 = number + 1;
                        amount3 = values[number3];
                        if (amount < amount3) {
                            amount4 = (amount - amount2) / (amount3 - amount2);
                            double[][] values2 = this.mY;
                            values = values2[number];
                            amount2 = values[0];
                            double[] values3 = values2[number3];
                            double amount8 = values3[0];
                            amount3 = values[1];
                            double amount9 = values3[1];
                            amount = 1.0 - amount4;
                            return amount7 + Math.hypot(amount6 - (amount3 * amount + amount9 * amount4), amount5 - (amount2 * amount + amount8 * amount4));
                        }

                        number = number3;
                        amount3 = amount5;
                        amount4 = amount6;
                        amount2 = amount7;
                    }

                    return 0.0;
                }
            }
        }
    }

    public double getPos(double amount, int number) {
        double[] values = this.mT;
        int number2 = values.length;
        boolean mExtrapolate = this.mExtrapolate;
        int number3 = 0;
        if (mExtrapolate) {
            double slope = values[0];
            if (amount <= slope) {
                double amount2 = this.mY[0][number];
                double amount3 = amount - slope;
                slope = this.getSlope(slope, number);
                return amount2 + amount3 * slope;
            }

            int number4 = number2 - 1;
            double slope2 = values[number4];
            if (amount >= slope2) {
                slope = this.mY[number4][number];
                double amount4 = amount - slope2;
                slope2 = this.getSlope(slope2, number);
                return slope + amount4 * slope2;
            }
        } else {
            if (amount <= values[0]) {
                return this.mY[0][number];
            }

            int number5 = number2 - 1;
            if (amount >= values[number5]) {
                return this.mY[number5][number];
            }
        }

        while (number3 < number2 - 1) {
            values = this.mT;
            double amount5 = values[number3];
            if (amount == amount5) {
                return this.mY[number3][number];
            }

            int number6 = number3 + 1;
            double amount6 = values[number6];
            if (amount < amount6) {
                amount = (amount - amount5) / (amount6 - amount5);
                double[][] values2 = this.mY;
                return values2[number3][number] * (1.0 - amount) + values2[number6][number] * amount;
            }

            number3 = number6;
        }

        return 0.0;
    }

    public void getPos(double amount, double[] values) {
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
                    values[index] = this.mY[0][index] + (amount - this.mT[0]) * this.mSlopeTemp[index];
                }

                return;
            }

            int number5 = number - 1;
            amount2 = values2[number5];
            if (amount >= amount2) {
                this.getSlope(amount2, this.mSlopeTemp);

                for (int index2 = number3; index2 < number4; index2++) {
                    values[index2] = this.mY[number5][index2] + (amount - this.mT[number5]) * this.mSlopeTemp[index2];
                }

                return;
            }
        } else {
            if (amount <= values2[0]) {
                for (int index3 = 0; index3 < number4; index3++) {
                    values[index3] = this.mY[0][index3];
                }

                return;
            }

            number3 = number - 1;
            if (amount >= values2[number3]) {
                while (number2 < number4) {
                    values[number2] = this.mY[number3][number2];
                    number2++;
                }

                return;
            }
        }

        number2 = 0;

        while (number2 < number - 1) {
            if (amount == this.mT[number2]) {
                for (int index4 = 0; index4 < number4; index4++) {
                    values[index4] = this.mY[number2][index4];
                }
            }

            double[] values4 = this.mT;
            int number6 = number2 + 1;
            double amount3 = values4[number6];
            if (amount < amount3) {
                double amount4 = values4[number2];
                amount = (amount - amount4) / (amount3 - amount4);

                for (int index5 = octet; index5 < number4; index5++) {
                    values3 = this.mY;
                    values[index5] = values3[number2][index5] * (1.0 - amount) + values3[number6][index5] * amount;
                }

                return;
            }

            number2 = number6;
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
                amount = (amount - amount4) / (amount3 - amount4);

                for (int index5 = octet; index5 < number4; index5++) {
                    double[][] values4 = this.mY;
                    values[index5] = (float)(values4[number3][index5] * (1.0 - amount) + values4[number6][index5] * amount);
                }

                return;
            }

            number3 = number6;
        }
    }

    public double getSlope(double amount, int number) {
        int number2;
        int number3;
        double amount2;
        label23: {
            double[] values = this.mT;
            number3 = values.length;
            byte octet = 0;
            amount2 = values[0];
            if (amount < amount2) {
                amount = amount2;
            } else {
                double amount3 = values[number3 - 1];
                number2 = octet;
                amount2 = amount;
                if (!(amount >= amount3)) {
                    break label23;
                }

                amount = amount3;
            }

            number2 = octet;
            amount2 = amount;
        }

        while (number2 < number3 - 1) {
            double[] values2 = this.mT;
            int number4 = number2 + 1;
            amount = values2[number4];
            if (amount2 <= amount) {
                amount2 = values2[number2];
                double[][] values3 = this.mY;
                double amount4 = values3[number2][number];
                return (values3[number4][number] - amount4) / (amount - amount2);
            }

            number2 = number4;
        }

        return 0.0;
    }

    public void getSlope(double amount, double[] values) {
        int number;
        int number2;
        int number3;
        double amount2;
        label34: {
            double[] values2 = this.mT;
            number3 = values2.length;
            double[][] values3 = this.mY;
            number = 0;
            number2 = values3[0].length;
            amount2 = values2[0];
            if (amount <= amount2) {
                amount = amount2;
            } else {
                double amount3 = values2[number3 - 1];
                amount2 = amount;
                if (!(amount >= amount3)) {
                    break label34;
                }

                amount = amount3;
            }

            amount2 = amount;
        }

        int number4 = 0;

        while (number4 < number3 - 1) {
            double[] values4 = this.mT;
            int number5 = number4 + 1;
            amount = values4[number5];
            if (amount2 <= amount) {
                for (double amount4 = values4[number4]; number < number2; number++) {
                    double[][] values5 = this.mY;
                    amount2 = values5[number4][number];
                    values[number] = (values5[number5][number] - amount2) / (amount - amount4);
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
