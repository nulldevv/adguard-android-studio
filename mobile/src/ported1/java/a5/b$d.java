package a5;

/** AbstractSnackBuilder.kt */
public final class b$d implements android.view.View.OnTouchListener {
    public final androidx.core.view.GestureDetectorCompat e;

    public b$d(androidx.core.view.GestureDetectorCompat singleTapGestureDetector) {
        kotlin.jvm.internal.p.g((Object) singleTapGestureDetector, "singleTapGestureDetector");
        this.e = singleTapGestureDetector;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.core.view.GestureDetectorCompat gestureDetectorCompat = this.e;
        return gestureDetectorCompat.onTouchEvent(event);
    }
}
