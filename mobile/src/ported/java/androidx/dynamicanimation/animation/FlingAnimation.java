package androidx.dynamicanimation.animation;

/** FlingAnimation.java */
public final class FlingAnimation extends androidx.dynamicanimation.animation.DynamicAnimation {
    private final androidx.dynamicanimation.animation.FlingAnimation$DragForce mFlingForce;

    public FlingAnimation(androidx.dynamicanimation.animation.FloatValueHolder floatValueHolder) {
        super(floatValueHolder);
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = new androidx.dynamicanimation.animation.FlingAnimation$DragForce();
        this.mFlingForce = dragForce;
        float value = this.getValueThreshold();
        dragForce.setValueThreshold(value);
    }

    public FlingAnimation(Object object, androidx.dynamicanimation.animation.FloatPropertyCompat floatPropertyCompat) {
        super(object, floatPropertyCompat);
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = new androidx.dynamicanimation.animation.FlingAnimation$DragForce();
        this.mFlingForce = dragForce;
        float value = this.getValueThreshold();
        dragForce.setValueThreshold(value);
    }

    public float getAcceleration(float value, float value2) {
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        return dragForce.getAcceleration(value, value2);
    }

    public float getFriction() {
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        return dragForce.getFrictionScalar();
    }

    public boolean isAtEquilibrium(float value, float value2) {
        float value3 = this.mMaxValue;
        int value4 = (value == value3 ? 0 : value > value3 ? 1 : -1);
        if (value4 >= 0) {
            return true;
        }
        float value5 = this.mMinValue;
        int value6 = (value == value5 ? 0 : value < value5 ? -1 : 1);
        if (value6 <= 0) {
            return true;
        }
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        boolean flag = dragForce.isAtEquilibrium(value, value2);
        if (!flag) {
            return false;
        }
        return true;
    }

    public androidx.dynamicanimation.animation.FlingAnimation setFriction(float value) {
        int value2 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
        if (value2 <= 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Friction must be positive");
            throw illegalArgumentException;
        }
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        dragForce.setFrictionScalar(value);
        return this;
    }

    public androidx.dynamicanimation.animation.DynamicAnimation setMaxValue(float value) {
        androidx.dynamicanimation.animation.FlingAnimation flingAnimation = this.setMaxValueTyped(value);
        return flingAnimation;
    }

    public androidx.dynamicanimation.animation.FlingAnimation setMaxValueTyped(float value) {
        super.setMaxValue(value);
        return this;
    }

    public androidx.dynamicanimation.animation.DynamicAnimation setMinValue(float value) {
        androidx.dynamicanimation.animation.FlingAnimation flingAnimation = this.setMinValueTyped(value);
        return flingAnimation;
    }

    public androidx.dynamicanimation.animation.FlingAnimation setMinValueTyped(float value) {
        super.setMinValue(value);
        return this;
    }

    public androidx.dynamicanimation.animation.DynamicAnimation setStartVelocity(float value) {
        androidx.dynamicanimation.animation.FlingAnimation flingAnimation = this.setStartVelocityTyped(value);
        return flingAnimation;
    }

    public androidx.dynamicanimation.animation.FlingAnimation setStartVelocityTyped(float value) {
        super.setStartVelocity(value);
        return this;
    }

    public void setValueThreshold(float value) {
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        dragForce.setValueThreshold(value);
    }

    public boolean updateValueAndVelocity(long value) {
        androidx.dynamicanimation.animation.FlingAnimation$DragForce dragForce = this.mFlingForce;
        float value2 = this.mValue;
        float value3 = this.mVelocity;
        androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = dragForce.updateValueAndVelocity(value2, value3, value);
        float value4 = massState.mValue;
        this.mValue = value4;
        float value5 = massState.mVelocity;
        this.mVelocity = value5;
        float value6 = this.mMinValue;
        int value7 = (value4 == value6 ? 0 : value4 < value6 ? -1 : 1);
        if (value7 >= 0) {
            float value8 = this.mMaxValue;
            int value9 = (value4 == value8 ? 0 : value4 > value8 ? 1 : -1);
            if (value9 <= 0) {
                boolean flag = this.isAtEquilibrium(value4, value5);
                if (!flag) {
                    return false;
                }
                return true;
            }
            this.mValue = value8;
            return true;
        }
        this.mValue = value6;
        return true;
    }
}
