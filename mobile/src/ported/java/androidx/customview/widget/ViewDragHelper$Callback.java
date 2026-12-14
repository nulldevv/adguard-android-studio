package androidx.customview.widget;

/** ViewDragHelper.java */
public abstract class ViewDragHelper$Callback {
    public ViewDragHelper$Callback() {}

    public int clampViewPositionHorizontal(android.view.View view, int value, int value2) {
        return 0;
    }

    public int clampViewPositionVertical(android.view.View view, int value, int value2) {
        return 0;
    }

    public int getOrderedChildIndex(int value) {
        return value;
    }

    public int getViewHorizontalDragRange(android.view.View view) {
        return 0;
    }

    public int getViewVerticalDragRange(android.view.View view) {
        return 0;
    }

    public void onEdgeDragStarted(int value, int value2) {

    }

    public boolean onEdgeLock(int value) {
        return false;
    }

    public void onEdgeTouched(int value, int value2) {

    }

    public void onViewCaptured(android.view.View view, int value) {

    }

    public void onViewDragStateChanged(int value) {

    }

    public void onViewPositionChanged(android.view.View view, int value, int value2, int value3, int value4) {

    }

    public void onViewReleased(android.view.View view, float value, float value2) {

    }

    public abstract boolean tryCaptureView(android.view.View view, int value);
}
