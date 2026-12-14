package androidx.core.widget;

/** AutoScrollHelper.java */
class AutoScrollHelper$ClampedScroller {
    private long mDeltaTime;
    private int mDeltaX;
    private int mDeltaY;
    private int mEffectiveRampDown;
    private int mRampDownDuration;
    private int mRampUpDuration;
    private long mStartTime;
    private long mStopTime;
    private float mStopValue;
    private float mTargetVelocityX;
    private float mTargetVelocityY;

    public AutoScrollHelper$ClampedScroller() {
        this.mStartTime = -9223372036854775808L;
        this.mStopTime = -1L;
        this.mDeltaTime = 0L;
        this.mDeltaX = 0;
        this.mDeltaY = 0;
    }

    private float getValueAt(long value) {
        long value2 = this.mStartTime;
        int value3 = Long.compare(value, value2);
        if (value3 >= 0) {
            long value4 = this.mStopTime;
            int value5 = Long.compare(value4, 0L);
            if (value5 < 0) {
                long value6 = (value - value2);
                float value7 = (float) value6;
                int value8 = this.mRampUpDuration;
                float value9 = (float) value8;
                float value10 = (value7 / value9);
                float value11 = androidx.core.widget.AutoScrollHelper.constrain(value10, 0.0f, 1.0f);
                return (value11 * 0.5f);
            }
            int value12 = Long.compare(value, value4);
            if (value12 >= 0) {
                long value13 = (value - value4);
                float value14 = this.mStopValue;
                float value15 = (1.0f - value14);
                float value16 = (float) value13;
                int value17 = this.mEffectiveRampDown;
                float value18 = (float) value17;
                float value19 = (value16 / value18);
                float value20 = androidx.core.widget.AutoScrollHelper.constrain(value19, 0.0f, 1.0f);
                float value21 = (value14 * value20);
                return (value15 + value21);
            }
            long value22 = (value - value2);
            float value23 = (float) value22;
            int value24 = this.mRampUpDuration;
            float value25 = (float) value24;
            float value26 = (value23 / value25);
            float value27 = androidx.core.widget.AutoScrollHelper.constrain(value26, 0.0f, 1.0f);
            return (value27 * 0.5f);
        }
        return 0.0f;
    }

    private float interpolateValue(float value) {
        float value2 = (-4.0f * value);
        float value3 = (value2 * value);
        float value4 = (value * 4.0f);
        return (value3 + value4);
    }

    public void computeScrollDelta() {
        long value = this.mDeltaTime;
        int value2 = Long.compare(value, 0L);
        if (value2 == 0) {
            RuntimeException runtimeException = new RuntimeException("Cannot compute scroll delta before calling start()");
            throw runtimeException;
        }
        long value3 = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        float value4 = this.getValueAt(value3);
        float value5 = this.interpolateValue(value4);
        long value6 = this.mDeltaTime;
        long value7 = (value3 - value6);
        this.mDeltaTime = value3;
        float value8 = (float) value7;
        float value9 = (value8 * value5);
        float value10 = this.mTargetVelocityX;
        float value11 = (value10 * value9);
        int value12 = (int) value11;
        this.mDeltaX = value12;
        float value13 = this.mTargetVelocityY;
        float value14 = (value9 * value13);
        int value15 = (int) value14;
        this.mDeltaY = value15;
    }

    public int getDeltaX() {
        return this.mDeltaX;
    }

    public int getDeltaY() {
        return this.mDeltaY;
    }

    public int getHorizontalDirection() {
        float value = this.mTargetVelocityX;
        float value2 = Math.abs(value);
        float value3 = (value / value2);
        return (int) value3;
    }

    public int getVerticalDirection() {
        float value = this.mTargetVelocityY;
        float value2 = Math.abs(value);
        float value3 = (value / value2);
        return (int) value3;
    }

    public boolean isFinished() {
        long value = this.mStopTime;
        int value2 = Long.compare(value, 0L);
        if (value2 <= 0) {
            return false;
        }
        long value3 = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        long value4 = this.mStopTime;
        int value5 = this.mEffectiveRampDown;
        long value6 = (long) value5;
        long value7 = (value4 + value6);
        int value8 = Long.compare(value3, value7);
        if (value8 <= 0) {
            return false;
        }
        return true;
    }

    public void requestStop() {
        long value = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        long value2 = this.mStartTime;
        long value3 = (value - value2);
        int value4 = (int) value3;
        int value5 = this.mRampDownDuration;
        int value6 = androidx.core.widget.AutoScrollHelper.constrain(value4, 0, value5);
        this.mEffectiveRampDown = value6;
        float value7 = this.getValueAt(value);
        this.mStopValue = value7;
        this.mStopTime = value;
    }

    public void setRampDownDuration(int value) {
        this.mRampDownDuration = value;
    }

    public void setRampUpDuration(int value) {
        this.mRampUpDuration = value;
    }

    public void setTargetVelocity(float value, float value2) {
        this.mTargetVelocityX = value;
        this.mTargetVelocityY = value2;
    }

    public void start() {
        long value = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        this.mStartTime = value;
        this.mStopTime = -1L;
        this.mDeltaTime = value;
        this.mStopValue = 0.5f;
        this.mDeltaX = 0;
        this.mDeltaY = 0;
    }
}
