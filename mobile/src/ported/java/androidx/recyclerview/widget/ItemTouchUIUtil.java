package androidx.recyclerview.widget;

/** ItemTouchUIUtil.java */
public interface ItemTouchUIUtil {
    void clearView(android.view.View view);

    void onDraw(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, float value, float value2, int value3, boolean flag);

    void onDrawOver(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, float value, float value2, int value3, boolean flag);

    void onSelected(android.view.View view);
}
