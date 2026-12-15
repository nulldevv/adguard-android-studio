package androidx.core.content.pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.IntentSender.SendIntentException;

/** ShortcutManagerCompat.java */
class ShortcutManagerCompat$1 extends BroadcastReceiver {
    final IntentSender val$callback;

    public ShortcutManagerCompat$1(IntentSender val$callback) {
        this.val$callback = val$callback;
    }

    public void onReceive(Context context, Intent intent) {
        try {
            this.val$callback.sendIntent(context, 0, null, null, null);
        } catch (SendIntentException sendIntentException) {
        }
    }
}
