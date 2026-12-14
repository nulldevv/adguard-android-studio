package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class StorageNotLowController extends androidx.work.impl.constraints.controllers.ConstraintController {
    private final int reason;

    public StorageNotLowController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
        super(tracker);
        kotlin.jvm.internal.p.g((Object) tracker, "tracker");
        this.reason = 9;
    }

    public int getReason() {
        return this.reason;
    }

    public boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.g((Object) workSpec, "workSpec");
        androidx.work.Constraints constraints = workSpec.constraints;
        return constraints.requiresStorageNotLow();
    }

    public boolean isConstrained(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        return this.isConstrained(flag);
    }

    public boolean isConstrained(boolean flag) {
        return (flag ^ true);
    }
}
