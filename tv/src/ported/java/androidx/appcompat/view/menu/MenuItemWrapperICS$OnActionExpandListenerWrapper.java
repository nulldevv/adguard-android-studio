package androidx.appcompat.view.menu;

/** MenuItemWrapperICS.java */
class MenuItemWrapperICS$OnActionExpandListenerWrapper implements android.view.MenuItem.OnActionExpandListener {
    private final android.view.MenuItem.OnActionExpandListener mObject;
    final androidx.appcompat.view.menu.MenuItemWrapperICS this$0;

    public MenuItemWrapperICS$OnActionExpandListenerWrapper(androidx.appcompat.view.menu.MenuItemWrapperICS menuItemWrapperICS, android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        this.this$0 = menuItemWrapperICS;
        this.mObject = onActionExpandListener;
    }

    public boolean onMenuItemActionCollapse(android.view.MenuItem menuItem) {
        android.view.MenuItem.OnActionExpandListener onActionExpandListener = this.mObject;
        androidx.appcompat.view.menu.MenuItemWrapperICS menuItemWrapperICS = this.this$0;
        android.view.MenuItem menuItem2 = ((androidx.appcompat.view.menu.BaseMenuWrapper) menuItemWrapperICS).getMenuItemWrapper(menuItem);
        return onActionExpandListener.onMenuItemActionCollapse(menuItem2);
    }

    public boolean onMenuItemActionExpand(android.view.MenuItem menuItem) {
        android.view.MenuItem.OnActionExpandListener onActionExpandListener = this.mObject;
        androidx.appcompat.view.menu.MenuItemWrapperICS menuItemWrapperICS = this.this$0;
        android.view.MenuItem menuItem2 = ((androidx.appcompat.view.menu.BaseMenuWrapper) menuItemWrapperICS).getMenuItemWrapper(menuItem);
        return onActionExpandListener.onMenuItemActionExpand(menuItem2);
    }
}
