package androidx.core.view;

/** R8$$SyntheticClass */
public final class t implements android.view.View.OnTouchListener {
    public final androidx.core.view.DragStartHelper e;

    public t(androidx.core.view.DragStartHelper dragStartHelper) {
        this.e = dragStartHelper;
    }

    public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        androidx.core.view.DragStartHelper dragStartHelper = this.e;
        return dragStartHelper.onTouch(view, motionEvent);
    }
}
