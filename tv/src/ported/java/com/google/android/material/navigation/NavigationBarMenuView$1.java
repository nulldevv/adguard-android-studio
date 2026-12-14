package com.google.android.material.navigation;

/** NavigationBarMenuView.java */
class NavigationBarMenuView$1 implements android.view.View.OnClickListener {
    final com.google.android.material.navigation.NavigationBarMenuView this$0;

    public NavigationBarMenuView$1(com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView) {
        this.this$0 = navigationBarMenuView;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.navigation.NavigationBarItemView navigationBarItemView = (com.google.android.material.navigation.NavigationBarItemView) view;
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = navigationBarItemView.getItemData();
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = com.google.android.material.navigation.NavigationBarMenuView.access$100(navigationBarMenuView);
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView2 = this.this$0;
        com.google.android.material.navigation.NavigationBarPresenter navigationBarPresenter = com.google.android.material.navigation.NavigationBarMenuView.access$000(navigationBarMenuView2);
        boolean flag = menuBuilder.performItemAction((android.view.MenuItem) menuItemImpl, (androidx.appcompat.view.menu.MenuPresenter) navigationBarPresenter, 0);
        if (flag) {
            return;
        }
        ((android.view.MenuItem) menuItemImpl).setChecked(true);
    }
}
