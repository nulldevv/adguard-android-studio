package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$ActionButtonSubmenu extends MenuPopupHelper {
    final ActionMenuPresenter this$0;

    public ActionMenuPresenter$ActionButtonSubmenu(ActionMenuPresenter this$0, Context context, SubMenuBuilder subMenuBuilder, View view) {
        super(context, subMenuBuilder, view, false, attr.actionOverflowMenuStyle);
        this.this$0 = this$0;
        if (!((MenuItemImpl)subMenuBuilder.getItem()).isActionButton()) {
            ActionMenuPresenter$OverflowMenuButton overflowMenuButton = this$0.mOverflowButton;
            Object value = overflowMenuButton;
            if (overflowMenuButton == null) {
                value = (View)ActionMenuPresenter.access$200(this$0);
            }

            this.setAnchorView((View)value);
        }

        this.setPresenterCallback(this$0.mPopupPresenterCallback);
    }

    public void onDismiss() {
        ActionMenuPresenter actionMenuPresenter = this.this$0;
        actionMenuPresenter.mActionButtonPopup = null;
        actionMenuPresenter.mOpenSubMenuId = 0;
        super.onDismiss();
    }
}
