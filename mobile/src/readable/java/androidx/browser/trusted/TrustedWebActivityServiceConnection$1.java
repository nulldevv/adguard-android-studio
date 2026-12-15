package androidx.browser.trusted;

import android.os.Bundle;
import android.support.customtabs.trusted.a$a;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$1 extends a$a {
    final TrustedWebActivityCallback val$callback;

    public TrustedWebActivityServiceConnection$1(TrustedWebActivityCallback val$callback) {
        this.val$callback = val$callback;
    }

    public void onExtraCallback(String text, Bundle bundle) {
        this.val$callback.onExtraCallback(text, bundle);
    }
}
