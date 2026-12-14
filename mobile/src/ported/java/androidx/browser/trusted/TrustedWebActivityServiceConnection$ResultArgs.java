package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$ResultArgs {
    public final boolean success;

    public TrustedWebActivityServiceConnection$ResultArgs(boolean flag) {
        this.success = flag;
    }

    public static androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs fromBundle(android.os.Bundle bundle) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.NOTIFICATION_SUCCESS");
        boolean flag = ((android.os.BaseBundle) bundle).getBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS");
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs(flag);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        boolean flag = this.success;
        ((android.os.BaseBundle) bundle).putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", flag);
        return bundle;
    }
}
