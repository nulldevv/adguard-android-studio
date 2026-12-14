package androidx.dynamicanimation.animation;

/** FlingAnimation.java */
final class FlingAnimation$DragForce implements androidx.dynamicanimation.animation.Force {
    private static final float DEFAULT_FRICTION = -4.2f;
    private static final float VELOCITY_THRESHOLD_MULTIPLIER = 62.5f;
    private float mFriction;
    private final androidx.dynamicanimation.animation.DynamicAnimation$MassState mMassState;
    private float mVelocityThreshold;

    public FlingAnimation$DragForce() {
        this.mFriction = -4.199999809265137f;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = new androidx.dynamicanimation.animation.DynamicAnimation$MassState();
        this.mMassState = massState;
    }

    public float getAcceleration(float value, float value2) {
        float value3 = this.mFriction;
        return (value2 * value3);
    }

    public float getFrictionScalar() {
        float value = this.mFriction;
        return (value / -4.199999809265137f);
    }

    public boolean isAtEquilibrium(float value, float value2) {
        float value3 = Math.abs(value2);
        float value4 = this.mVelocityThreshold;
        int value5 = (value3 == value4 ? 0 : value3 < value4 ? -1 : 1);
        if (value5 >= 0) {
            return false;
        }
        return true;
    }

    public void setFrictionScalar(float value) {
        float value2 = (value * -4.199999809265137f);
        this.mFriction = value2;
    }

    public void setValueThreshold(float value) {
        float value2 = (value * 62.5f);
        this.mVelocityThreshold = value2;
    }

    public androidx.dynamicanimation.animation.DynamicAnimation$MassState updateValueAndVelocity(float value, float value2, long value3) {
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = this.mMassState;
        double value4 = (double) value2;
        float value5 = (float) value3;
        float value6 = (value5 / 1000.0f);
        float value7 = this.mFriction;
        float value8 = (value6 * value7);
        double value9 = (double) value8;
        double value10 = Math.exp(value9);
        double value11 = (value4 * value10);
        float value12 = (float) value11;
        massState.mVelocity = value12;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState2 = this.mMassState;
        float value13 = this.mFriction;
        float value14 = (value2 / value13);
        float value15 = (value - value14);
        double value16 = (double) value15;
        float value17 = (value2 / value13);
        double value18 = (double) value17;
        float value19 = (value13 * value5);
        float value20 = (value19 / 1000.0f);
        double value21 = (double) value20;
        double value22 = Math.exp(value21);
        double value23 = (value18 * value22);
        double value24 = (value16 + value23);
        float value25 = (float) value24;
        massState2.mValue = value25;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState3 = this.mMassState;
        float value26 = massState3.mValue;
        float value27 = massState3.mVelocity;
        boolean flag = this.isAtEquilibrium(value26, value27);
        if (!flag) {
            return this.mMassState;
        }
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState4 = this.mMassState;
        massState4.mVelocity = 0.0f;
        return this.mMassState;
    }
}
