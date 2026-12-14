package lowered.androidx.work.impl.constraints.trackers;

/** androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1 */
public final class BroadcastReceiverConstraintTracker$broadcastReceiver$1 {
    /** Landroidx/work/impl/constraints/trackers/BroadcastReceiverConstraintTracker; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/constraints/trackers/BroadcastReceiverConstraintTracker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1) self).this$0 = arg1;
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "intent";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = ((api.androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1) self).this$0;
        ((api.androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker) arg1).onBroadcastReceive(arg2);
        return;
    }
}
