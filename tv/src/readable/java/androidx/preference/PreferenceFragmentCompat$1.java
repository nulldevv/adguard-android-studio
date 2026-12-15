package androidx.preference;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/** PreferenceFragmentCompat.java */
class PreferenceFragmentCompat$1 extends Handler {
    final PreferenceFragmentCompat this$0;

    public PreferenceFragmentCompat$1(PreferenceFragmentCompat this$0, Looper looper) {
        super(looper);
        this.this$0 = this$0;
    }

    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.this$0.bindPreferences();
        }
    }
}
