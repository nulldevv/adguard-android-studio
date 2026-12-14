package androidx.media;

/** MediaBrowserServiceCompat.java */
public final class MediaBrowserServiceCompat$BrowserRoot {
    public static final String EXTRA_OFFLINE = "android.service.media.extra.OFFLINE";
    public static final String EXTRA_RECENT = "android.service.media.extra.RECENT";
    public static final String EXTRA_SUGGESTED = "android.service.media.extra.SUGGESTED";
    public static final String EXTRA_SUGGESTION_KEYWORDS = "android.service.media.extra.SUGGESTION_KEYWORDS";
    private final android.os.Bundle mExtras;
    private final String mRootId;

    public MediaBrowserServiceCompat$BrowserRoot(String text, android.os.Bundle bundle) {
        if (text == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            throw illegalArgumentException;
        }
        this.mRootId = text;
        this.mExtras = bundle;
    }

    public static String access$000(androidx.media.MediaBrowserServiceCompat$BrowserRoot browserRoot) {
        return browserRoot.mRootId;
    }

    public static android.os.Bundle access$100(androidx.media.MediaBrowserServiceCompat$BrowserRoot browserRoot) {
        return browserRoot.mExtras;
    }

    public android.os.Bundle getExtras() {
        return this.mExtras;
    }

    public String getRootId() {
        return this.mRootId;
    }
}
