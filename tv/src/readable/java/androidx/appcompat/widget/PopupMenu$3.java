package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

/** PopupMenu.java */
class PopupMenu$3 extends ForwardingListener {
    final PopupMenu this$0;

    public PopupMenu$3(PopupMenu this$0, View view) {
        super(view);
        this.this$0 = this$0;
    }

    public ShowableListMenu getPopup() {
        return this.this$0.mPopup.getPopup();
    }

    public boolean onForwardingStarted() {
        this.this$0.show();
        return true;
    }

    public boolean onForwardingStopped() {
        this.this$0.dismiss();
        return true;
    }
}
