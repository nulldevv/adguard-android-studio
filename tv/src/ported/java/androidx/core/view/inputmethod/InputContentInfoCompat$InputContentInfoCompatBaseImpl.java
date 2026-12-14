package androidx.core.view.inputmethod;

/** InputContentInfoCompat.java */
final class InputContentInfoCompat$InputContentInfoCompatBaseImpl implements androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl {
    private final android.net.Uri mContentUri;
    private final android.content.ClipDescription mDescription;
    private final android.net.Uri mLinkUri;

    public InputContentInfoCompat$InputContentInfoCompatBaseImpl(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
        this.mContentUri = uri;
        this.mDescription = clipDescription;
        this.mLinkUri = uri2;
    }

    public android.net.Uri getContentUri() {
        return this.mContentUri;
    }

    public android.content.ClipDescription getDescription() {
        return this.mDescription;
    }

    public Object getInputContentInfo() {
        return null;
    }

    public android.net.Uri getLinkUri() {
        return this.mLinkUri;
    }

    public void releasePermission() {

    }

    public void requestPermission() {

    }
}
