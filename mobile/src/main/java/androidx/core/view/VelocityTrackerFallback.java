package androidx.core.view;

import android.view.MotionEvent;

class VelocityTrackerFallback {
    private static final long ASSUME_POINTER_STOPPED_MS = 40L;
    private static final int HISTORY_SIZE = 20;
    private static final long RANGE_MS = 100L;
    private int mDataPointsBufferLastUsedIndex;
    private int mDataPointsBufferSize;
    private final long[] mEventTimes;
    private float mLastComputedVelocity;
    private final float[] mMovements = new float[20];

    public VelocityTrackerFallback() {
        this.mEventTimes = new long[20];
        this.mLastComputedVelocity = 0.0F;
        this.mDataPointsBufferSize = 0;
        this.mDataPointsBufferLastUsedIndex = 0;
    }

    private void clear() {
        this.mDataPointsBufferSize = 0;
        this.mLastComputedVelocity = 0.0F;
    }

    private float getCurrentVelocity() {
        int mDataPointsBufferSize = this.mDataPointsBufferSize;
        if (mDataPointsBufferSize < 2) {
            return 0.0F;
        } else {
            int mDataPointsBufferLastUsedIndex = this.mDataPointsBufferLastUsedIndex;
            mDataPointsBufferSize = (mDataPointsBufferLastUsedIndex + 20 - (mDataPointsBufferSize - 1)) % 20;
            long number = this.mEventTimes[mDataPointsBufferLastUsedIndex];

            while (true) {
                long[] mEventTimes = this.mEventTimes;
                long number2 = mEventTimes[mDataPointsBufferSize];
                if (number - number2 <= 100L) {
                    mDataPointsBufferLastUsedIndex = this.mDataPointsBufferSize;
                    if (mDataPointsBufferLastUsedIndex < 2) {
                        return 0.0F;
                    } else if (mDataPointsBufferLastUsedIndex == 2) {
                        mDataPointsBufferSize = (mDataPointsBufferSize + 1) % 20;
                        number = mEventTimes[mDataPointsBufferSize];
                        return number2 == number ? 0.0F : this.mMovements[mDataPointsBufferSize] / (float)(number - number2);
                    } else {
                        mDataPointsBufferLastUsedIndex = 0;
                        float amount = 0.0F;

                        for (int index = 0; mDataPointsBufferLastUsedIndex < this.mDataPointsBufferSize - 1; mDataPointsBufferLastUsedIndex++) {
                            int number3 = mDataPointsBufferLastUsedIndex + mDataPointsBufferSize;
                            mEventTimes = this.mEventTimes;
                            number2 = mEventTimes[number3 % 20];
                            int number4 = (number3 + 1) % 20;
                            if (mEventTimes[number4] != number2) {
                                number3 = index + 1;
                                float amount2 = kineticEnergyToVelocity(amount);
                                float amount3 = this.mMovements[number4] / (float)(this.mEventTimes[number4] - number2);
                                amount3 = amount + (amount3 - amount2) * Math.abs(amount3);
                                index = number3;
                                amount = amount3;
                                if (number3 == 1) {
                                    amount = amount3 * 0.5F;
                                    index = number3;
                                }
                            }
                        }

                        return kineticEnergyToVelocity(amount);
                    }
                }

                this.mDataPointsBufferSize--;
                mDataPointsBufferSize = (mDataPointsBufferSize + 1) % 20;
            }
        }
    }

    private static float kineticEnergyToVelocity(float amount) {
        float amount2;
        if (amount < 0.0F) {
            amount2 = -1.0F;
        } else {
            amount2 = 1.0F;
        }

        return amount2 * (float)Math.sqrt(Math.abs(amount) * 2.0F);
    }

    public void addMovement(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.mDataPointsBufferSize != 0 && eventTime - this.mEventTimes[this.mDataPointsBufferLastUsedIndex] > 40L) {
            this.clear();
        }

        int number = (this.mDataPointsBufferLastUsedIndex + 1) % 20;
        this.mDataPointsBufferLastUsedIndex = number;
        int mDataPointsBufferSize = this.mDataPointsBufferSize;
        if (mDataPointsBufferSize != 20) {
            this.mDataPointsBufferSize = mDataPointsBufferSize + 1;
        }

        this.mMovements[number] = motionEvent.getAxisValue(26);
        this.mEventTimes[this.mDataPointsBufferLastUsedIndex] = eventTime;
    }

    public void computeCurrentVelocity(int number) {
        this.computeCurrentVelocity(number, Float.MAX_VALUE);
    }

    public void computeCurrentVelocity(int number, float amount) {
        float currentVelocity = this.getCurrentVelocity() * number;
        this.mLastComputedVelocity = currentVelocity;
        if (currentVelocity < -Math.abs(amount)) {
            this.mLastComputedVelocity = -Math.abs(amount);
        } else if (this.mLastComputedVelocity > Math.abs(amount)) {
            this.mLastComputedVelocity = Math.abs(amount);
        }
    }

    public float getAxisVelocity(int number) {
        return number != 26 ? 0.0F : this.mLastComputedVelocity;
    }
}
