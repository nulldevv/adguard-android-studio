package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class SpringStopEngine implements StopEngine {
    private static final double UNSET = Double.MAX_VALUE;
    private float mLastTime;
    private double mLastVelocity;
    private float mMass;
    private float mPos;
    private double mStiffness;
    private float mStopThreshold;
    private double mTargetPos;

    /* JADX INFO: renamed from: mV */
    private float f7391mV;
    double mDamping = 0.5d;
    private boolean mInitialized = false;
    private int mBoundaryMode = 0;

    private void compute(double d9) {
        double d10 = this.mStiffness;
        double d11 = this.mDamping;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d10 / ((double) this.mMass)) * d9) * 4.0d)) + 1.0d);
        double d12 = d9 / ((double) iSqrt);
        int i9 = 0;
        while (i9 < iSqrt) {
            float f9 = this.mPos;
            double d13 = this.mTargetPos;
            float f10 = this.f7391mV;
            double d14 = d10;
            double d15 = ((-d10) * (((double) f9) - d13)) - (((double) f10) * d11);
            float f11 = this.mMass;
            double d16 = d11;
            double d17 = ((double) f10) + (((d15 / ((double) f11)) * d12) / 2.0d);
            double d18 = ((((-((((double) f9) + ((d12 * d17) / 2.0d)) - d13)) * d14) - (d17 * d16)) / ((double) f11)) * d12;
            float f12 = (float) (((double) f10) + d18);
            this.f7391mV = f12;
            float f13 = (float) (((double) f9) + ((((double) f10) + (d18 / 2.0d)) * d12));
            this.mPos = f13;
            int i10 = this.mBoundaryMode;
            if (i10 > 0) {
                if (f13 < 0.0f && (i10 & 1) == 1) {
                    this.mPos = -f13;
                    this.f7391mV = -f12;
                }
                float f14 = this.mPos;
                if (f14 > 1.0f && (i10 & 2) == 2) {
                    this.mPos = 2.0f - f14;
                    this.f7391mV = -this.f7391mV;
                }
            }
            i9++;
            d10 = d14;
            d11 = d16;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String str, float f9) {
        return null;
    }

    public float getAcceleration() {
        double d9 = this.mStiffness;
        return ((float) (((-d9) * (((double) this.mPos) - this.mTargetPos)) - (this.mDamping * ((double) this.f7391mV)))) / this.mMass;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f9) {
        compute(f9 - this.mLastTime);
        this.mLastTime = f9;
        return this.mPos;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        double d9 = ((double) this.mPos) - this.mTargetPos;
        double d10 = this.mStiffness;
        double d11 = this.f7391mV;
        return Math.sqrt((((d11 * d11) * ((double) this.mMass)) + ((d10 * d9) * d9)) / d10) <= ((double) this.mStopThreshold);
    }

    public void log(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    public void springConfig(float f9, float f10, float f11, float f12, float f13, float f14, float f15, int i9) {
        this.mTargetPos = f10;
        this.mDamping = f14;
        this.mInitialized = false;
        this.mPos = f9;
        this.mLastVelocity = f11;
        this.mStiffness = f13;
        this.mMass = f12;
        this.mStopThreshold = f15;
        this.mBoundaryMode = i9;
        this.mLastTime = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float f9) {
        return this.f7391mV;
    }
}
