package androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java */
public class StaggeredGridLayoutManager$LayoutParams extends androidx.recyclerview.widget.RecyclerView$LayoutParams {
    public static final int INVALID_SPAN_ID = -1;
    boolean mFullSpan;
    androidx.recyclerview.widget.StaggeredGridLayoutManager$Span mSpan;

    public StaggeredGridLayoutManager$LayoutParams(int value, int value2) {
        super(value, value2);
    }

    public StaggeredGridLayoutManager$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public StaggeredGridLayoutManager$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public StaggeredGridLayoutManager$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public StaggeredGridLayoutManager$LayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams) {
        super(layoutParams);
    }

    public final int getSpanIndex() {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span span = this.mSpan;
        if (span != null) {
            return span.mIndex;
        }
        return -1;
    }

    public boolean isFullSpan() {
        return this.mFullSpan;
    }

    public void setFullSpan(boolean flag) {
        this.mFullSpan = flag;
    }
}
