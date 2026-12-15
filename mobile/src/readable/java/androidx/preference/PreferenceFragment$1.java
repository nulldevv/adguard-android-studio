package androidx.preference;

import android.os.Handler;
import android.os.Message;

/** PreferenceFragment.java */
class PreferenceFragment$1 extends Handler {
    final PreferenceFragment this$0;

    public PreferenceFragment$1(PreferenceFragment this$0) {
        this.this$0 = this$0;
    }

    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.this$0.bindPreferences();
        }
    }
}
