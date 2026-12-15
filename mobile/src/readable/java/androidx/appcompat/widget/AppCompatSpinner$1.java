package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.AppCompatSpinner$DropdownPopup;

/** AppCompatSpinner.java */
class AppCompatSpinner$1 extends ForwardingListener {
    final AppCompatSpinner this$0;
    final AppCompatSpinner$DropdownPopup val$popup;

    public AppCompatSpinner$1(AppCompatSpinner this$0, View view, AppCompatSpinner$DropdownPopup val$popup) {
        super(view);
        this.this$0 = this$0;
        this.val$popup = val$popup;
    }

    public ShowableListMenu getPopup() {
        return this.val$popup;
    }

    public boolean onForwardingStarted() {
        if (!this.this$0.getInternalPopup().isShowing()) {
            this.this$0.showPopup();
        }

        return true;
    }
}
