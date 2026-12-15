package U1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$LayoutManager;
import androidx.recyclerview.widget.RecyclerView$OnScrollListener;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ScrollUpFinishHelper.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0011\u00a8\u0006\u0013"},
    d2 = {"LU1/b;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "", "firstEntityPosition", "<init>", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "newState", "Lm6/E;", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "firstEntityPosition", "I", "b", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b extends RecyclerView$OnScrollListener {
    public final int firstEntityPosition;
    public int b;

    public b() {
        this(0, 1, null);
    }

    public b(int firstEntityPosition) {
        this.firstEntityPosition = firstEntityPosition;
    }

    public b(int number, int number2, h value) {
        this(((number2 & 1) != 0 ? 1 : number));
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        p.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newState);
        RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager;
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager)layoutManager;
        } else {
            linearLayoutManager = null;
        }

        if (linearLayoutManager != null) {
            if (newState == 0 && this.b < 0 && linearLayoutManager.findFirstVisibleItemPosition() == this.firstEntityPosition && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == this.firstEntityPosition + 1) {
                this.b = 0;
                recyclerView.scrollToPosition(0);
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        p.f(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        this.b = dy;
    }
}
