package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$OverflowMenuButton$1 extends ForwardingListener {
    final ActionMenuPresenter$OverflowMenuButton this$1;
    final ActionMenuPresenter val$this$0;

    public ActionMenuPresenter$OverflowMenuButton$1(ActionMenuPresenter$OverflowMenuButton this$1, View view, ActionMenuPresenter val$this$0) {
        super(view);
        this.this$1 = this$1;
        this.val$this$0 = val$this$0;
    }

    public ShowableListMenu getPopup() {
        ActionMenuPresenter$OverflowPopup overflowPopup = this.this$1.this$0.mOverflowPopup;
        return overflowPopup == null ? null : overflowPopup.getPopup();
    }

    public boolean onForwardingStarted() {
        this.this$1.this$0.showOverflowMenu();
        return true;
    }

    public boolean onForwardingStopped() {
        ActionMenuPresenter actionMenuPresenter = this.this$1.this$0;
        if (actionMenuPresenter.mPostedOpenRunnable != null) {
            return false;
        } else {
            actionMenuPresenter.hideOverflowMenu();
            return true;
        }
    }
}
