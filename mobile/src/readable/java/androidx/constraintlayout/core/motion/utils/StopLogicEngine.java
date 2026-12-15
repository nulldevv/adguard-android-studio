package androidx.constraintlayout.core.motion.utils;

public class StopLogicEngine implements StopEngine {
    private static final float EPSILON = 1.0E-5F;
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

    private float calcY(float mStage2EndPosition) {
        this.mDone = false;
        float mStage1Duration = this.mStage1Duration;
        if (mStage2EndPosition <= mStage1Duration) {
            float mStage1Velocity = this.mStage1Velocity;
            return mStage1Velocity * mStage2EndPosition + (this.mStage2Velocity - mStage1Velocity) * mStage2EndPosition * mStage2EndPosition / (mStage1Duration * 2.0F);
        } else {
            int mNumberOfStages = this.mNumberOfStages;
            if (mNumberOfStages == 1) {
                return this.mStage1EndPosition;
            } else {
                mStage2EndPosition -= mStage1Duration;
                float mStage2Duration = this.mStage2Duration;
                if (mStage2EndPosition < mStage2Duration) {
                    float mStage1EndPosition = this.mStage1EndPosition;
                    mStage1Duration = this.mStage2Velocity;
                    return mStage1EndPosition + mStage1Duration * mStage2EndPosition + (this.mStage3Velocity - mStage1Duration) * mStage2EndPosition * mStage2EndPosition / (mStage2Duration * 2.0F);
                } else if (mNumberOfStages == 2) {
                    return this.mStage2EndPosition;
                } else {
                    mStage2Duration = mStage2EndPosition - mStage2Duration;
                    float mStage3Duration = this.mStage3Duration;
                    if (mStage2Duration <= mStage3Duration) {
                        mStage2EndPosition = this.mStage2EndPosition;
                        mStage1Duration = this.mStage3Velocity;
                        return mStage2EndPosition + mStage1Duration * mStage2Duration - mStage1Duration * mStage2Duration * mStage2Duration / (mStage3Duration * 2.0F);
                    } else {
                        this.mDone = true;
                        return this.mStage3EndPosition;
                    }
                }
            }
        }
    }

