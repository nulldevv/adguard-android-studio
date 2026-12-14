package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api29Impl {
    private ViewCompat$Api29Impl() {}

    public static android.view.View.AccessibilityDelegate getAccessibilityDelegate(android.view.View view) {
        return view.getAccessibilityDelegate();
    }

    public static android.view.contentcapture.ContentCaptureSession getContentCaptureSession(android.view.View view) {
        return view.getContentCaptureSession();
    }

    public static java.util.List getSystemGestureExclusionRects(android.view.View view) {
        return view.getSystemGestureExclusionRects();
    }

    public static void saveAttributeDataForStyleable(android.view.View view, android.content.Context context, int[] array, android.util.AttributeSet attributeSet, android.content.res.TypedArray typedArray, int value, int value2) {
        view.saveAttributeDataForStyleable(context, array, attributeSet, typedArray, value, value2);
    }

    public static void setContentCaptureSession(android.view.View view, androidx.core.view.contentcapture.ContentCaptureSessionCompat contentCaptureSessionCompat) {
        if (contentCaptureSessionCompat != null) {
            android.view.contentcapture.ContentCaptureSession contentCaptureSession = contentCaptureSessionCompat.toContentCaptureSession();
            view.setContentCaptureSession(contentCaptureSession);
            return;
        }
        view.setContentCaptureSession((android.view.contentcapture.ContentCaptureSession) null);
    }

    public static void setSystemGestureExclusionRects(android.view.View view, java.util.List list) {
        view.setSystemGestureExclusionRects(list);
    }
}
