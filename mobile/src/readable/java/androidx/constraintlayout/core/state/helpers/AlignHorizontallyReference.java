package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.State$Helper;

public class AlignHorizontallyReference extends HelperReference {
    private float mBias = 0.5F;

    public AlignHorizontallyReference(State state) {
        super(state, State$Helper.ALIGN_VERTICALLY);
    }

    public void apply() {
        for (Object elementOfvar3 : super.mReferences) {
            ConstraintReference constraintReference = (ConstraintReference) elementOfvar3;
            constraintReference = super.mState.constraints(constraintReference);
            constraintReference.clearHorizontal();
            Object value = super.mStartToStart;
            if (value != null) {
                constraintReference.startToStart(value);
            } else {
                value = super.mStartToEnd;
                if (value != null) {
                    constraintReference.startToEnd(value);
                } else {
                    constraintReference.startToStart(State.PARENT);
                }
            }

            value = super.mEndToStart;
            if (value != null) {
                constraintReference.endToStart(value);
            } else {
                value = super.mEndToEnd;
                if (value != null) {
                    constraintReference.endToEnd(value);
                } else {
                    constraintReference.endToEnd(State.PARENT);
                }
            }

            float mBias = this.mBias;
            if (mBias != 0.5F) {
                constraintReference.horizontalBias(mBias);
            }
        }
    }
}
