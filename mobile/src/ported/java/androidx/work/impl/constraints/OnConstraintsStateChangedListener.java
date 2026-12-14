package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
public interface OnConstraintsStateChangedListener {
    void onConstraintsStateChanged(androidx.work.impl.model.WorkSpec workSpec, androidx.work.impl.constraints.ConstraintsState constraintsState);
}
