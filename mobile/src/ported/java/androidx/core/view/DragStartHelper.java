package androidx.core.view;

/** DragStartHelper.java */
public class DragStartHelper {
    private boolean mDragging;
    private int mLastTouchX;
    private int mLastTouchY;
    private final androidx.core.view.DragStartHelper$OnDragStartListener mListener;
    private final android.view.View.OnLongClickListener mLongClickListener;
    private final android.view.View.OnTouchListener mTouchListener;
    private final android.view.View mView;

    public DragStartHelper(android.view.View view, androidx.core.view.DragStartHelper$OnDragStartListener onDragStartListener) {
        androidx.core.view.s item = new androidx.core.view.s(this);
        this.mLongClickListener = item;
        androidx.core.view.t item2 = new androidx.core.view.t(this);
        this.mTouchListener = item2;
        this.mView = view;
        this.mListener = onDragStartListener;
    }

    public void attach() {
        android.view.View view = this.mView;
        android.view.View.OnLongClickListener onLongClickListener = this.mLongClickListener;
        view.setOnLongClickListener(onLongClickListener);
        android.view.View view2 = this.mView;
        android.view.View.OnTouchListener onTouchListener = this.mTouchListener;
        view2.setOnTouchListener(onTouchListener);
    }

    public void detach() {
        android.view.View view = this.mView;
        view.setOnLongClickListener((android.view.View.OnLongClickListener) null);
        android.view.View view2 = this.mView;
        view2.setOnTouchListener((android.view.View.OnTouchListener) null);
    }

    public void getTouchPosition(android.graphics.Point point) {
        int value = this.mLastTouchX;
        int value2 = this.mLastTouchY;
        point.set(value, value2);
    }

    public boolean onLongClick(android.view.View view) {
        boolean flag = this.mDragging;
        if (!flag) {
            androidx.core.view.DragStartHelper$OnDragStartListener onDragStartListener = this.mListener;
            boolean flag2 = onDragStartListener.onDragStart(view, this);
            this.mDragging = flag2;
            return flag2;
        }
        return true;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        float value = motionEvent.getX();
        int value2 = (int) value;
        float value3 = motionEvent.getY();
        int value4 = (int) value3;
        int value5 = motionEvent.getAction();
        if (value5 == 0) {
            this.mLastTouchX = value2;
            this.mLastTouchY = value4;
            return false;
        }
        if (value5 == 1) {
            this.mDragging = false;
            return false;
        }
        if (value5 == 2) {
            boolean flag = androidx.core.view.MotionEventCompat.isFromSource(motionEvent, 8194);
            if (!flag) {
                return false;
            }
            int value6 = motionEvent.getButtonState();
            int value7 = (value6 & 1);
            if (value7 != 0) {
                boolean flag2 = this.mDragging;
                if (!flag2) {
                    int value8 = this.mLastTouchX;
                    if (value8 != value2) {
                        this.mLastTouchX = value2;
                        this.mLastTouchY = value4;
                        androidx.core.view.DragStartHelper$OnDragStartListener onDragStartListener = this.mListener;
                        boolean flag3 = onDragStartListener.onDragStart(view, this);
                        this.mDragging = flag3;
                        return flag3;
                    }
                    int value9 = this.mLastTouchY;
                    if (value9 != value4) {
                        this.mLastTouchX = value2;
                        this.mLastTouchY = value4;
                        androidx.core.view.DragStartHelper$OnDragStartListener onDragStartListener2 = this.mListener;
                        boolean flag4 = onDragStartListener2.onDragStart(view, this);
                        this.mDragging = flag4;
                        return flag4;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        if (value5 == 3) {
            this.mDragging = false;
            return false;
        }
        return false;
    }
}
