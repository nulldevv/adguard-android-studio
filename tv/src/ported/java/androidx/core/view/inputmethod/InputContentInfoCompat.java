package androidx.core.view.inputmethod;

/** InputContentInfoCompat.java */
public final class InputContentInfoCompat {
    private final androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl mImpl;

    public InputContentInfoCompat(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl inputContentInfoCompatApi25Impl = new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl(uri, clipDescription, uri2);
        this.mImpl = inputContentInfoCompatApi25Impl;
    }

    private InputContentInfoCompat(androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl) {
        this.mImpl = inputContentInfoCompatImpl;
    }

    public static androidx.core.view.inputmethod.InputContentInfoCompat wrap(Object object) {
        if (object != null) {
            androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl inputContentInfoCompatApi25Impl = new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl(object);
            return new androidx.core.view.inputmethod.InputContentInfoCompat((androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl) inputContentInfoCompatApi25Impl);
        }
        return null;
    }

    public android.net.Uri getContentUri() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        return inputContentInfoCompatImpl.getContentUri();
    }

    public android.content.ClipDescription getDescription() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        return inputContentInfoCompatImpl.getDescription();
    }

    public android.net.Uri getLinkUri() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        return inputContentInfoCompatImpl.getLinkUri();
    }

    public void releasePermission() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        inputContentInfoCompatImpl.releasePermission();
    }

    public void requestPermission() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        inputContentInfoCompatImpl.requestPermission();
    }

    public Object unwrap() {
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl inputContentInfoCompatImpl = this.mImpl;
        return inputContentInfoCompatImpl.getInputContentInfo();
    }
}
