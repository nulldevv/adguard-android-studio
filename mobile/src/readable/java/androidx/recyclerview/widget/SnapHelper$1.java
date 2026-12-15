package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView$OnScrollListener;

/** SnapHelper.java */
class SnapHelper$1 extends RecyclerView$OnScrollListener {
    boolean mScrolled;
    final SnapHelper this$0;

    public SnapHelper$1(SnapHelper this$0) {
        this.this$0 = this$0;
        this.mScrolled = false;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int number) {
        super.onScrollStateChanged(recyclerView, number);
        if (number == 0 && this.mScrolled) {
            this.mScrolled = false;
            this.this$0.snapToTargetExistingView();
        }
    }

    public void onScrolled(RecyclerView recyclerView, int number, int number2) {
        if (number != 0 || number2 != 0) {
            this.mScrolled = true;
        }
    }
}
