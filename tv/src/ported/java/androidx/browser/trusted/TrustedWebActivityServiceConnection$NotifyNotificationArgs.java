package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$NotifyNotificationArgs {
    public final String channelName;
    public final android.app.Notification notification;
    public final int platformId;
    public final String platformTag;

    public TrustedWebActivityServiceConnection$NotifyNotificationArgs(String text, int value, android.app.Notification notification, String text2) {
        this.platformTag = text;
        this.platformId = value;
        this.notification = notification;
        this.channelName = text2;
    }

    public static androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs fromBundle(android.os.Bundle bundle) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.NOTIFICATION");
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
        String text = ((android.os.BaseBundle) bundle).getString("android.support.customtabs.trusted.PLATFORM_TAG");
        int value = ((android.os.BaseBundle) bundle).getInt("android.support.customtabs.trusted.PLATFORM_ID");
        android.os.Parcelable parcelable = bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION");
        android.app.Notification notification = (android.app.Notification) parcelable;
        String text2 = ((android.os.BaseBundle) bundle).getString("android.support.customtabs.trusted.CHANNEL_NAME");
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs(text, value, notification, text2);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.platformTag;
        ((android.os.BaseBundle) bundle).putString("android.support.customtabs.trusted.PLATFORM_TAG", text);
        int value = this.platformId;
        ((android.os.BaseBundle) bundle).putInt("android.support.customtabs.trusted.PLATFORM_ID", value);
        android.app.Notification notification2 = this.notification;
        bundle.putParcelable("android.support.customtabs.trusted.NOTIFICATION", (android.os.Parcelable) notification2);
        String text2 = this.channelName;
        ((android.os.BaseBundle) bundle).putString("android.support.customtabs.trusted.CHANNEL_NAME", text2);
        return bundle;
    }
}
