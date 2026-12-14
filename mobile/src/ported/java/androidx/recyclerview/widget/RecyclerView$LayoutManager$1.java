package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$LayoutManager$1 implements androidx.recyclerview.widget.ViewBoundsCheck$Callback {
    final androidx.recyclerview.widget.RecyclerView$LayoutManager this$0;

    public RecyclerView$LayoutManager$1(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        this.this$0 = layoutManager;
    }

    public android.view.View getChildAt(int value) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.this$0;
        return layoutManager.getChildAt(value);
    }

    public int getChildEnd(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.this$0;
        int value = layoutManager.getDecoratedRight(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        return (value + value2);
    }

    public int getChildStart(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.this$0;
        int value = layoutManager.getDecoratedLeft(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        return (value - value2);
    }

    public int getParentEnd() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.this$0;
        int value = layoutManager.getWidth();
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.this$0;
        int value2 = layoutManager2.getPaddingRight();
        return (value - value2);
    }

    public int getParentStart() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.this$0;
        return layoutManager.getPaddingLeft();
    }
}
