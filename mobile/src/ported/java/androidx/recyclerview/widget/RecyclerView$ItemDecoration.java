package androidx.recyclerview.widget;

/** RecyclerView.java */
public abstract class RecyclerView$ItemDecoration {
    public RecyclerView$ItemDecoration() {}

    public void getItemOffsets(android.graphics.Rect rect, int value, androidx.recyclerview.widget.RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
    }

    public void getItemOffsets(android.graphics.Rect rect, android.view.View view, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$State state) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        int value = layoutParams2.getViewLayoutPosition();
        this.getItemOffsets(rect, value, recyclerView);
    }

    public void onDraw(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView) {

    }

    public void onDraw(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$State state) {
        this.onDraw(canvas, recyclerView);
    }

    public void onDrawOver(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView) {

    }

    public void onDrawOver(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$State state) {
        this.onDrawOver(canvas, recyclerView);
    }
}
