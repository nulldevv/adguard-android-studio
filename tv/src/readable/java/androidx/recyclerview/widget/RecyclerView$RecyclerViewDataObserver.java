package androidx.recyclerview.widget;

import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView$AdapterDataObserver;

/** RecyclerView.java */
class RecyclerView$RecyclerViewDataObserver extends RecyclerView$AdapterDataObserver {
    final RecyclerView this$0;

    public RecyclerView$RecyclerViewDataObserver(RecyclerView this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        this.this$0.assertNotInLayoutOrScroll(null);
        RecyclerView recyclerView = this.this$0;
        recyclerView.mState.mStructureChanged = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (!this.this$0.mAdapterHelper.hasPendingUpdates()) {
            this.this$0.requestLayout();
        }
    }

    public void onItemRangeChanged(int number, int number2, Object value) {
        this.this$0.assertNotInLayoutOrScroll(null);
        if (this.this$0.mAdapterHelper.onItemRangeChanged(number, number2, value)) {
            this.triggerUpdateProcessor();
        }
    }

    public void onItemRangeInserted(int number, int number2) {
        this.this$0.assertNotInLayoutOrScroll(null);
        if (this.this$0.mAdapterHelper.onItemRangeInserted(number, number2)) {
            this.triggerUpdateProcessor();
        }
    }

    public void onItemRangeMoved(int number, int number2, int number3) {
        this.this$0.assertNotInLayoutOrScroll(null);
        if (this.this$0.mAdapterHelper.onItemRangeMoved(number, number2, number3)) {
            this.triggerUpdateProcessor();
        }
    }

    public void onItemRangeRemoved(int number, int number2) {
        this.this$0.assertNotInLayoutOrScroll(null);
        if (this.this$0.mAdapterHelper.onItemRangeRemoved(number, number2)) {
            this.triggerUpdateProcessor();
        }
    }

    public void triggerUpdateProcessor() {
        if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
            RecyclerView recyclerView = this.this$0;
            if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                ViewCompat.postOnAnimation(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                return;
            }
        }

        RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mAdapterUpdateDuringMeasure = true;
        recyclerView2.requestLayout();
    }
}
