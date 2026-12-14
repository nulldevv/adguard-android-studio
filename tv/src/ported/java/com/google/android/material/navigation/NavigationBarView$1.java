package com.google.android.material.navigation;

/** NavigationBarView.java */
class NavigationBarView$1 implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final com.google.android.material.navigation.NavigationBarView this$0;

    public NavigationBarView$1(com.google.android.material.navigation.NavigationBarView navigationBarView) {
        this.this$0 = navigationBarView;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        com.google.android.material.navigation.NavigationBarView navigationBarView = this.this$0;
        com.google.android.material.navigation.NavigationBarView$OnItemReselectedListener onItemReselectedListener = com.google.android.material.navigation.NavigationBarView.access$000(navigationBarView);
        if (onItemReselectedListener == null) {
            com.google.android.material.navigation.NavigationBarView navigationBarView2 = this.this$0;
            com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener onItemSelectedListener = com.google.android.material.navigation.NavigationBarView.access$100(navigationBarView2);
            if (onItemSelectedListener == null) {
                return false;
            }
            com.google.android.material.navigation.NavigationBarView navigationBarView3 = this.this$0;
            com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener onItemSelectedListener2 = com.google.android.material.navigation.NavigationBarView.access$100(navigationBarView3);
            boolean flag = onItemSelectedListener2.onNavigationItemSelected(menuItem);
            if (flag) {
                return false;
            }
            return true;
        }
        int value = menuItem.getItemId();
        com.google.android.material.navigation.NavigationBarView navigationBarView4 = this.this$0;
        int value2 = navigationBarView4.getSelectedItemId();
        if (value != value2) {
            com.google.android.material.navigation.NavigationBarView navigationBarView5 = this.this$0;
            com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener onItemSelectedListener3 = com.google.android.material.navigation.NavigationBarView.access$100(navigationBarView5);
            if (onItemSelectedListener3 == null) {
                return false;
            }
            com.google.android.material.navigation.NavigationBarView navigationBarView6 = this.this$0;
            com.google.android.material.navigation.NavigationBarView$OnItemSelectedListener onItemSelectedListener4 = com.google.android.material.navigation.NavigationBarView.access$100(navigationBarView6);
            boolean flag2 = onItemSelectedListener4.onNavigationItemSelected(menuItem);
            if (flag2) {
                return false;
            }
            return true;
        }
        com.google.android.material.navigation.NavigationBarView navigationBarView7 = this.this$0;
        com.google.android.material.navigation.NavigationBarView$OnItemReselectedListener onItemReselectedListener2 = com.google.android.material.navigation.NavigationBarView.access$000(navigationBarView7);
        onItemReselectedListener2.onNavigationItemReselected(menuItem);
        return true;
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {

    }
}
