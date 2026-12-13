package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class StopLogicEngine implements StopEngine {
    private static final float EPSILON = 1.0E-5f;
    private boolean mBackwards = false;
    private boolean mDone = false;
    private float mLastPosition;
    private int mNumberOfStages;
    private float mStage1Duration;
    private float mStage1EndPosition;
    private float mStage1Velocity;
    private float mStage2Duration;
    private float mStage2EndPosition;
    private float mStage2Velocity;
    private float mStage3Duration;
    private float mStage3EndPosition;
    private float mStage3Velocity;
    private float mStartPosition;
    private String mType;

    private float calcY(float f9) {
        this.mDone = false;
        float f10 = this.mStage1Duration;
        if (f9 <= f10) {
            float f11 = this.mStage1Velocity;
            return (f11 * f9) + ((((this.mStage2Velocity - f11) * f9) * f9) / (f10 * 2.0f));
        }
        int i9 = this.mNumberOfStages;
        if (i9 == 1) {
            return this.mStage1EndPosition;
        }
        float f12 = f9 - f10;
        float f13 = this.mStage2Duration;
        if (f12 < f13) {
            float f14 = this.mStage1EndPosition;
            float f15 = this.mStage2Velocity;
            return f14 + (f15 * f12) + ((((this.mStage3Velocity - f15) * f12) * f12) / (f13 * 2.0f));
        }
        if (i9 == 2) {
            return this.mStage2EndPosition;
        }
        float f16 = f12 - f13;
        float f17 = this.mStage3Duration;
        if (f16 > f17) {
            this.mDone = true;
            return this.mStage3EndPosition;
        }
        float f18 = this.mStage2EndPosition;
        float f19 = this.mStage3Velocity;
        return (f18 + (f19 * f16)) - (((f19 * f16) * f16) / (f17 * 2.0f));
    }

    private void setup(float f9, float f10, float f11, float f12, float f13) {
        this.mDone = false;
        if (f9 == 0.0f) {
            f9 = 1.0E-4f;
        }
        this.mStage1Velocity = f9;
        float f14 = f9 / f11;
        float f15 = (f14 * f9) / 2.0f;
        if (f9 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f10 - ((((-f9) / f11) * f9) / 2.0f)) * f11);
            if (fSqrt < f12) {
                this.mType = "backward accelerate, decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = f9;
                this.mStage2Velocity = fSqrt;
                this.mStage3Velocity = 0.0f;
                float f16 = (fSqrt - f9) / f11;
                this.mStage1Duration = f16;
                this.mStage2Duration = fSqrt / f11;
                this.mStage1EndPosition = ((f9 + fSqrt) * f16) / 2.0f;
                this.mStage2EndPosition = f10;
                this.mStage3EndPosition = f10;
                return;
            }
            this.mType = "backward accelerate cruse decelerate";
            this.mNumberOfStages = 3;
            this.mStage1Velocity = f9;
            this.mStage2Velocity = f12;
            this.mStage3Velocity = f12;
            float f17 = (f12 - f9) / f11;
            this.mStage1Duration = f17;
            float f18 = f12 / f11;
            this.mStage3Duration = f18;
            float f19 = ((f9 + f12) * f17) / 2.0f;
            float f20 = (f18 * f12) / 2.0f;
            this.mStage2Duration = ((f10 - f19) - f20) / f12;
            this.mStage1EndPosition = f19;
            this.mStage2EndPosition = f10 - f20;
            this.mStage3EndPosition = f10;
            return;
        }
        if (f15 >= f10) {
            this.mType = "hard stop";
            this.mNumberOfStages = 1;
            this.mStage1Velocity = f9;
            this.mStage2Velocity = 0.0f;
            this.mStage1EndPosition = f10;
            this.mStage1Duration = (2.0f * f10) / f9;
            return;
        }
        float f21 = f10 - f15;
        float f22 = f21 / f9;
        if (f22 + f14 < f13) {
            this.mType = "cruse decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = f9;
            this.mStage2Velocity = f9;
            this.mStage3Velocity = 0.0f;
            this.mStage1EndPosition = f21;
            this.mStage2EndPosition = f10;
            this.mStage1Duration = f22;
            this.mStage2Duration = f14;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f11 * f10) + ((f9 * f9) / 2.0f));
        float f23 = (fSqrt2 - f9) / f11;
        this.mStage1Duration = f23;
        float f24 = fSqrt2 / f11;
        this.mStage2Duration = f24;
        if (fSqrt2 < f12) {
            this.mType = "accelerate decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = f9;
            this.mStage2Velocity = fSqrt2;
            this.mStage3Velocity = 0.0f;
            this.mStage1Duration = f23;
            this.mStage2Duration = f24;
            this.mStage1EndPosition = ((f9 + fSqrt2) * f23) / 2.0f;
            this.mStage2EndPosition = f10;
            return;
        }
        this.mType = "accelerate cruse decelerate";
        this.mNumberOfStages = 3;
        this.mStage1Velocity = f9;
        this.mStage2Velocity = f12;
        this.mStage3Velocity = f12;
        float f25 = (f12 - f9) / f11;
        this.mStage1Duration = f25;
        float f26 = f12 / f11;
        this.mStage3Duration = f26;
        float f27 = ((f9 + f12) * f25) / 2.0f;
        float f28 = (f26 * f12) / 2.0f;
        this.mStage2Duration = ((f10 - f27) - f28) / f12;
        this.mStage1EndPosition = f27;
        this.mStage2EndPosition = f10 - f28;
        this.mStage3EndPosition = f10;
    }

    public void config(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.mDone = false;
        this.mStartPosition = f9;
        boolean z9 = f9 > f10;
        this.mBackwards = z9;
        if (z9) {
            setup(-f11, f9 - f10, f13, f14, f12);
        } else {
            setup(f11, f10 - f9, f13, f14, f12);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String str, float f9) {
        String str2 = str + " ===== " + this.mType + "\n";
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        sb.append(this.mBackwards ? "backwards" : "forward ");
        sb.append(" time = ");
        sb.append(f9);
        sb.append("  stages ");
        sb.append(this.mNumberOfStages);
        sb.append("\n");
        String str3 = sb.toString() + str + " dur " + this.mStage1Duration + " vel " + this.mStage1Velocity + " pos " + this.mStage1EndPosition + "\n";
        if (this.mNumberOfStages > 1) {
            str3 = str3 + str + " dur " + this.mStage2Duration + " vel " + this.mStage2Velocity + " pos " + this.mStage2EndPosition + "\n";
        }
        if (this.mNumberOfStages > 2) {
            str3 = str3 + str + " dur " + this.mStage3Duration + " vel " + this.mStage3Velocity + " pos " + this.mStage3EndPosition + "\n";
        }
        float f10 = this.mStage1Duration;
        if (f9 <= f10) {
            return str3 + str + "stage 0\n";
        }
        int i9 = this.mNumberOfStages;
        if (i9 == 1) {
            return str3 + str + "end stage 0\n";
        }
        float f11 = f9 - f10;
        float f12 = this.mStage2Duration;
        if (f11 < f12) {
            return str3 + str + " stage 1\n";
        }
        if (i9 == 2) {
            return str3 + str + "end stage 1\n";
        }
        if (f11 - f12 < this.mStage3Duration) {
            return str3 + str + " stage 2\n";
        }
        return str3 + str + " end stage 2\n";
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f9) {
        float fCalcY = calcY(f9);
        this.mLastPosition = f9;
        return this.mBackwards ? this.mStartPosition - fCalcY : this.mStartPosition + fCalcY;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float f9) {
        float f10 = this.mStage1Duration;
        if (f9 <= f10) {
            float f11 = this.mStage1Velocity;
            return f11 + (((this.mStage2Velocity - f11) * f9) / f10);
        }
        int i9 = this.mNumberOfStages;
        if (i9 == 1) {
            return 0.0f;
        }
        float f12 = f9 - f10;
        float f13 = this.mStage2Duration;
        if (f12 < f13) {
            float f14 = this.mStage2Velocity;
            return f14 + (((this.mStage3Velocity - f14) * f12) / f13);
        }
        if (i9 == 2) {
            return this.mStage2EndPosition;
        }
        float f15 = f12 - f13;
        float f16 = this.mStage3Duration;
        if (f15 >= f16) {
            return this.mStage3EndPosition;
        }
        float f17 = this.mStage3Velocity;
        return f17 - ((f15 * f17) / f16);
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        return getVelocity() < EPSILON && Math.abs(this.mStage3EndPosition - this.mLastPosition) < EPSILON;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        return this.mBackwards ? -getVelocity(this.mLastPosition) : getVelocity(this.mLastPosition);
    }
}
