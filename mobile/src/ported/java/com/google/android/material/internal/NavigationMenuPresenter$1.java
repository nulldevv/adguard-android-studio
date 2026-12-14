package com.google.android.material.internal;

/** NavigationMenuPresenter.java */
class NavigationMenuPresenter$1 implements android.view.View.OnClickListener {
    final com.google.android.material.internal.NavigationMenuPresenter this$0;

    public NavigationMenuPresenter$1(com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter) {
        this.this$0 = navigationMenuPresenter;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.internal.NavigationMenuItemView navigationMenuItemView = (com.google.android.material.internal.NavigationMenuItemView) view;
        com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter = this.this$0;
        navigationMenuPresenter.setUpdateSuspended(true);
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = navigationMenuItemView.getItemData();
        com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter2 = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = navigationMenuPresenter2.menu;
        boolean flag = menuBuilder.performItemAction((android.view.MenuItem) menuItemImpl, (androidx.appcompat.view.menu.MenuPresenter) navigationMenuPresenter2, 0);
        if (menuItemImpl == null) {
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter3 = this.this$0;
            navigationMenuPresenter3.setUpdateSuspended(false);
            if (0 == 0) {
                return;
            }
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter4 = this.this$0;
            navigationMenuPresenter4.updateMenuView(false);
            return;
        }
        boolean flag2 = menuItemImpl.isCheckable();
        if (!flag2) {
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter5 = this.this$0;
            navigationMenuPresenter5.setUpdateSuspended(false);
            if (0 == 0) {
                return;
            }
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter6 = this.this$0;
            navigationMenuPresenter6.updateMenuView(false);
            return;
        }
        if (!flag) {
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter7 = this.this$0;
            navigationMenuPresenter7.setUpdateSuspended(false);
            if (0 == 0) {
                return;
            }
            com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter8 = this.this$0;
            navigationMenuPresenter8.updateMenuView(false);
            return;
        }
        com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter9 = this.this$0;
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = navigationMenuPresenter9.adapter;
        navigationMenuAdapter.setCheckedItem(menuItemImpl);
        com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter10 = this.this$0;
        navigationMenuPresenter10.setUpdateSuspended(false);
        if (1 == 0) {
            return;
        }
        com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter11 = this.this$0;
        navigationMenuPresenter11.updateMenuView(false);
    }
}
