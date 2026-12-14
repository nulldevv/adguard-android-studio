package androidx.core.view;

/** MenuItemCompat.java */
class MenuItemCompat$1 implements android.view.MenuItem.OnActionExpandListener {
    final androidx.core.view.MenuItemCompat$OnActionExpandListener val$listener;

    public MenuItemCompat$1(androidx.core.view.MenuItemCompat$OnActionExpandListener onActionExpandListener) {
        this.val$listener = onActionExpandListener;
    }

    public boolean onMenuItemActionCollapse(android.view.MenuItem menuItem) {
        androidx.core.view.MenuItemCompat$OnActionExpandListener onActionExpandListener = this.val$listener;
        return onActionExpandListener.onMenuItemActionCollapse(menuItem);
    }

    public boolean onMenuItemActionExpand(android.view.MenuItem menuItem) {
        androidx.core.view.MenuItemCompat$OnActionExpandListener onActionExpandListener = this.val$listener;
        return onActionExpandListener.onMenuItemActionExpand(menuItem);
    }
}
