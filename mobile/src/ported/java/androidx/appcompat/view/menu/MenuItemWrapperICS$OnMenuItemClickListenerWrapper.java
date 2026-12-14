package androidx.appcompat.view.menu;

/** MenuItemWrapperICS.java */
class MenuItemWrapperICS$OnMenuItemClickListenerWrapper implements android.view.MenuItem.OnMenuItemClickListener {
    private final android.view.MenuItem.OnMenuItemClickListener mObject;
    final androidx.appcompat.view.menu.MenuItemWrapperICS this$0;

    public MenuItemWrapperICS$OnMenuItemClickListenerWrapper(androidx.appcompat.view.menu.MenuItemWrapperICS menuItemWrapperICS, android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.this$0 = menuItemWrapperICS;
        this.mObject = onMenuItemClickListener;
    }

    public boolean onMenuItemClick(android.view.MenuItem menuItem) {
        android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mObject;
        androidx.appcompat.view.menu.MenuItemWrapperICS menuItemWrapperICS = this.this$0;
        android.view.MenuItem menuItem2 = ((androidx.appcompat.view.menu.BaseMenuWrapper) menuItemWrapperICS).getMenuItemWrapper(menuItem);
        return onMenuItemClickListener.onMenuItemClick(menuItem2);
    }
}
