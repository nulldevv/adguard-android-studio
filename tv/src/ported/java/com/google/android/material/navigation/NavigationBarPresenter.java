package com.google.android.material.navigation;

/** NavigationBarPresenter.java */
public class NavigationBarPresenter implements androidx.appcompat.view.menu.MenuPresenter {
    private int id;
    private androidx.appcompat.view.menu.MenuBuilder menu;
    private com.google.android.material.navigation.NavigationBarMenuView menuView;
    private boolean updateSuspended;

    public NavigationBarPresenter() {
        this.updateSuspended = false;
    }

    public boolean collapseItemActionView(androidx.appcompat.view.menu.MenuBuilder menuBuilder, androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        return false;
    }

    public boolean expandItemActionView(androidx.appcompat.view.menu.MenuBuilder menuBuilder, androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        return false;
    }

    public boolean flagActionItems() {
        return false;
    }

    public int getId() {
        return this.id;
    }

    public androidx.appcompat.view.menu.MenuView getMenuView(android.view.ViewGroup viewGroup) {
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.menuView;
        return navigationBarMenuView;
    }

    public void initForMenu(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        this.menu = menuBuilder;
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.menuView;
        navigationBarMenuView.initialize(menuBuilder);
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {

    }

    public void onRestoreInstanceState(android.os.Parcelable parcelable) {
        boolean flag = parcelable instanceof com.google.android.material.navigation.NavigationBarPresenter$SavedState;
        if (!flag) {
            return;
        }
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.menuView;
        com.google.android.material.navigation.NavigationBarPresenter$SavedState savedState = (com.google.android.material.navigation.NavigationBarPresenter$SavedState) parcelable;
        int value = savedState.selectedItemId;
        navigationBarMenuView.tryRestoreSelectedItemId(value);
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView2 = this.menuView;
        android.content.Context context = ((android.view.View) navigationBarMenuView2).getContext();
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = savedState.badgeSavedStates;
        android.util.SparseArray sparseArray = com.google.android.material.badge.BadgeUtils.createBadgeDrawablesFromSavedStates(context, parcelableSparseArray);
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView3 = this.menuView;
        navigationBarMenuView3.restoreBadgeDrawables(sparseArray);
    }

    public android.os.Parcelable onSaveInstanceState() {
        com.google.android.material.navigation.NavigationBarPresenter$SavedState savedState = new com.google.android.material.navigation.NavigationBarPresenter$SavedState();
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.menuView;
        int value = navigationBarMenuView.getSelectedItemId();
        savedState.selectedItemId = value;
        com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView2 = this.menuView;
        android.util.SparseArray sparseArray = navigationBarMenuView2.getBadgeDrawables();
        com.google.android.material.internal.ParcelableSparseArray parcelableSparseArray = com.google.android.material.badge.BadgeUtils.createParcelableBadgeStates(sparseArray);
        savedState.badgeSavedStates = parcelableSparseArray;
        return savedState;
    }

    public boolean onSubMenuSelected(androidx.appcompat.view.menu.SubMenuBuilder subMenuBuilder) {
        return false;
    }

    public void setCallback(androidx.appcompat.view.menu.MenuPresenter$Callback callback) {

    }

    public void setId(int value) {
        this.id = value;
    }

    public void setMenuView(com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView) {
        this.menuView = navigationBarMenuView;
    }

    public void setUpdateSuspended(boolean flag) {
        this.updateSuspended = flag;
    }

    public void updateMenuView(boolean flag) {
        boolean flag2 = this.updateSuspended;
        if (!flag2) {
            if (!flag) {
                com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView = this.menuView;
                navigationBarMenuView.updateMenuView();
                return;
            }
            com.google.android.material.navigation.NavigationBarMenuView navigationBarMenuView2 = this.menuView;
            navigationBarMenuView2.buildMenuView();
            return;
        }
    }
}
