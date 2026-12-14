package androidx.core.view;

/** ScaleGestureDetectorCompat.java */
public final class ScaleGestureDetectorCompat {
    private ScaleGestureDetectorCompat() {}

    public static boolean isQuickScaleEnabled(android.view.ScaleGestureDetector scaleGestureDetector) {
        return scaleGestureDetector.isQuickScaleEnabled();
    }

    public static boolean isQuickScaleEnabled(Object object) {
        android.view.ScaleGestureDetector scaleGestureDetector = (android.view.ScaleGestureDetector) object;
        return androidx.core.view.ScaleGestureDetectorCompat.isQuickScaleEnabled(scaleGestureDetector);
    }

    public static void setQuickScaleEnabled(android.view.ScaleGestureDetector scaleGestureDetector, boolean flag) {
        scaleGestureDetector.setQuickScaleEnabled(flag);
    }

    public static void setQuickScaleEnabled(Object object, boolean flag) {
        android.view.ScaleGestureDetector scaleGestureDetector = (android.view.ScaleGestureDetector) object;
        androidx.core.view.ScaleGestureDetectorCompat.setQuickScaleEnabled(scaleGestureDetector, flag);
    }
}
