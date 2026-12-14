package androidx.browser.browseractions;

/** BrowserActionItem.java */
public class BrowserActionItem {
    private final android.app.PendingIntent mAction;
    private int mIconId;
    private android.net.Uri mIconUri;
    private Runnable mRunnableAction;
    private final String mTitle;

    public BrowserActionItem(String text, android.app.PendingIntent pendingIntent) {
        this(text, pendingIntent, 0);
    }

    public BrowserActionItem(String text, android.app.PendingIntent pendingIntent, int value) {
        this.mTitle = text;
        this.mAction = pendingIntent;
        this.mIconId = value;
    }

    public BrowserActionItem(String text, android.app.PendingIntent pendingIntent, android.net.Uri uri) {
        this.mTitle = text;
        this.mAction = pendingIntent;
        this.mIconUri = uri;
    }

    public BrowserActionItem(String text, Runnable runnable) {
        this.mTitle = text;
        this.mAction = null;
        this.mRunnableAction = runnable;
    }

    public android.app.PendingIntent getAction() {
        android.app.PendingIntent pendingIntent = this.mAction;
        if (pendingIntent == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Can\'t call getAction on BrowserActionItem with null action.");
            throw illegalStateException;
        }
        return pendingIntent;
    }

    public int getIconId() {
        return this.mIconId;
    }

    public android.net.Uri getIconUri() {
        return this.mIconUri;
    }

    public Runnable getRunnableAction() {
        return this.mRunnableAction;
    }

    public String getTitle() {
        return this.mTitle;
    }
}
