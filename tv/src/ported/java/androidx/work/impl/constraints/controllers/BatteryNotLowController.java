package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class BatteryNotLowController extends androidx.work.impl.constraints.controllers.ConstraintController {
    private final int reason;

    public BatteryNotLowController(androidx.work.impl.constraints.trackers.BatteryNotLowTracker tracker) {
        super((androidx.work.impl.constraints.trackers.ConstraintTracker) tracker);
        kotlin.jvm.internal.p.f((Object) tracker, "tracker");
        this.reason = 5;
    }

    public int getReason() {
        return this.reason;
    }

    public boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.f((Object) workSpec, "workSpec");
        androidx.work.Constraints constraints = workSpec.constraints;
        return constraints.requiresBatteryNotLow();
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
