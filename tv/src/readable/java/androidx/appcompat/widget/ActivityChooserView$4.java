package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

/** ActivityChooserView.java */
class ActivityChooserView$4 extends ForwardingListener {
    final ActivityChooserView this$0;

    public ActivityChooserView$4(ActivityChooserView this$0, View view) {
        super(view);
        this.this$0 = this$0;
    }

    public ShowableListMenu getPopup() {
        return this.this$0.getListPopupWindow();
    }

    public boolean onForwardingStarted() {
        this.this$0.showPopup();
        return true;
    }

    public boolean onForwardingStopped() {
        this.this$0.dismissPopup();
        return true;
    }
}
