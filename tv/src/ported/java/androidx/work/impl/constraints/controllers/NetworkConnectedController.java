package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class NetworkConnectedController extends androidx.work.impl.constraints.controllers.ConstraintController {
    private final int reason;

    public NetworkConnectedController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
        super(tracker);
        kotlin.jvm.internal.p.f((Object) tracker, "tracker");
        this.reason = 7;
    }

    public int getReason() {
        return this.reason;
    }

    public boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.f((Object) workSpec, "workSpec");
        androidx.work.Constraints constraints = workSpec.constraints;
        androidx.work.NetworkType networkType = constraints.getRequiredNetworkType();
        androidx.work.NetworkType networkType2 = androidx.work.NetworkType.CONNECTED;
        if (networkType != networkType2) {
            return false;
        }
        return true;
    }

    public boolean isConstrained(androidx.work.impl.constraints.NetworkState value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        boolean flag = value.isConnected();
        if (!flag) {
            return true;
        }
        boolean flag2 = value.isValidated();
        if (flag2) {
            return false;
        }
        return true;
    }

    public boolean isConstrained(Object object) {
        androidx.work.impl.constraints.NetworkState networkState = (androidx.work.impl.constraints.NetworkState) object;
        return this.isConstrained(networkState);
    }
}
