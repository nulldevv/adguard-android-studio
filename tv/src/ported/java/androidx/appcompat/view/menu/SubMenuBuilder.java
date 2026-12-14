package androidx.appcompat.view.menu;

/** SubMenuBuilder.java */
public class SubMenuBuilder extends androidx.appcompat.view.menu.MenuBuilder implements android.view.SubMenu {
    private androidx.appcompat.view.menu.MenuItemImpl mItem;
    private androidx.appcompat.view.menu.MenuBuilder mParentMenu;

    public SubMenuBuilder(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder, androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        super(context);
        this.mParentMenu = menuBuilder;
        this.mItem = menuItemImpl;
    }

    public boolean collapseItemActionView(androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.collapseItemActionView(menuItemImpl);
    }

    public boolean dispatchMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        boolean flag = super.dispatchMenuItemSelected(menuBuilder, menuItem);
        if (flag) {
            return true;
        }
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.mParentMenu;
        boolean flag2 = menuBuilder2.dispatchMenuItemSelected(menuBuilder, menuItem);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean expandItemActionView(androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.expandItemActionView(menuItemImpl);
    }

    public String getActionViewStatesKey() {
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = this.mItem;
        if (menuItemImpl == null) {
            if (0 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                String text = super.getActionViewStatesKey();
                stringBuilder.append(text);
                stringBuilder.append(":");
                stringBuilder.append(0);
                return stringBuilder.toString();
            }
            return null;
        }
        int value = menuItemImpl.getItemId();
        if (value != 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            String text2 = super.getActionViewStatesKey();
            stringBuilder2.append(text2);
            stringBuilder2.append(":");
            stringBuilder2.append(value);
            return stringBuilder2.toString();
        }
        return null;
    }

    public android.view.MenuItem getItem() {
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = this.mItem;
        return menuItemImpl;
    }

    public android.view.Menu getParentMenu() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder;
    }

    public androidx.appcompat.view.menu.MenuBuilder getRootMenu() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.getRootMenu();
    }

    public boolean isGroupDividerEnabled() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.isGroupDividerEnabled();
    }

    public boolean isQwertyMode() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.isQwertyMode();
    }

    public boolean isShortcutsVisible() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        return menuBuilder.isShortcutsVisible();
    }

    public void setCallback(androidx.appcompat.view.menu.MenuBuilder$Callback callback) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        menuBuilder.setCallback(callback);
    }

    public void setGroupDividerEnabled(boolean flag) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        menuBuilder.setGroupDividerEnabled(flag);
    }

    public android.view.SubMenu setHeaderIcon(int value) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = super.setHeaderIconInt(value);
        return (android.view.SubMenu) menuBuilder;
    }

    public android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = super.setHeaderIconInt(drawable);
        return (android.view.SubMenu) menuBuilder;
    }

    public android.view.SubMenu setHeaderTitle(int value) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = super.setHeaderTitleInt(value);
        return (android.view.SubMenu) menuBuilder;
    }

    public android.view.SubMenu setHeaderTitle(CharSequence charSequence) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = super.setHeaderTitleInt(charSequence);
        return (android.view.SubMenu) menuBuilder;
    }

    public android.view.SubMenu setHeaderView(android.view.View view) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = super.setHeaderViewInt(view);
        return (android.view.SubMenu) menuBuilder;
    }

    public android.view.SubMenu setIcon(int value) {
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = this.mItem;
        menuItemImpl.setIcon(value);
        return this;
    }

    public android.view.SubMenu setIcon(android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = this.mItem;
        menuItemImpl.setIcon(drawable);
        return this;
    }

    public void setQwertyMode(boolean flag) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        menuBuilder.setQwertyMode(flag);
    }

    public void setShortcutsVisible(boolean flag) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mParentMenu;
        menuBuilder.setShortcutsVisible(flag);
    }
}
