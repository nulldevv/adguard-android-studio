package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class NetworkUnmeteredController extends androidx.work.impl.constraints.controllers.ConstraintController {
    private final int reason;

    public NetworkUnmeteredController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
        super(tracker);
        kotlin.jvm.internal.p.g((Object) tracker, "tracker");
        this.reason = 7;
    }

    public int getReason() {
        return this.reason;
    }

    public boolean hasConstraint(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.g((Object) workSpec, "workSpec");
        androidx.work.Constraints constraints = workSpec.constraints;
        androidx.work.NetworkType networkType = constraints.getRequiredNetworkType();
        androidx.work.NetworkType networkType2 = androidx.work.NetworkType.UNMETERED;
        if (networkType == networkType2) {
            return true;
        }
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            return false;
        }
        androidx.work.NetworkType networkType3 = androidx.work.NetworkType.TEMPORARILY_UNMETERED;
        if (networkType != networkType3) {
            return false;
        }
        return true;
    }

    public boolean isConstrained(androidx.work.impl.constraints.NetworkState value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        boolean flag = value.isConnected();
        if (!flag) {
            return true;
        }
        boolean flag2 = value.isMetered();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean isConstrained(Object object) {
        androidx.work.impl.constraints.NetworkState networkState = (androidx.work.impl.constraints.NetworkState) object;
        return this.isConstrained(networkState);
    }
}
