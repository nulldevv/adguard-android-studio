package androidx.browser.trusted;

/** TrustedWebActivityDisplayMode.java */
public interface TrustedWebActivityDisplayMode {
    public static final String KEY_ID = "androidx.browser.trusted.displaymode.KEY_ID";

    static androidx.browser.trusted.TrustedWebActivityDisplayMode fromBundle(android.os.Bundle bundle) {
        int value = ((android.os.BaseBundle) bundle).getInt("androidx.browser.trusted.displaymode.KEY_ID");
        if (value == 1) {
            return androidx.browser.trusted.TrustedWebActivityDisplayMode$ImmersiveMode.fromBundle(bundle);
        }
        androidx.browser.trusted.TrustedWebActivityDisplayMode$DefaultMode defaultMode = new androidx.browser.trusted.TrustedWebActivityDisplayMode$DefaultMode();
        return defaultMode;
    }

    android.os.Bundle toBundle();
}
