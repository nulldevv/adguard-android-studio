package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class BatteryChargingController extends androidx.work.impl.constraints.controllers.ConstraintController {
    private final int reason;

    public BatteryChargingController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
        super(tracker);
        kotlin.jvm.internal.p.f((Object) tracker, "tracker");
        this.reason = 6;
    }

    public int getReason() {
        return this.reason;
    }

    public boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.f((Object) workSpec, "workSpec");
        androidx.work.Constraints constraints = workSpec.constraints;
        return constraints.requiresCharging();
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
