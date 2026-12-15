package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.content.BroadcastReceiver.PendingResult;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.utils.PackageManagerHelper;

/** ConstraintProxyUpdateReceiver.java */
class ConstraintProxyUpdateReceiver$1 implements Runnable {
    final ConstraintProxyUpdateReceiver this$0;
    final Context val$context;
    final Intent val$intent;
    final PendingResult val$pendingResult;

    public ConstraintProxyUpdateReceiver$1(ConstraintProxyUpdateReceiver this$0, Intent val$intent, Context val$context, PendingResult val$pendingResult) {
        this.this$0 = this$0;
        this.val$intent = val$intent;
        this.val$context = val$context;
        this.val$pendingResult = val$pendingResult;
    }

    public void run() {
        try {
            boolean booleanExtra = this.val$intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra2 = this.val$intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean booleanExtra3 = this.val$intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra4 = this.val$intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            StringBuilder builder = new StringBuilder();
            builder.append("Updating proxies: (BatteryNotLowProxy (");
            builder.append(booleanExtra);
            builder.append("), BatteryChargingProxy (");
            builder.append(booleanExtra2);
            builder.append("), StorageNotLowProxy (");
            builder.append(booleanExtra3);
            builder.append("), NetworkStateProxy (");
            builder.append(booleanExtra4);
            builder.append("), ");
            String text = builder.toString();
            Logger.get().debug(ConstraintProxyUpdateReceiver.TAG, text);
            PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
            PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
            PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
            PackageManagerHelper.setComponentEnabled(this.val$context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
        } finally {
            this.val$pendingResult.finish();
        }
    }
}
