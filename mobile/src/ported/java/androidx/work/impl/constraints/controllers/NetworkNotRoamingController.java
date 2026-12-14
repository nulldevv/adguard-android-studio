package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class NetworkNotRoamingController extends androidx.work.impl.constraints.controllers.ConstraintController {
    public static final androidx.work.impl.constraints.controllers.NetworkNotRoamingController$Companion Companion;
    private static final String TAG;
    private final int reason;

    static {
        androidx.work.impl.constraints.controllers.NetworkNotRoamingController$Companion companion = new androidx.work.impl.constraints.controllers.NetworkNotRoamingController$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        String text = androidx.work.Logger.tagWithPrefix("NetworkNotRoamingCtrlr");
        kotlin.jvm.internal.p.f((Object) text, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        TAG = text;
    }

    public NetworkNotRoamingController(androidx.work.impl.constraints.trackers.ConstraintTracker tracker) {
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
        androidx.work.NetworkType networkType2 = androidx.work.NetworkType.NOT_ROAMING;
        if (networkType != networkType2) {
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
        boolean flag2 = value.isNotRoaming();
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
