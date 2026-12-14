package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public abstract class ConstraintController {
    private final androidx.work.impl.constraints.trackers.ConstraintTracker tracker;

    public ConstraintController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
        kotlin.jvm.internal.p.f((Object) tracker, "tracker");
        this.tracker = tracker;
    }

    public static final androidx.work.impl.constraints.trackers.ConstraintTracker access$getTracker$p(androidx.work.impl.constraints.controllers.ConstraintController constraintController) {
        return constraintController.tracker;
    }

    public static void getReason$annotations() {

    }

    public abstract int getReason();

    public abstract boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec);

    public final boolean isConstrained(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.f((Object) workSpec, "workSpec");
        boolean flag = this.hasConstraint(workSpec);
        if (!flag) {
            return false;
        }
        androidx.work.impl.constraints.trackers.ConstraintTracker constraintTracker = this.tracker;
        Object object = constraintTracker.readSystemState();
        boolean flag2 = this.isConstrained(object);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public abstract boolean isConstrained(Object object);

    public final a8.e track() {
        androidx.work.impl.constraints.controllers.ConstraintController$track$1 item = new androidx.work.impl.constraints.controllers.ConstraintController$track$1(this, (r6.d) null);
        return a8.g.c((kotlin.jvm.functions.Function2) item);
    }
}
