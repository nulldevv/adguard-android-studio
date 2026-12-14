package androidx.browser.customtabs;

/** CustomTabsSession.java */
public class CustomTabsSession$PendingSession {
    private final androidx.browser.customtabs.CustomTabsCallback mCallback;
    private final android.app.PendingIntent mId;

    public CustomTabsSession$PendingSession(androidx.browser.customtabs.CustomTabsCallback customTabsCallback, android.app.PendingIntent pendingIntent) {
        this.mCallback = customTabsCallback;
        this.mId = pendingIntent;
    }

    public androidx.browser.customtabs.CustomTabsCallback getCallback() {
        return this.mCallback;
    }

    public android.app.PendingIntent getId() {
        return this.mId;
    }
}