    private void setup(float mStage2Velocity, float mStage2EndPosition, float mStage3Duration, float mStage1Duration, float mStage1Duration2) {
        this.mDone = false;
        float amount = mStage2Velocity;
        if (mStage2Velocity == 0.0F) {
            amount = 1.0E-4F;
        }

        this.mStage1Velocity = amount;
        mStage2Velocity = amount / mStage3Duration;
        float amount2 = mStage2Velocity * amount / 2.0F;
        if (amount < 0.0F) {
            mStage2Velocity = (float)Math.sqrt((mStage2EndPosition - -amount / mStage3Duration * amount / 2.0F) * mStage3Duration);
            if (mStage2Velocity < mStage1Duration) {
                this.mType = "backward accelerate, decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = amount;
                this.mStage2Velocity = mStage2Velocity;
                this.mStage3Velocity = 0.0F;
                mStage1Duration = (mStage2Velocity - amount) / mStage3Duration;
                this.mStage1Duration = mStage1Duration;
                this.mStage2Duration = mStage2Velocity / mStage3Duration;
                this.mStage1EndPosition = (amount + mStage2Velocity) * mStage1Duration / 2.0F;
                this.mStage2EndPosition = mStage2EndPosition;
                this.mStage3EndPosition = mStage2EndPosition;
            } else {
                this.mType = "backward accelerate cruse decelerate";
                this.mNumberOfStages = 3;
                this.mStage1Velocity = amount;
                this.mStage2Velocity = mStage1Duration;
                this.mStage3Velocity = mStage1Duration;
                mStage2Velocity = (mStage1Duration - amount) / mStage3Duration;
                this.mStage1Duration = mStage2Velocity;
                mStage3Duration = mStage1Duration / mStage3Duration;
                this.mStage3Duration = mStage3Duration;
                mStage2Velocity = (amount + mStage1Duration) * mStage2Velocity / 2.0F;
                mStage3Duration = mStage3Duration * mStage1Duration / 2.0F;
                this.mStage2Duration = (mStage2EndPosition - mStage2Velocity - mStage3Duration) / mStage1Duration;
                this.mStage1EndPosition = mStage2Velocity;
                this.mStage2EndPosition = mStage2EndPosition - mStage3Duration;
                this.mStage3EndPosition = mStage2EndPosition;
            }
        } else if (amount2 >= mStage2EndPosition) {
            this.mType = "hard stop";
            mStage2Velocity = 2.0F * mStage2EndPosition / amount;
            this.mNumberOfStages = 1;
            this.mStage1Velocity = amount;
            this.mStage2Velocity = 0.0F;
            this.mStage1EndPosition = mStage2EndPosition;
            this.mStage1Duration = mStage2Velocity;
        } else {
            float amount3 = mStage2EndPosition - amount2;
            amount2 = amount3 / amount;
            if (amount2 + mStage2Velocity < mStage1Duration2) {
                this.mType = "cruse decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = amount;
                this.mStage2Velocity = amount;
                this.mStage3Velocity = 0.0F;
                this.mStage1EndPosition = amount3;
                this.mStage2EndPosition = mStage2EndPosition;
                this.mStage1Duration = amount2;
                this.mStage2Duration = mStage2Velocity;
            } else {
                mStage2Velocity = (float)Math.sqrt(mStage3Duration * mStage2EndPosition + amount * amount / 2.0F);
                mStage1Duration2 = (mStage2Velocity - amount) / mStage3Duration;
                this.mStage1Duration = mStage1Duration2;
                amount2 = mStage2Velocity / mStage3Duration;
                this.mStage2Duration = amount2;
                if (mStage2Velocity < mStage1Duration) {
                    this.mType = "accelerate decelerate";
                    this.mNumberOfStages = 2;
                    this.mStage1Velocity = amount;
                    this.mStage2Velocity = mStage2Velocity;
                    this.mStage3Velocity = 0.0F;
                    this.mStage1Duration = mStage1Duration2;
                    this.mStage2Duration = amount2;
                    this.mStage1EndPosition = (amount + mStage2Velocity) * mStage1Duration2 / 2.0F;
                    this.mStage2EndPosition = mStage2EndPosition;
                } else {
                    this.mType = "accelerate cruse decelerate";
                    this.mNumberOfStages = 3;
                    this.mStage1Velocity = amount;
                    this.mStage2Velocity = mStage1Duration;
                    this.mStage3Velocity = mStage1Duration;
                    mStage1Duration2 = (mStage1Duration - amount) / mStage3Duration;
                    this.mStage1Duration = mStage1Duration2;
                    mStage2Velocity = mStage1Duration / mStage3Duration;
                    this.mStage3Duration = mStage2Velocity;
                    mStage3Duration = (amount + mStage1Duration) * mStage1Duration2 / 2.0F;
                    mStage2Velocity = mStage2Velocity * mStage1Duration / 2.0F;
                    this.mStage2Duration = (mStage2EndPosition - mStage3Duration - mStage2Velocity) / mStage1Duration;
                    this.mStage1EndPosition = mStage3Duration;
                    this.mStage2EndPosition = mStage2EndPosition - mStage2Velocity;
                    this.mStage3EndPosition = mStage2EndPosition;
                }
            }
        }
    }

    public void config(float mStartPosition, float amount, float amount2, float amount3, float amount4, float amount5) {
        boolean flag = false;
        this.mDone = false;
        this.mStartPosition = mStartPosition;
        if (mStartPosition > amount) {
            flag = true;
        }

        this.mBackwards = flag;
        if (flag) {
            this.setup(-amount2, mStartPosition - amount, amount4, amount5, amount3);
        } else {
            this.setup(amount2, amount - mStartPosition, amount4, amount5, amount3);
        }
    }

