package p182U1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U1.b, reason: use source file name */
/* JADX INFO: compiled from: ScrollUpFinishHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"LU1/b;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "", "firstEntityPosition", "<init>", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "newState", "Lm6/E;", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "a", "I", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ScrollUpFinishHelper extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int firstEntityPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int dy;

    public ScrollUpFinishHelper() {
        this(0, 1, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        Intrinsics.m19859f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newState);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && newState == 0 && this.dy < 0 && linearLayoutManager.findFirstVisibleItemPosition() == this.firstEntityPosition && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == this.firstEntityPosition + 1) {
            this.dy = 0;
            recyclerView.scrollToPosition(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.m19859f(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        this.dy = dy;
    }

    public /* synthetic */ ScrollUpFinishHelper(int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1 : i9);
    }

    public ScrollUpFinishHelper(int i9) {
        this.firstEntityPosition = i9;
    }
}
