package androidx.browser.trusted;

/** TrustedWebActivityCallbackRemote.java */
public class TrustedWebActivityCallbackRemote {
    private final android.support.customtabs.trusted.a mCallbackBinder;

    private TrustedWebActivityCallbackRemote(android.support.customtabs.trusted.a item) {
        this.mCallbackBinder = item;
    }

    public static androidx.browser.trusted.TrustedWebActivityCallbackRemote fromBinder(android.os.IBinder iBinder) {
        if (iBinder != null) {
            android.support.customtabs.trusted.a item = android.support.customtabs.trusted.a$a.asInterface(iBinder);
            if (item != null) {
                return new androidx.browser.trusted.TrustedWebActivityCallbackRemote(item);
            }
            return null;
        }
        if (0 != 0) {
            return new androidx.browser.trusted.TrustedWebActivityCallbackRemote((android.support.customtabs.trusted.a) null);
        }
        return null;
    }

    public void runExtraCallback(String text, android.os.Bundle bundle) {
        android.support.customtabs.trusted.a item = this.mCallbackBinder;
        item.onExtraCallback(text, bundle);
    }
}
