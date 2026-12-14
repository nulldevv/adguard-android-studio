package com.google.android.material.internal;

/** NavigationMenu.java */
public class NavigationMenu extends androidx.appcompat.view.menu.MenuBuilder {
    public NavigationMenu(android.content.Context context) {
        super(context);
    }

    public android.view.SubMenu addSubMenu(int value, int value2, int value3, CharSequence charSequence) {
        android.view.MenuItem menuItem = this.addInternal(value, value2, value3, charSequence);
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = (androidx.appcompat.view.menu.MenuItemImpl) menuItem;
        android.content.Context context = this.getContext();
        com.google.android.material.internal.NavigationSubMenu navigationSubMenu = new com.google.android.material.internal.NavigationSubMenu(context, this, menuItemImpl);
        menuItemImpl.setSubMenu((androidx.appcompat.view.menu.SubMenuBuilder) navigationSubMenu);
        return navigationSubMenu;
    }
}
