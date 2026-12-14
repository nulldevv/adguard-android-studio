package lowered.androidx.work.impl.background.systemalarm;

/** androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1 */
public final class ConstraintProxyUpdateReceiver$1 {
    /** Landroidx/work/impl/background/systemalarm/ConstraintProxyUpdateReceiver; */
    public Object this$0;
    /** Landroid/content/Context; */
    public Object val$context;
    /** Landroid/content/Intent; */
    public Object val$intent;
    /** Landroid/content/BroadcastReceiver$PendingResult; */
    public Object val$pendingResult;

    /** <init>(Landroidx/work/impl/background/systemalarm/ConstraintProxyUpdateReceiver;Landroid/content/Intent;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).this$0 = arg1;
        ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$intent = arg2;
        ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$context = arg3;
        ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$pendingResult = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$intent;
                        o1 = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";
                        i2 = 0;
                        o2 = null;
                        i0 = ((api.android.content.Intent) o0).getBooleanExtra(o1, i2);
                        o1 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$intent;
                        o3 = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
                        i1 = ((api.android.content.Intent) o1).getBooleanExtra(o3, i2);
                        o3 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$intent;
                        o4 = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
                        i3 = ((api.android.content.Intent) o3).getBooleanExtra(o4, i2);
                        o4 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$intent;
                        o5 = "KEY_NETWORK_STATE_PROXY_ENABLED";
                        i2 = ((api.android.content.Intent) o4).getBooleanExtra(o5, i2);
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Updating proxies: (BatteryNotLowProxy (";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$3(i0);
                        o5 = "), BatteryChargingProxy (";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$3(i1);
                        o5 = "), StorageNotLowProxy (";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$3(i3);
                        o5 = "), NetworkStateProxy (";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$3(i2);
                        o5 = "), ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        o5 = api.androidx.work.Logger.get();
                        o6 = api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.TAG;
                        ((api.androidx.work.Logger) o5).debug(o6, o4);
                        o4 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$context;
                        o5 = api.androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy.class;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o4, o5, i0);
                        o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$context;
                        o4 = api.androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy.class;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o0, o4, i1);
                        o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$context;
                        o1 = api.androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy.class;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o0, o1, i3);
                        o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$context;
                        o1 = api.androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy.class;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o0, o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$pendingResult;
                    ((api.android.content.BroadcastReceiver$PendingResult) o0).finish();
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$1) self).val$pendingResult;
                    ((api.android.content.BroadcastReceiver$PendingResult) o1).finish();
                    throw (Throwable) o0;
            }
        }
    }
}
