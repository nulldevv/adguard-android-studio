package androidx.core.view;

/** ViewCompat.java */
final class ViewCompat$OnReceiveContentListenerAdapter implements android.view.OnReceiveContentListener {
    private final androidx.core.view.OnReceiveContentListener mJetpackListener;

    public ViewCompat$OnReceiveContentListenerAdapter(androidx.core.view.OnReceiveContentListener onReceiveContentListener) {
        this.mJetpackListener = onReceiveContentListener;
    }

    public android.view.ContentInfo onReceiveContent(android.view.View view, android.view.ContentInfo contentInfo) {
        androidx.core.view.ContentInfoCompat contentInfoCompat = androidx.core.view.ContentInfoCompat.toContentInfoCompat(contentInfo);
        androidx.core.view.OnReceiveContentListener onReceiveContentListener = this.mJetpackListener;
        androidx.core.view.ContentInfoCompat contentInfoCompat2 = onReceiveContentListener.onReceiveContent(view, contentInfoCompat);
        if (contentInfoCompat2 != null) {
            if (contentInfoCompat2 != contentInfoCompat) {
                return contentInfoCompat2.toContentInfo();
            }
            return contentInfo;
        }
        return null;
    }
}
