package androidx.constraintlayout.motion.widget;

import android.os.Bundle;
import androidx.constraintlayout.motion.widget.MotionLayout$TransitionState;

/** MotionLayout.java */
class MotionLayout$StateCache {
    final String KeyEndState;
    final String KeyProgress;
    final String KeyStartState;
    final String KeyVelocity;
    int endState;
    float mProgress;
    float mVelocity;
    int startState;
    final MotionLayout this$0;

    public MotionLayout$StateCache(MotionLayout this$0) {
        this.this$0 = this$0;
        this.mProgress = Float.NaN;
        this.mVelocity = Float.NaN;
        this.startState = -1;
        this.endState = -1;
        this.KeyProgress = "motion.progress";
        this.KeyVelocity = "motion.velocity";
        this.KeyStartState = "motion.StartState";
        this.KeyEndState = "motion.EndState";
    }

    public void apply() {
        int startState = this.startState;
        if (startState != -1 || this.endState != -1) {
            if (startState == -1) {
                this.this$0.transitionToState(this.endState);
            } else {
                int endState = this.endState;
                if (endState == -1) {
                    this.this$0.setState(startState, -1, -1);
                } else {
                    this.this$0.setTransition(startState, endState);
                }
            }

            this.this$0.setState(MotionLayout$TransitionState.SETUP);
        }

        if (Float.isNaN(this.mVelocity)) {
            if (!Float.isNaN(this.mProgress)) {
                this.this$0.setProgress(this.mProgress);
            }
        } else {
            this.this$0.setProgress(this.mProgress, this.mVelocity);
            this.mProgress = Float.NaN;
            this.mVelocity = Float.NaN;
            this.startState = -1;
            this.endState = -1;
        }
    }

    public Bundle getTransitionState() {
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", this.mProgress);
        bundle.putFloat("motion.velocity", this.mVelocity);
        bundle.putInt("motion.StartState", this.startState);
        bundle.putInt("motion.EndState", this.endState);
        return bundle;
    }

    public void recordState() {
        this.endState = MotionLayout.access$100(this.this$0);
        this.startState = MotionLayout.access$200(this.this$0);
        this.mVelocity = this.this$0.getVelocity();
        this.mProgress = this.this$0.getProgress();
    }

    public void setEndState(int endState) {
        this.endState = endState;
    }

    public void setProgress(float mProgress) {
        this.mProgress = mProgress;
    }

    public void setStartState(int startState) {
        this.startState = startState;
    }

    public void setTransitionState(Bundle bundle) {
        this.mProgress = bundle.getFloat("motion.progress");
        this.mVelocity = bundle.getFloat("motion.velocity");
        this.startState = bundle.getInt("motion.StartState");
        this.endState = bundle.getInt("motion.EndState");
    }

    public void setVelocity(float mVelocity) {
        this.mVelocity = mVelocity;
    }
}
