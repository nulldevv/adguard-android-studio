package androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java */
class KeyCycleOscillator$CycleOscillator {
    private static final String TAG = "CycleOscillator";
    static final int UNSET = -1;
    private final int OFFST;
    private final int PHASE;
    private final int VALUE;
    CurveFit mCurveFit;
    float[] mOffset;
    Oscillator mOscillator;
    float mPathLength;
    float[] mPeriod;
    float[] mPhase;
    double[] mPosition;
    float[] mScale;
    double[] mSplineSlopeCache;
    double[] mSplineValueCache;
    float[] mValues;
    private final int mVariesBy;
    int mWaveShape;

    public KeyCycleOscillator$CycleOscillator(int mWaveShape, String text, int mVariesBy, int number) {
        Oscillator oscillator = new Oscillator();
        this.mOscillator = oscillator;
        this.OFFST = 0;
        this.PHASE = 1;
        this.VALUE = 2;
        this.mWaveShape = mWaveShape;
        this.mVariesBy = mVariesBy;
        oscillator.setType(mWaveShape, text);
        this.mValues = new float[number];
        this.mPosition = new double[number];
        this.mPeriod = new float[number];
        this.mOffset = new float[number];
        this.mPhase = new float[number];
        this.mScale = new float[number];
    }

    public double getLastPhase() {
        return this.mSplineValueCache[1];
    }

    public double getSlope(float amount) {
        CurveFit mCurveFit = this.mCurveFit;
        if (mCurveFit != null) {
            double amount2 = amount;
            mCurveFit.getSlope(amount2, this.mSplineSlopeCache);
            this.mCurveFit.getPos(amount2, this.mSplineValueCache);
        } else {
            double[] mSplineSlopeCache = this.mSplineSlopeCache;
            mSplineSlopeCache[0] = 0.0;
            mSplineSlopeCache[1] = 0.0;
            mSplineSlopeCache[2] = 0.0;
        }

        Oscillator mOscillator = this.mOscillator;
        double slope = amount;
        double value = mOscillator.getValue(slope, this.mSplineValueCache[1]);
        slope = this.mOscillator.getSlope(slope, this.mSplineValueCache[1], this.mSplineSlopeCache[1]);
        double[] mSplineSlopeCache2 = this.mSplineSlopeCache;
        return mSplineSlopeCache2[0] + value * mSplineSlopeCache2[2] + slope * this.mSplineValueCache[2];
    }

    public double getValues(float amount) {
        CurveFit mCurveFit = this.mCurveFit;
        if (mCurveFit != null) {
            mCurveFit.getPos(amount, this.mSplineValueCache);
        } else {
            double[] mSplineValueCache = this.mSplineValueCache;
            mSplineValueCache[0] = this.mOffset[0];
            mSplineValueCache[1] = this.mPhase[0];
            mSplineValueCache[2] = this.mValues[0];
        }

        double[] mSplineValueCache2 = this.mSplineValueCache;
        double amount2 = mSplineValueCache2[0];
        double amount3 = mSplineValueCache2[1];
        return amount2 + this.mOscillator.getValue(amount, amount3) * this.mSplineValueCache[2];
    }

    public void setPoint(int number, int number2, float amount, float amount2, float amount3, float amount4) {
        this.mPosition[number] = number2 / 100.0;
        this.mPeriod[number] = amount;
        this.mOffset[number] = amount2;
        this.mPhase[number] = amount3;
        this.mValues[number] = amount4;
    }

    public void setup(float mPathLength) {
        this.mPathLength = mPathLength;
        int number = this.mPosition.length;
        double[][] values = new double[number][3];
        float[] mValues = this.mValues;
        this.mSplineValueCache = new double[mValues.length + 2];
        this.mSplineSlopeCache = new double[mValues.length + 2];
        if (this.mPosition[0] > 0.0) {
            this.mOscillator.addPoint(0.0, this.mPeriod[0]);
        }

        double[] mPosition = this.mPosition;
        number = mPosition.length - 1;
        if (mPosition[number] < 1.0) {
            this.mOscillator.addPoint(1.0, this.mPeriod[number]);
        }

        for (int index = 0; index < values.length; index++) {
            double[] values2 = values[index];
            values2[0] = this.mOffset[index];
            values2[1] = this.mPhase[index];
            values2[2] = this.mValues[index];
            this.mOscillator.addPoint(this.mPosition[index], this.mPeriod[index]);
        }

        this.mOscillator.normalize();
        double[] mPosition2 = this.mPosition;
        if (mPosition2.length > 1) {
            this.mCurveFit = CurveFit.get(0, mPosition2, values);
        } else {
            this.mCurveFit = null;
        }
    }
}
