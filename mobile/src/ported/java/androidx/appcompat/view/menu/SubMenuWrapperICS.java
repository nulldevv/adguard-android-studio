package androidx.appcompat.view.menu;

/** SubMenuWrapperICS.java */
class SubMenuWrapperICS extends androidx.appcompat.view.menu.MenuWrapperICS implements android.view.SubMenu {
    private final androidx.core.internal.view.SupportSubMenu mSubMenu;

    public SubMenuWrapperICS(android.content.Context context, androidx.core.internal.view.SupportSubMenu supportSubMenu) {
        super(context, (androidx.core.internal.view.SupportMenu) supportSubMenu);
        this.mSubMenu = supportSubMenu;
    }

    public void clearHeader() {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).clearHeader();
    }

    public android.view.MenuItem getItem() {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        android.view.MenuItem menuItem = ((android.view.SubMenu) supportSubMenu).getItem();
        return this.getMenuItemWrapper(menuItem);
    }

    public android.view.SubMenu setHeaderIcon(int value) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setHeaderIcon(value);
        return this;
    }

    public android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable drawable) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setHeaderIcon(drawable);
        return this;
    }

    public android.view.SubMenu setHeaderTitle(int value) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setHeaderTitle(value);
        return this;
    }

    public android.view.SubMenu setHeaderTitle(CharSequence charSequence) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setHeaderTitle(charSequence);
        return this;
    }

    public android.view.SubMenu setHeaderView(android.view.View view) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setHeaderView(view);
        return this;
    }

    public android.view.SubMenu setIcon(int value) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setIcon(value);
        return this;
    }

    public android.view.SubMenu setIcon(android.graphics.drawable.Drawable drawable) {
        androidx.core.internal.view.SupportSubMenu supportSubMenu = this.mSubMenu;
        ((android.view.SubMenu) supportSubMenu).setIcon(drawable);
        return this;
    }
}
