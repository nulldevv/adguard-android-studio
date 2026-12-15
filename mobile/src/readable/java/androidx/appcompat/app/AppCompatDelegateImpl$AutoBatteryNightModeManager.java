package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.appcompat.app.AppCompatDelegateImpl$Api21Impl;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$AutoBatteryNightModeManager extends AppCompatDelegateImpl$AutoNightModeManager {
    private final PowerManager mPowerManager;
    final AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$AutoBatteryNightModeManager(AppCompatDelegateImpl this$0, Context context) {
        super(this$0);
        this.this$0 = this$0;
        this.mPowerManager = (PowerManager)context.getApplicationContext().getSystemService("power");
    }

    public IntentFilter createIntentFilterForBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return intentFilter;
    }

    public int getApplyableNightMode() {
        byte octet;
        if (AppCompatDelegateImpl$Api21Impl.isPowerSaveMode(this.mPowerManager)) {
            octet = 2;
        } else {
            octet = 1;
        }

        return octet;
    }

    public void onChange() {
        this.this$0.applyDayNight();
    }
}
