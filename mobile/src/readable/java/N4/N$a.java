package N4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$OnScrollListener;

/** RVFastScroller.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"},
    d2 = {"N4/N$a", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Le7/E;", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class N$a extends RecyclerView$OnScrollListener {
    public final N a;

    public N$a(N value) {
        this.a = value;
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        kotlin.jvm.internal.p.g(recyclerView, "recyclerView");
        N.b(this.a);
    }
}
