package androidx.recyclerview.widget;

/** GridLayoutManager.java */
public final class GridLayoutManager$DefaultSpanSizeLookup extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    public GridLayoutManager$DefaultSpanSizeLookup() {
        super();
    }

    public int getSpanIndex(int value, int value2) {
        return (value % value2);
    }

    public int getSpanSize(int value) {
        return 1;
    }
}
