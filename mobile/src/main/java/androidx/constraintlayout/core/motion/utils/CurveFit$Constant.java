package androidx.constraintlayout.core.motion.utils;

/** CurveFit.java */
class CurveFit$Constant extends CurveFit {
    double mTime;
    double[] mValue;

    public CurveFit$Constant(double mTime, double[] mValue) {
        this.mTime = mTime;
        this.mValue = mValue;
    }

    public double getPos(double amount, int number) {
        return this.mValue[number];
    }

    public void getPos(double amount, double[] values) {
        double[] mValue = this.mValue;
        System.arraycopy(mValue, 0, values, 0, mValue.length);
    }

    public void getPos(double amount, float[] values) {
        int number = 0;

        while (true) {
            double[] mValue = this.mValue;
            if (number >= mValue.length) {
                return;
            }

            values[number] = (float)mValue[number];
            number++;
        }
    }

    public double getSlope(double amount, int number) {
        return 0.0;
    }

    public void getSlope(double amount, double[] values) {
        for (int index = 0; index < this.mValue.length; index++) {
            values[index] = 0.0;
        }
    }

    public double[] getTimePoints() {
        return new double[]{this.mTime};
    }
}
