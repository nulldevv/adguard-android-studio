package androidx.appcompat.widget;

import android.database.DataSetObserver;

/** ListPopupWindow.java */
class ListPopupWindow$PopupDataSetObserver extends DataSetObserver {
    final ListPopupWindow this$0;

    public ListPopupWindow$PopupDataSetObserver(ListPopupWindow this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        if (this.this$0.isShowing()) {
            this.this$0.show();
        }
    }

    public void onInvalidated() {
        this.this$0.dismiss();
    }
}
