package androidx.browser.trusted;

import android.os.Bundle;

/** TrustedWebActivityDisplayMode.java */
public class TrustedWebActivityDisplayMode$DefaultMode implements TrustedWebActivityDisplayMode {
    private static final int ID = 0;

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
        return bundle;
    }
}
