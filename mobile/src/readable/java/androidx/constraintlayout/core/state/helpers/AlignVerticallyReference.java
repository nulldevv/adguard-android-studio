package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.State$Helper;

public class AlignVerticallyReference extends HelperReference {
    private float mBias = 0.5F;

    public AlignVerticallyReference(State state) {
        super(state, State$Helper.ALIGN_VERTICALLY);
    }

    public void apply() {
        for (Object elementOfvar3 : super.mReferences) {
            ConstraintReference constraintReference = (ConstraintReference) elementOfvar3;
            constraintReference = super.mState.constraints(constraintReference);
            constraintReference.clearVertical();
            Object value = super.mTopToTop;
            if (value != null) {
                constraintReference.topToTop(value);
            } else {
                value = super.mTopToBottom;
                if (value != null) {
                    constraintReference.topToBottom(value);
                } else {
                    constraintReference.topToTop(State.PARENT);
                }
            }

            value = super.mBottomToTop;
            if (value != null) {
                constraintReference.bottomToTop(value);
            } else {
                value = super.mBottomToBottom;
                if (value != null) {
                    constraintReference.bottomToBottom(value);
                } else {
                    constraintReference.bottomToBottom(State.PARENT);
                }
            }

            float mBias = this.mBias;
            if (mBias != 0.5F) {
                constraintReference.verticalBias(mBias);
            }
        }
    }
}
