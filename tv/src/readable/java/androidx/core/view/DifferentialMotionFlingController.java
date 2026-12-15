package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.core.view.DifferentialMotionFlingController$DifferentialVelocityProvider;
import androidx.core.view.DifferentialMotionFlingController$FlingVelocityThresholdCalculator;

public class DifferentialMotionFlingController {
    private final Context mContext;
    private final int[] mFlingVelocityThresholds;
    private float mLastFlingVelocity;
    private int mLastProcessedAxis = -1;
    private int mLastProcessedDeviceId;
    private int mLastProcessedSource = -1;
    private final DifferentialMotionFlingTarget mTarget;
    private final DifferentialMotionFlingController$DifferentialVelocityProvider mVelocityProvider;
    private final DifferentialMotionFlingController$FlingVelocityThresholdCalculator mVelocityThresholdCalculator;
    private VelocityTracker mVelocityTracker;

    public DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget) {
        this(context, differentialMotionFlingTarget, new q(), new r());
    }

    public DifferentialMotionFlingController(
        Context var1, DifferentialMotionFlingTarget var2, DifferentialMotionFlingController$FlingVelocityThresholdCalculator var3, DifferentialMotionFlingController$DifferentialVelocityProvider var4
    ) {
        this.mLastProcessedDeviceId = -1;
        this.mFlingVelocityThresholds = new int[]{Integer.MAX_VALUE, 0};
        this.mContext = var1;
        this.mTarget = var2;
        this.mVelocityThresholdCalculator = var3;
        this.mVelocityProvider = var4;
    }

    public static void a(Context context, int[] indices, MotionEvent motionEvent, int number) {
        calculateFlingVelocityThresholds(context, indices, motionEvent, number);
    }

    public static float b(VelocityTracker velocityTracker, MotionEvent motionEvent, int number) {
        return getCurrentVelocity(velocityTracker, motionEvent, number);
    }

    private static void calculateFlingVelocityThresholds(Context context, int[] indices, MotionEvent motionEvent, int number) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        indices[0] = ViewConfigurationCompat.getScaledMinimumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), number, motionEvent.getSource());
        indices[1] = ViewConfigurationCompat.getScaledMaximumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), number, motionEvent.getSource());
    }

    private boolean calculateFlingVelocityThresholds(MotionEvent motionEvent, int mLastProcessedAxis) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.mLastProcessedSource == source && this.mLastProcessedDeviceId == deviceId && this.mLastProcessedAxis == mLastProcessedAxis) {
            return false;
        } else {
            this.mVelocityThresholdCalculator.calculateFlingVelocityThresholds(this.mContext, this.mFlingVelocityThresholds, motionEvent, mLastProcessedAxis);
            this.mLastProcessedSource = source;
            this.mLastProcessedDeviceId = deviceId;
            this.mLastProcessedAxis = mLastProcessedAxis;
            return true;
        }
    }

    private float getCurrentVelocity(MotionEvent motionEvent, int number) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }

        return this.mVelocityProvider.getCurrentVelocity(this.mVelocityTracker, motionEvent, number);
    }

    private static float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int number) {
        VelocityTrackerCompat.addMovement(velocityTracker, motionEvent);
        VelocityTrackerCompat.computeCurrentVelocity(velocityTracker, 1000);
        return VelocityTrackerCompat.getAxisVelocity(velocityTracker, number);
    }

    public void onMotionEvent(MotionEvent motionEvent, int number) {
        boolean flag = this.calculateFlingVelocityThresholds(motionEvent, number);
        if (this.mFlingVelocityThresholds[0] == Integer.MAX_VALUE) {
            VelocityTracker mVelocityTracker = this.mVelocityTracker;
            if (mVelocityTracker != null) {
                mVelocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        } else {
            float currentVelocity = this.getCurrentVelocity(motionEvent, number) * this.mTarget.getScaledScrollFactor();
            float amount = Math.signum(currentVelocity);
            float amount2 = 0.0F;
            if (flag || amount != Math.signum(this.mLastFlingVelocity) && amount != 0.0F) {
                this.mTarget.stopDifferentialMotionFling();
            }

            amount = Math.abs(currentVelocity);
            int[] mFlingVelocityThresholds = this.mFlingVelocityThresholds;
            if (!(amount < mFlingVelocityThresholds[0])) {
                number = mFlingVelocityThresholds[1];
                currentVelocity = Math.max((float)(-number), Math.min(currentVelocity, (float)number));
                if (this.mTarget.startDifferentialMotionFling(currentVelocity)) {
                    amount2 = currentVelocity;
                }

                this.mLastFlingVelocity = amount2;
            }
        }
    }
}
