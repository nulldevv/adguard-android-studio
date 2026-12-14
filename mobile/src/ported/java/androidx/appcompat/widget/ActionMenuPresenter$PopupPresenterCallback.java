package androidx.appcompat.widget;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$PopupPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter$Callback {
    final androidx.appcompat.widget.ActionMenuPresenter this$0;

    public ActionMenuPresenter$PopupPresenterCallback(androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter) {
        this.this$0 = actionMenuPresenter;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        boolean flag2 = menuBuilder instanceof androidx.appcompat.view.menu.SubMenuBuilder;
        if (!flag2) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.this$0;
            androidx.appcompat.view.menu.MenuPresenter$Callback callback = ((androidx.appcompat.view.menu.BaseMenuPresenter) actionMenuPresenter).getCallback();
            if (callback == null) {
                return;
            }
            callback.onCloseMenu(menuBuilder, flag);
            return;
        }
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = menuBuilder.getRootMenu();
        menuBuilder2.close(false);
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter2 = this.this$0;
        androidx.appcompat.view.menu.MenuPresenter$Callback callback2 = ((androidx.appcompat.view.menu.BaseMenuPresenter) actionMenuPresenter2).getCallback();
        if (callback2 == null) {
            return;
        }
        callback2.onCloseMenu(menuBuilder, flag);
    }

    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = androidx.appcompat.widget.ActionMenuPresenter.access$300(actionMenuPresenter);
        if (menuBuilder != menuBuilder2) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter2 = this.this$0;
            androidx.appcompat.view.menu.SubMenuBuilder subMenuBuilder = (androidx.appcompat.view.menu.SubMenuBuilder) menuBuilder;
            android.view.MenuItem menuItem = subMenuBuilder.getItem();
            int value = menuItem.getItemId();
            actionMenuPresenter2.mOpenSubMenuId = value;
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter3 = this.this$0;
            androidx.appcompat.view.menu.MenuPresenter$Callback callback = ((androidx.appcompat.view.menu.BaseMenuPresenter) actionMenuPresenter3).getCallback();
            if (callback == null) {
                return false;
            }
            return callback.onOpenSubMenu(menuBuilder);
        }
        return false;
    }
}
