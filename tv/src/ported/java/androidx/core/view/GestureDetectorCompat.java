package androidx.core.view;

/** GestureDetectorCompat.java */
public final class GestureDetectorCompat {
    private final android.view.GestureDetector mDetector;

    public GestureDetectorCompat(android.content.Context context, android.view.GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, (android.os.Handler) null);
    }

    public GestureDetectorCompat(android.content.Context context, android.view.GestureDetector.OnGestureListener onGestureListener, android.os.Handler handler) {
        android.view.GestureDetector gestureDetector = new android.view.GestureDetector(context, onGestureListener, handler);
        this.mDetector = gestureDetector;
    }

    public boolean isLongpressEnabled() {
        android.view.GestureDetector gestureDetector = this.mDetector;
        return gestureDetector.isLongpressEnabled();
    }

    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        android.view.GestureDetector gestureDetector = this.mDetector;
        return gestureDetector.onTouchEvent(motionEvent);
    }

    public void setIsLongpressEnabled(boolean flag) {
        android.view.GestureDetector gestureDetector = this.mDetector;
        gestureDetector.setIsLongpressEnabled(flag);
    }

    public void setOnDoubleTapListener(android.view.GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        android.view.GestureDetector gestureDetector = this.mDetector;
        gestureDetector.setOnDoubleTapListener(onDoubleTapListener);
    }
}
