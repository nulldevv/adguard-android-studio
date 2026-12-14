package androidx.core.view.inputmethod;

/** InputContentInfoCompat.java */
interface InputContentInfoCompat$InputContentInfoCompatImpl {
    android.net.Uri getContentUri();

    android.content.ClipDescription getDescription();

    Object getInputContentInfo();

    android.net.Uri getLinkUri();

    void releasePermission();

    void requestPermission();
}
