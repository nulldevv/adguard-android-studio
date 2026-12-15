package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/** ArcCurveFit.java */
class ArcCurveFit$Arc {
    private static final double EPSILON = 0.001;
    private static final String TAG = "Arc";
    private static double[] ourPercent = new double[91];
    boolean linear;
    double mArcDistance;
    double mArcVelocity;
    double mEllipseA;
    double mEllipseB;
    double mEllipseCenterX;
    double mEllipseCenterY;
    double[] mLut;
    double mOneOverDeltaTime;
    double mTime1;
    double mTime2;
    double mTmpCosAngle;
    double mTmpSinAngle;
    boolean mVertical;
    double mX1;
    double mX2;
    double mY1;
    double mY2;

    public ArcCurveFit$Arc(int number, double mTime1, double mTime2, double mX1, double mY1, double mX2, double mY2) {
        boolean mVertical = false;
        this.linear = false;
        byte octet = 1;
        if (number == 1) {
            mVertical = true;
        }

        this.mVertical = mVertical;
        this.mTime1 = mTime1;
        this.mTime2 = mTime2;
        this.mOneOverDeltaTime = 1.0 / (mTime2 - mTime1);
        if (3 == number) {
            this.linear = true;
        }

        mTime1 = mX2 - mX1;
        mTime2 = mY2 - mY1;
        if (!this.linear && !(Math.abs(mTime1) < 0.001) && !(Math.abs(mTime2) < 0.001)) {
            this.mLut = new double[101];
            mVertical = this.mVertical;
            byte octet2;
            if (mVertical) {
                octet2 = -1;
            } else {
                octet2 = 1;
            }

            this.mEllipseA = mTime1 * octet2;
            if (mVertical) {
                octet2 = octet;
            } else {
                octet2 = -1;
            }

            this.mEllipseB = mTime2 * octet2;
            if (mVertical) {
                mTime1 = mX2;
            } else {
                mTime1 = mX1;
            }

            this.mEllipseCenterX = mTime1;
            if (mVertical) {
                mTime1 = mY1;
            } else {
                mTime1 = mY2;
            }

            this.mEllipseCenterY = mTime1;
            this.buildTable(mX1, mY1, mX2, mY2);
            this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
        } else {
            this.linear = true;
            this.mX1 = mX1;
            this.mX2 = mX2;
            this.mY1 = mY1;
            this.mY2 = mY2;
            mX1 = Math.hypot(mTime2, mTime1);
            this.mArcDistance = mX1;
            this.mArcVelocity = mX1 * this.mOneOverDeltaTime;
            mY1 = this.mTime2;
            mX1 = this.mTime1;
            this.mEllipseCenterX = mTime1 / (mY1 - mX1);
            this.mEllipseCenterY = mTime2 / (mY1 - mX1);
        }
    }

    private void buildTable(double amount, double amount2, double amount3, double amount4) {
        int number = 0;
        double amount5 = 0.0;
        double amount6 = 0.0;
        double amount7 = 0.0;

        while (true) {
            double[] ourPercent2 = ourPercent;
            if (number >= ourPercent2.length) {
                this.mArcDistance = amount5;
                number = 0;

                while (true) {
                    ourPercent2 = ourPercent;
                    if (number >= ourPercent2.length) {
                        number = 0;

                        while (true) {
                            ourPercent2 = this.mLut;
                            if (number >= ourPercent2.length) {
                                return;
                            }

                            amount2 = (double)number / (ourPercent2.length - 1);
                            int number2 = Arrays.binarySearch(ourPercent, amount2);
                            if (number2 >= 0) {
                                this.mLut[number] = (double)number2 / (ourPercent.length - 1);
                            } else if (number2 == -1) {
                                this.mLut[number] = 0.0;
                            } else {
                                number2 = -number2;
                                int number3 = number2 - 2;
                                amount = number3;
                                ourPercent2 = ourPercent;
                                amount3 = ourPercent2[number3];
                                amount = (amount + (amount2 - amount3) / (ourPercent2[number2 - 1] - amount3)) / (ourPercent2.length - 1);
                                this.mLut[number] = amount;
                            }

                            number++;
                        }
                    }

                    ourPercent2[number] /= amount5;
                    number++;
                }
            }

            double amount8 = Math.toRadians(number * 90.0 / (ourPercent2.length - 1));
            double amount9 = Math.sin(amount8);
            amount8 = Math.cos(amount8);
            amount9 *= amount3 - amount;
            amount8 *= amount2 - amount4;
            if (number > 0) {
                amount5 += Math.hypot(amount9 - amount6, amount8 - amount7);
                ourPercent[number] = amount5;
            }

            number++;
            amount7 = amount8;
            amount6 = amount9;
        }
    }

    public double getDX() {
        double amount = this.mEllipseA * this.mTmpCosAngle;
        double amount2 = -this.mEllipseB;
        double mTmpSinAngle = this.mTmpSinAngle;
        mTmpSinAngle = this.mArcVelocity / Math.hypot(amount, amount2 * mTmpSinAngle);
        amount2 = amount;
        if (this.mVertical) {
            amount2 = -amount;
        }

        return amount2 * mTmpSinAngle;
    }

    public double getDY() {
        double mEllipseA = this.mEllipseA;
        double mTmpCosAngle = this.mTmpCosAngle;
        double amount = -this.mEllipseB * this.mTmpSinAngle;
        mTmpCosAngle = this.mArcVelocity / Math.hypot(mEllipseA * mTmpCosAngle, amount);
        if (this.mVertical) {
            amount = -amount * mTmpCosAngle;
        } else {
            amount *= mTmpCosAngle;
        }

        return amount;
    }

    public double getLinearDX(double amount) {
        return this.mEllipseCenterX;
    }

    public double getLinearDY(double amount) {
        return this.mEllipseCenterY;
    }

    public double getLinearX(double amount) {
        double mTime1 = this.mTime1;
        double mOneOverDeltaTime = this.mOneOverDeltaTime;
        double mX1 = this.mX1;
        return mX1 + (amount - mTime1) * mOneOverDeltaTime * (this.mX2 - mX1);
    }

    public double getLinearY(double amount) {
        double mTime1 = this.mTime1;
        double mOneOverDeltaTime = this.mOneOverDeltaTime;
        double mY1 = this.mY1;
        return mY1 + (amount - mTime1) * mOneOverDeltaTime * (this.mY2 - mY1);
    }

    public double getX() {
        return this.mEllipseCenterX + this.mEllipseA * this.mTmpSinAngle;
    }

    public double getY() {
        return this.mEllipseCenterY + this.mEllipseB * this.mTmpCosAngle;
    }

    public double lookup(double amount) {
        if (amount <= 0.0) {
            return 0.0;
        } else if (amount >= 1.0) {
            return 1.0;
        } else {
            double[] mLut = this.mLut;
            amount *= mLut.length - 1;
            int number = (int)amount;
            double amount2 = number;
            double amount3 = mLut[number];
            return amount3 + (amount - amount2) * (mLut[number + 1] - amount3);
        }
    }

    public void setPoint(double amount) {
        if (this.mVertical) {
            amount = this.mTime2 - amount;
        } else {
            amount -= this.mTime1;
        }

        amount = this.lookup(amount * this.mOneOverDeltaTime) * (Math.PI / 2);
        this.mTmpSinAngle = Math.sin(amount);
        this.mTmpCosAngle = Math.cos(amount);
    }
}
