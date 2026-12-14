package androidx.recyclerview.widget;

/** RecyclerView.java */
public interface RecyclerView$OnItemTouchListener {
    boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent);

    void onRequestDisallowInterceptTouchEvent(boolean flag);

    void onTouchEvent(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent);
}
