package androidx.core.view;

/** ViewCompat.java */
final class ViewCompat$Api31Impl {
    private ViewCompat$Api31Impl() {}

    public static String[] getReceiveContentMimeTypes(android.view.View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static androidx.core.view.ContentInfoCompat performReceiveContent(android.view.View view, androidx.core.view.ContentInfoCompat contentInfoCompat) {
        android.view.ContentInfo contentInfo = contentInfoCompat.toContentInfo();
        android.view.ContentInfo contentInfo2 = view.performReceiveContent(contentInfo);
        if (contentInfo2 != null) {
            if (contentInfo2 != contentInfo) {
                return androidx.core.view.ContentInfoCompat.toContentInfoCompat(contentInfo2);
            }
            return contentInfoCompat;
        }
        return null;
    }

    public static void setOnReceiveContentListener(android.view.View view, String[] array, androidx.core.view.OnReceiveContentListener onReceiveContentListener) {
        if (onReceiveContentListener != null) {
            androidx.core.view.ViewCompat$OnReceiveContentListenerAdapter onReceiveContentListenerAdapter = new androidx.core.view.ViewCompat$OnReceiveContentListenerAdapter(onReceiveContentListener);
            view.setOnReceiveContentListener(array, (android.view.OnReceiveContentListener) onReceiveContentListenerAdapter);
            return;
        }
        view.setOnReceiveContentListener(array, (android.view.OnReceiveContentListener) null);
    }
}
