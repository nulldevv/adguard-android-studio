package androidx.appcompat.app;

import android.content.IntentFilter;
import androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$AutoTimeNightModeManager extends AppCompatDelegateImpl$AutoNightModeManager {
    private final TwilightManager mTwilightManager;
    final AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$AutoTimeNightModeManager(AppCompatDelegateImpl this$0, TwilightManager mTwilightManager) {
        super(this$0);
        this.this$0 = this$0;
        this.mTwilightManager = mTwilightManager;
    }

    public IntentFilter createIntentFilterForBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    public int getApplyableNightMode() {
        byte octet;
        if (this.mTwilightManager.isNight()) {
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
