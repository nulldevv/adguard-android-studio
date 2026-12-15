package androidx.appcompat.widget;

import android.database.DataSetObserver;

/** ActivityChooserView.java */
class ActivityChooserView$5 extends DataSetObserver {
    final ActivityChooserView this$0;

    public ActivityChooserView$5(ActivityChooserView this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        super.onChanged();
        this.this$0.updateAppearance();
    }
}
