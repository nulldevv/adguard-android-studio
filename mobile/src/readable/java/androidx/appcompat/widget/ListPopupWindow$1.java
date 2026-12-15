package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

/** ListPopupWindow.java */
class ListPopupWindow$1 extends ForwardingListener {
    final ListPopupWindow this$0;

    public ListPopupWindow$1(ListPopupWindow this$0, View view) {
        super(view);
        this.this$0 = this$0;
    }

    public ListPopupWindow getPopup() {
        return this.this$0;
    }
}
