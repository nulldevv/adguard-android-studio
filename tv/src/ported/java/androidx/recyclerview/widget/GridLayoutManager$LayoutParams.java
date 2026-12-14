package androidx.recyclerview.widget;

/** GridLayoutManager.java */
public class GridLayoutManager$LayoutParams extends androidx.recyclerview.widget.RecyclerView$LayoutParams {
    public static final int INVALID_SPAN_ID = -1;
    int mSpanIndex;
    int mSpanSize;

    public GridLayoutManager$LayoutParams(int value, int value2) {
        super(value, value2);
        this.mSpanIndex = -1;
        this.mSpanSize = 0;
    }

    public GridLayoutManager$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSpanIndex = -1;
        this.mSpanSize = 0;
    }

    public GridLayoutManager$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.mSpanIndex = -1;
        this.mSpanSize = 0;
    }

    public GridLayoutManager$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.mSpanIndex = -1;
        this.mSpanSize = 0;
    }

    public GridLayoutManager$LayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams) {
        super(layoutParams);
        this.mSpanIndex = -1;
        this.mSpanSize = 0;
    }

    public int getSpanIndex() {
        return this.mSpanIndex;
    }

    public int getSpanSize() {
        return this.mSpanSize;
    }
}
