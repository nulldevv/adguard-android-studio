package androidx.browser.trusted;

/** TrustedWebActivityDisplayMode.java */
public class TrustedWebActivityDisplayMode$ImmersiveMode implements androidx.browser.trusted.TrustedWebActivityDisplayMode {
    private static final int ID = 1;
    public static final String KEY_CUTOUT_MODE = "androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE";
    public static final String KEY_STICKY = "androidx.browser.trusted.displaymode.KEY_STICKY";
    private final boolean mIsSticky;
    private final int mLayoutInDisplayCutoutMode;

    public TrustedWebActivityDisplayMode$ImmersiveMode(boolean flag, int value) {
        this.mIsSticky = flag;
        this.mLayoutInDisplayCutoutMode = value;
    }

    public static androidx.browser.trusted.TrustedWebActivityDisplayMode fromBundle(android.os.Bundle bundle) {
        boolean flag = ((android.os.BaseBundle) bundle).getBoolean("androidx.browser.trusted.displaymode.KEY_STICKY");
        int value = ((android.os.BaseBundle) bundle).getInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE");
        androidx.browser.trusted.TrustedWebActivityDisplayMode$ImmersiveMode immersiveMode = new androidx.browser.trusted.TrustedWebActivityDisplayMode$ImmersiveMode(flag, value);
        return immersiveMode;
    }

    public boolean isSticky() {
        return this.mIsSticky;
    }

    public int layoutInDisplayCutoutMode() {
        return this.mLayoutInDisplayCutoutMode;
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        ((android.os.BaseBundle) bundle).putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
        boolean flag = this.mIsSticky;
        ((android.os.BaseBundle) bundle).putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", flag);
        int value = this.mLayoutInDisplayCutoutMode;
        ((android.os.BaseBundle) bundle).putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", value);
        return bundle;
    }
}
