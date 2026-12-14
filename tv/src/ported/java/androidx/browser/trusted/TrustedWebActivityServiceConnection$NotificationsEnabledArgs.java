package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$NotificationsEnabledArgs {
    public final String channelName;

    public TrustedWebActivityServiceConnection$NotificationsEnabledArgs(String text) {
        this.channelName = text;
    }

    public static androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs fromBundle(android.os.Bundle bundle) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
        String text = ((android.os.BaseBundle) bundle).getString("android.support.customtabs.trusted.CHANNEL_NAME");
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs(text);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.channelName;
        ((android.os.BaseBundle) bundle).putString("android.support.customtabs.trusted.CHANNEL_NAME", text);
        return bundle;
    }
}
