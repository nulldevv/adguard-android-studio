package androidx.core.view.inputmethod;

/** InputContentInfoCompat.java */
final class InputContentInfoCompat$InputContentInfoCompatApi25Impl implements androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl {
    final android.view.inputmethod.InputContentInfo mObject;

    public InputContentInfoCompat$InputContentInfoCompatApi25Impl(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
        android.view.inputmethod.InputContentInfo inputContentInfo = new android.view.inputmethod.InputContentInfo(uri, clipDescription, uri2);
        this.mObject = inputContentInfo;
    }

    public InputContentInfoCompat$InputContentInfoCompatApi25Impl(Object object) {
        android.view.inputmethod.InputContentInfo inputContentInfo = (android.view.inputmethod.InputContentInfo) object;
        this.mObject = inputContentInfo;
    }

    public android.net.Uri getContentUri() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        return inputContentInfo.getContentUri();
    }

    public android.content.ClipDescription getDescription() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        return inputContentInfo.getDescription();
    }

    public Object getInputContentInfo() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        return inputContentInfo;
    }

    public android.net.Uri getLinkUri() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        return inputContentInfo.getLinkUri();
    }

    public void releasePermission() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        inputContentInfo.releasePermission();
    }

    public void requestPermission() {
        android.view.inputmethod.InputContentInfo inputContentInfo = this.mObject;
        inputContentInfo.requestPermission();
    }
}
