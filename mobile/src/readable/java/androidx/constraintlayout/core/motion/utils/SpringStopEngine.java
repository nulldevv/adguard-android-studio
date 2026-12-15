package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;

public class SpringStopEngine implements StopEngine {
    private static final double UNSET = Double.MAX_VALUE;
    private int mBoundaryMode;
    double mDamping = 0.5;
    private boolean mInitialized = false;
    private float mLastTime;
    private double mLastVelocity;
    private float mMass;
    private float mPos;
    private double mStiffness;
    private float mStopThreshold;
    private double mTargetPos;
    private float mV;

    public SpringStopEngine() {
        this.mBoundaryMode = 0;
    }

    private void compute(double amount) {
        double mStiffness = this.mStiffness;
        double mDamping = this.mDamping;
        int number = (int)(9.0 / (Math.sqrt(mStiffness / this.mMass) * amount * 4.0) + 1.0);
        double amount2 = amount / number;
        int number2 = 0;

        for (double amount3 = mDamping; number2 < number; number2++) {
            float mPos = this.mPos;
            double amount4 = mPos;
            mDamping = this.mTargetPos;
            double amount5 = -mStiffness;
            float amount6 = this.mV;
            double amount7 = amount6;
            float mMass = this.mMass;
            amount5 = (amount5 * (amount4 - mDamping) - amount7 * amount3) / mMass;
            amount5 = amount6 + amount5 * amount2 / 2.0;
            amount7 = (-(mPos + amount2 * amount5 / 2.0 - mDamping) * mStiffness - amount5 * amount3) / mMass * amount2;
            amount5 = amount6;
            mDamping = amount7 / 2.0;
            amount6 = (float)(amount6 + amount7);
            this.mV = amount6;
            mPos = (float)(mPos + (amount5 + mDamping) * amount2);
            this.mPos = mPos;
            int mBoundaryMode = this.mBoundaryMode;
            if (mBoundaryMode > 0) {
                if (mPos < 0.0F && (mBoundaryMode & 1) == 1) {
                    this.mPos = -mPos;
                    this.mV = -amount6;
                }

                mPos = this.mPos;
                if (mPos > 1.0F && (mBoundaryMode & 2) == 2) {
                    this.mPos = 2.0F - mPos;
                    this.mV = -this.mV;
                }
            }
        }
    }

    public String debug(String text, float amount) {
        return null;
    }

    public float getAcceleration() {
        double mStiffness = this.mStiffness;
        double mDamping = this.mDamping;
        double mPos = this.mPos;
        double mTargetPos = this.mTargetPos;
        return (float)(-mStiffness * (mPos - mTargetPos) - mDamping * this.mV) / this.mMass;
    }

    public float getInterpolation(float mLastTime) {
        this.compute(mLastTime - this.mLastTime);
        this.mLastTime = mLastTime;
        return this.mPos;
    }

    public float getVelocity() {
        return 0.0F;
    }

    public float getVelocity(float amount) {
        return this.mV;
    }

    public boolean isStopped() {
        double amount = this.mPos - this.mTargetPos;
        double mStiffness = this.mStiffness;
        double amount2 = this.mV;
        boolean flag = Math.sqrt((amount2 * amount2 * this.mMass + mStiffness * amount * amount) / mStiffness) <= this.mStopThreshold;

        return flag;
    }

    public void log(String text) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder builder = new StringBuilder();
        builder.append(".(");
        builder.append(stackTraceElement.getFileName());
        builder.append(":");
        builder.append(stackTraceElement.getLineNumber());
        builder.append(") ");
        builder.append(stackTraceElement.getMethodName());
        builder.append("() ");
        String text2 = builder.toString();
        PrintStream printStream = System.out;
        StringBuilder builder2 = new StringBuilder();
        builder2.append(text2);
        builder2.append(text);
        printStream.println(builder2.toString());
    }

    public void springConfig(float mPos, float mTargetPos, float mLastVelocity, float mMass, float mStiffness, float mDamping, float mStopThreshold, int mBoundaryMode) {
        this.mTargetPos = mTargetPos;
        this.mDamping = mDamping;
        this.mInitialized = false;
        this.mPos = mPos;
        this.mLastVelocity = mLastVelocity;
        this.mStiffness = mStiffness;
        this.mMass = mMass;
        this.mStopThreshold = mStopThreshold;
        this.mBoundaryMode = mBoundaryMode;
        this.mLastTime = 0.0F;
    }
}
