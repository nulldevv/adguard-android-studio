package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
class TrustedWebActivityServiceConnection$ActiveNotificationsArgs {
    public final android.os.Parcelable[] notifications;

    public TrustedWebActivityServiceConnection$ActiveNotificationsArgs(android.os.Parcelable[] array) {
        this.notifications = array;
    }

    public static androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs fromBundle(android.os.Bundle bundle) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection.ensureBundleContains(bundle, "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS");
        android.os.Parcelable[] array = bundle.getParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS");
        return new androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs(array);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.Parcelable[] array = this.notifications;
        bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", array);
        return bundle;
    }
}
