package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
final class WorkConstraintsTrackerKt$listen$1$1 implements S8.f {
    final androidx.work.impl.constraints.OnConstraintsStateChangedListener $listener;
    final androidx.work.impl.model.WorkSpec $spec;

    public WorkConstraintsTrackerKt$listen$1$1(androidx.work.impl.constraints.OnConstraintsStateChangedListener onConstraintsStateChangedListener, androidx.work.impl.model.WorkSpec workSpec) {
        this.$listener = onConstraintsStateChangedListener;
        this.$spec = workSpec;
    }

    public final Object emit(androidx.work.impl.constraints.ConstraintsState constraintsState, j7.d item) {
        androidx.work.impl.constraints.OnConstraintsStateChangedListener onConstraintsStateChangedListener = this.$listener;
        androidx.work.impl.model.WorkSpec workSpec = this.$spec;
        onConstraintsStateChangedListener.onConstraintsStateChanged(workSpec, constraintsState);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object emit(Object object, j7.d item) {
        androidx.work.impl.constraints.ConstraintsState constraintsState = (androidx.work.impl.constraints.ConstraintsState) object;
        return this.emit(constraintsState, item);
    }
}
