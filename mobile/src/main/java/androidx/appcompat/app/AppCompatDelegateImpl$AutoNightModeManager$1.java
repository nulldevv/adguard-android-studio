package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$AutoNightModeManager$1 extends BroadcastReceiver {
    final AppCompatDelegateImpl$AutoNightModeManager this$1;

    public AppCompatDelegateImpl$AutoNightModeManager$1(AppCompatDelegateImpl$AutoNightModeManager this$1) {
        this.this$1 = this$1;
    }

    public void onReceive(Context context, Intent intent) {
        this.this$1.onChange();
    }
}
