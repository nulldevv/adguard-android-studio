package N4;

import androidx.recyclerview.widget.RecyclerView$AdapterDataObserver;

/** RVFastScroller.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"N4/N$b", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "", "positionStart", "itemCount", "Le7/E;", "onItemRangeInserted", "(II)V", "onItemRangeRemoved", "a", "()V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class N$b extends RecyclerView$AdapterDataObserver {
    public final N a;

    public N$b(N value) {
        this.a = value;
    }

    public final void a() {
        N.h(this.a, true);
    }

    public void onItemRangeInserted(int positionStart, int itemCount) {
        this.a();
    }

    public void onItemRangeRemoved(int positionStart, int itemCount) {
        this.a();
    }
}
