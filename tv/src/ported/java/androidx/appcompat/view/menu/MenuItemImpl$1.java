package androidx.appcompat.view.menu;

/** MenuItemImpl.java */
class MenuItemImpl$1 implements androidx.core.view.ActionProvider$VisibilityListener {
    final androidx.appcompat.view.menu.MenuItemImpl this$0;

    public MenuItemImpl$1(androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        this.this$0 = menuItemImpl;
    }

    public void onActionProviderVisibilityChanged(boolean flag) {
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = menuItemImpl.mMenu;
        menuBuilder.onItemVisibleChanged(menuItemImpl);
    }
}
