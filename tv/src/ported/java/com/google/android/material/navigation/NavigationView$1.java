package com.google.android.material.navigation;

/** NavigationView.java */
class NavigationView$1 implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final com.google.android.material.navigation.NavigationView this$0;

    public NavigationView$1(com.google.android.material.navigation.NavigationView navigationView) {
        this.this$0 = navigationView;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        com.google.android.material.navigation.NavigationView navigationView = this.this$0;
        com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener onNavigationItemSelectedListener = navigationView.listener;
        if (onNavigationItemSelectedListener == null) {
            return false;
        }
        boolean flag = onNavigationItemSelectedListener.onNavigationItemSelected(menuItem);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {

    }
}
