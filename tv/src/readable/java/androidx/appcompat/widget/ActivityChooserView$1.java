package androidx.appcompat.widget;

import android.database.DataSetObserver;

/** ActivityChooserView.java */
class ActivityChooserView$1 extends DataSetObserver {
    final ActivityChooserView this$0;

    public ActivityChooserView$1(ActivityChooserView this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        super.onChanged();
        this.this$0.mAdapter.notifyDataSetChanged();
    }

    public void onInvalidated() {
        super.onInvalidated();
        this.this$0.mAdapter.notifyDataSetInvalidated();
    }
}
