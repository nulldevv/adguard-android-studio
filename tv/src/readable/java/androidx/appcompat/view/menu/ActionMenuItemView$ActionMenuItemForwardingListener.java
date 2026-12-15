package androidx.appcompat.view.menu;

import androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback;
import androidx.appcompat.view.menu.MenuBuilder$ItemInvoker;
import androidx.appcompat.widget.ForwardingListener;

/** ActionMenuItemView.java */
class ActionMenuItemView$ActionMenuItemForwardingListener extends ForwardingListener {
    final ActionMenuItemView this$0;

    public ActionMenuItemView$ActionMenuItemForwardingListener(ActionMenuItemView this$0) {
        super(this$0);
        this.this$0 = this$0;
    }

    public ShowableListMenu getPopup() {
        ActionMenuItemView$PopupCallback popupCallback = this.this$0.mPopupCallback;
        return popupCallback != null ? popupCallback.getPopup() : null;
    }

    public boolean onForwardingStarted() {
        ActionMenuItemView actionMenuItemView = this.this$0;
        MenuBuilder$ItemInvoker itemInvoker = actionMenuItemView.mItemInvoker;
        boolean flag = false;
        boolean flag2 = flag;
        if (itemInvoker != null) {
            flag2 = flag;
            if (itemInvoker.invokeItem(actionMenuItemView.mItemData)) {
                ShowableListMenu popup = this.getPopup();
                flag2 = flag;
                if (popup != null) {
                    flag2 = flag;
                    if (popup.isShowing()) {
                        flag2 = true;
                    }
                }
            }
        }

        return flag2;
    }
}
