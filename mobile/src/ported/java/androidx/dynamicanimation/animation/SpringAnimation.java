package androidx.dynamicanimation.animation;

/** SpringAnimation.java */
public final class SpringAnimation extends androidx.dynamicanimation.animation.DynamicAnimation {
    private static final float UNSET = 3.4028235E38f;
    private boolean mEndRequested;
    private float mPendingPosition;
    private androidx.dynamicanimation.animation.SpringForce mSpring;

    public SpringAnimation(androidx.dynamicanimation.animation.FloatValueHolder floatValueHolder) {
        super(floatValueHolder);
        this.mSpring = null;
        this.mPendingPosition = 3.4028234663852886e+38f;
        this.mEndRequested = false;
    }

    public SpringAnimation(Object object, androidx.dynamicanimation.animation.FloatPropertyCompat floatPropertyCompat) {
        super(object, floatPropertyCompat);
        this.mSpring = null;
        this.mPendingPosition = 3.4028234663852886e+38f;
        this.mEndRequested = false;
    }

    public SpringAnimation(Object object, androidx.dynamicanimation.animation.FloatPropertyCompat floatPropertyCompat, float value) {
        super(object, floatPropertyCompat);
        this.mSpring = null;
        this.mPendingPosition = 3.4028234663852886e+38f;
        this.mEndRequested = false;
        androidx.dynamicanimation.animation.SpringForce springForce = new androidx.dynamicanimation.animation.SpringForce(value);
        this.mSpring = springForce;
    }

    private void sanityCheck() {
        androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
        if (springForce == null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            throw unsupportedOperationException;
        }
        float value = springForce.getFinalPosition();
        double value2 = (double) value;
        float value3 = this.mMaxValue;
        double value4 = (double) value3;
        int value5 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
        if (value5 > 0) {
            UnsupportedOperationException unsupportedOperationException2 = new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            throw unsupportedOperationException2;
        }
        float value6 = this.mMinValue;
        double value7 = (double) value6;
        int value8 = (value2 == value7 ? 0 : value2 < value7 ? -1 : 1);
        if (value8 < 0) {
            UnsupportedOperationException unsupportedOperationException3 = new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            throw unsupportedOperationException3;
        }
    }

    public void animateToFinalPosition(float value) {
        boolean flag = this.isRunning();
        if (!flag) {
            androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
            if (springForce != null) {
                androidx.dynamicanimation.animation.SpringForce springForce2 = this.mSpring;
                springForce2.setFinalPosition(value);
                this.start();
                return;
            }
            androidx.dynamicanimation.animation.SpringForce springForce3 = new androidx.dynamicanimation.animation.SpringForce(value);
            this.mSpring = springForce3;
            androidx.dynamicanimation.animation.SpringForce springForce4 = this.mSpring;
            springForce4.setFinalPosition(value);
            this.start();
            return;
        }
        this.mPendingPosition = value;
    }

    public boolean canSkipToEnd() {
        androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
        double value = springForce.mDampingRatio;
        int value2 = (value == 0.0d ? 0 : value > 0.0d ? 1 : -1);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public float getAcceleration(float value, float value2) {
        androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
        return springForce.getAcceleration(value, value2);
    }

    public androidx.dynamicanimation.animation.SpringForce getSpring() {
        return this.mSpring;
    }

    public boolean isAtEquilibrium(float value, float value2) {
        androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
        return springForce.isAtEquilibrium(value, value2);
    }

    public androidx.dynamicanimation.animation.SpringAnimation setSpring(androidx.dynamicanimation.animation.SpringForce springForce) {
        this.mSpring = springForce;
        return this;
    }

    public void setValueThreshold(float value) {

    }

    public void skipToEnd() {
        boolean flag = this.canSkipToEnd();
        if (!flag) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
            throw unsupportedOperationException;
        }
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        if (looper != looper2) {
            android.util.AndroidRuntimeException androidRuntimeException = new android.util.AndroidRuntimeException("Animations may only be started on the main thread");
            throw androidRuntimeException;
        }
        boolean flag2 = this.mRunning;
        if (!flag2) {
            return;
        }
        this.mEndRequested = true;
    }

    public void start() {
        this.sanityCheck();
        androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
        float value = this.getValueThreshold();
        double value2 = (double) value;
        springForce.setValueThreshold(value2);
        super.start();
    }