    public String debug(String text, float mStage2Duration) {
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append(" ===== ");
        builder.append(this.mType);
        builder.append("\n");
        String text2 = builder.toString();
        StringBuilder builder2 = new StringBuilder();
        builder2.append(text2);
        builder2.append(text);
        String text3;
        if (this.mBackwards) {
            text3 = "backwards";
        } else {
            text3 = "forward ";
        }

        builder2.append(text3);
        builder2.append(" time = ");
        builder2.append(mStage2Duration);
        builder2.append("  stages ");
        builder2.append(this.mNumberOfStages);
        builder2.append("\n");
        String text4 = builder2.toString();
        builder = new StringBuilder();
        builder.append(text4);
        builder.append(text);
        builder.append(" dur ");
        builder.append(this.mStage1Duration);
        builder.append(" vel ");
        builder.append(this.mStage1Velocity);
        builder.append(" pos ");
        builder.append(this.mStage1EndPosition);
        builder.append("\n");
        String text5 = builder.toString();
        String text6 = text5;
        if (this.mNumberOfStages > 1) {
            builder = new StringBuilder();
            builder.append(text5);
            builder.append(text);
            builder.append(" dur ");
            builder.append(this.mStage2Duration);
            builder.append(" vel ");
            builder.append(this.mStage2Velocity);
            builder.append(" pos ");
            builder.append(this.mStage2EndPosition);
            builder.append("\n");
            text6 = builder.toString();
        }

        String text7 = text6;
        if (this.mNumberOfStages > 2) {
            builder2 = new StringBuilder();
            builder2.append(text6);
            builder2.append(text);
            builder2.append(" dur ");
            builder2.append(this.mStage3Duration);
            builder2.append(" vel ");
            builder2.append(this.mStage3Velocity);
            builder2.append(" pos ");
            builder2.append(this.mStage3EndPosition);
            builder2.append("\n");
            text7 = builder2.toString();
        }

        float mStage1Duration = this.mStage1Duration;
        if (mStage2Duration <= mStage1Duration) {
            builder = new StringBuilder();
            builder.append(text7);
            builder.append(text);
            builder.append("stage 0\n");
            return builder.toString();
        } else {
            int mNumberOfStages = this.mNumberOfStages;
            if (mNumberOfStages == 1) {
                builder = new StringBuilder();
                builder.append(text7);
                builder.append(text);
                builder.append("end stage 0\n");
                return builder.toString();
            } else {
                mStage1Duration = mStage2Duration - mStage1Duration;
                mStage2Duration = this.mStage2Duration;
                if (mStage1Duration < mStage2Duration) {
                    builder = new StringBuilder();
                    builder.append(text7);
                    builder.append(text);
                    builder.append(" stage 1\n");
                    return builder.toString();
                } else if (mNumberOfStages == 2) {
                    builder = new StringBuilder();
                    builder.append(text7);
                    builder.append(text);
                    builder.append("end stage 1\n");
                    return builder.toString();
                } else if (mStage1Duration - mStage2Duration < this.mStage3Duration) {
                    builder = new StringBuilder();
                    builder.append(text7);
                    builder.append(text);
                    builder.append(" stage 2\n");
                    return builder.toString();
                } else {
                    builder = new StringBuilder();
                    builder.append(text7);
                    builder.append(text);
                    builder.append(" end stage 2\n");
                    return builder.toString();
                }
            }
        }
    }

    public float getInterpolation(float mLastPosition) {
        float amount = this.calcY(mLastPosition);
        this.mLastPosition = mLastPosition;
        if (this.mBackwards) {
            mLastPosition = this.mStartPosition - amount;
        } else {
            mLastPosition = this.mStartPosition + amount;
        }

        return mLastPosition;
    }

    public float getVelocity() {
        float velocity;
        if (this.mBackwards) {
            velocity = -this.getVelocity(this.mLastPosition);
        } else {
            velocity = this.getVelocity(this.mLastPosition);
        }

        return velocity;
    }

    public float getVelocity(float mStage2Velocity) {
        float mStage1Duration = this.mStage1Duration;
        if (mStage2Velocity <= mStage1Duration) {
            float mStage1Velocity = this.mStage1Velocity;
            return mStage1Velocity + (this.mStage2Velocity - mStage1Velocity) * mStage2Velocity / mStage1Duration;
        } else {
            int mNumberOfStages = this.mNumberOfStages;
            if (mNumberOfStages == 1) {
                return 0.0F;
            } else {
                float mStage3Duration = mStage2Velocity - mStage1Duration;
                mStage1Duration = this.mStage2Duration;
                if (mStage3Duration < mStage1Duration) {
                    mStage2Velocity = this.mStage2Velocity;
                    return mStage2Velocity + (this.mStage3Velocity - mStage2Velocity) * mStage3Duration / mStage1Duration;
                } else if (mNumberOfStages == 2) {
                    return this.mStage2EndPosition;
                } else {
                    mStage1Duration = mStage3Duration - mStage1Duration;
                    mStage3Duration = this.mStage3Duration;
                    if (mStage1Duration < mStage3Duration) {
                        mStage2Velocity = this.mStage3Velocity;
                        return mStage2Velocity - mStage1Duration * mStage2Velocity / mStage3Duration;
                    } else {
                        return this.mStage3EndPosition;
                    }
                }
            }
        }
    }

    public boolean isStopped() {
        boolean flag = this.getVelocity() < 1.0E-5F && Math.abs(this.mStage3EndPosition - this.mLastPosition) < 1.0E-5F;

        return flag;
    }
}
