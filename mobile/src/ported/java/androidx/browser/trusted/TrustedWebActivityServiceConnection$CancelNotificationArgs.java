package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$CancelNotificationArgs {
    public final int platformId;
    public final String platformTag;

    public TrustedWebActivityServiceConnection$CancelNotificationArgs(String text, int value) {
        this.platformTag = text;
        this.platformId = value;
    }

    public static androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs fromBundle(android.os.Bundle bundle) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
        String text = ((android.os.BaseBundle) bundle).getString("android.support.customtabs.trusted.PLATFORM_TAG");
        int value = ((android.os.BaseBundle) bundle).getInt("android.support.customtabs.trusted.PLATFORM_ID");
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs(text, value);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.platformTag;
        ((android.os.BaseBundle) bundle).putString("android.support.customtabs.trusted.PLATFORM_TAG", text);
        int value = this.platformId;
        ((android.os.BaseBundle) bundle).putInt("android.support.customtabs.trusted.PLATFORM_ID", value);
        return bundle;
    }
}