    public boolean updateValueAndVelocity(long value) {
        boolean flag = this.mEndRequested;
        if (!flag) {
            float value2 = this.mPendingPosition;
            int value3 = (value2 == 3.4028234663852886e+38f ? 0 : value2 > 3.4028234663852886e+38f ? 1 : -1);
            if (value3 == 0) {
                androidx.dynamicanimation.animation.SpringForce springForce = this.mSpring;
                float value4 = this.mValue;
                double value5 = (double) value4;
                float value6 = this.mVelocity;
                double value7 = (double) value6;
                androidx.dynamicanimation.animation.DynamicAnimation$MassState massState = springForce.updateValues(value5, value7, value);
                float value8 = massState.mValue;
                this.mValue = value8;
                float value9 = massState.mVelocity;
                this.mVelocity = value9;
                float value10 = this.mValue;
                float value11 = this.mMinValue;
                float value12 = Math.max(value10, value11);
                this.mValue = value12;
                float value13 = this.mMaxValue;
                float value14 = Math.min(value12, value13);
                this.mValue = value14;
                float value15 = this.mVelocity;
                boolean flag2 = this.isAtEquilibrium(value14, value15);
                if (!flag2) {
                    return false;
                }
                androidx.dynamicanimation.animation.SpringForce springForce2 = this.mSpring;
                float value16 = springForce2.getFinalPosition();
                this.mValue = value16;
                this.mVelocity = 0.0f;
                return true;
            }
            androidx.dynamicanimation.animation.SpringForce springForce3 = this.mSpring;
            springForce3.getFinalPosition();
            androidx.dynamicanimation.animation.SpringForce springForce4 = this.mSpring;
            float value17 = this.mValue;
            double value18 = (double) value17;
            float value19 = this.mVelocity;
            double value20 = (double) value19;
            long value21 = (value / 2L);
            androidx.dynamicanimation.animation.DynamicAnimation$MassState massState2 = springForce4.updateValues(value18, value20, value21);
            androidx.dynamicanimation.animation.SpringForce springForce5 = this.mSpring;
            float value22 = this.mPendingPosition;
            springForce5.setFinalPosition(value22);
            this.mPendingPosition = 3.4028234663852886e+38f;
            androidx.dynamicanimation.animation.SpringForce springForce6 = this.mSpring;
            float value23 = massState2.mValue;
            double value24 = (double) value23;
            float value25 = massState2.mVelocity;
            double value26 = (double) value25;
            androidx.dynamicanimation.animation.DynamicAnimation$MassState massState3 = springForce6.updateValues(value24, value26, value21);
            float value27 = massState3.mValue;
            this.mValue = value27;
            float value28 = massState3.mVelocity;
            this.mVelocity = value28;
            float value29 = this.mValue;
            float value30 = this.mMinValue;
            float value31 = Math.max(value29, value30);
            this.mValue = value31;
            float value32 = this.mMaxValue;
            float value33 = Math.min(value31, value32);
            this.mValue = value33;
            float value34 = this.mVelocity;
            boolean flag3 = this.isAtEquilibrium(value33, value34);
            if (!flag3) {
                return false;
            }
            androidx.dynamicanimation.animation.SpringForce springForce7 = this.mSpring;
            float value35 = springForce7.getFinalPosition();
            this.mValue = value35;
            this.mVelocity = 0.0f;
            return true;
        }
        float value36 = this.mPendingPosition;
        int value37 = (value36 == 3.4028234663852886e+38f ? 0 : value36 > 3.4028234663852886e+38f ? 1 : -1);
        if (value37 == 0) {
            androidx.dynamicanimation.animation.SpringForce springForce8 = this.mSpring;
            float value38 = springForce8.getFinalPosition();
            this.mValue = value38;
            this.mVelocity = 0.0f;
            this.mEndRequested = false;
            return true;
        }
        androidx.dynamicanimation.animation.SpringForce springForce9 = this.mSpring;
        springForce9.setFinalPosition(value36);
        this.mPendingPosition = 3.4028234663852886e+38f;
        androidx.dynamicanimation.animation.SpringForce springForce10 = this.mSpring;
        float value39 = springForce10.getFinalPosition();
        this.mValue = value39;
        this.mVelocity = 0.0f;
        this.mEndRequested = false;
        return true;
    }
}
