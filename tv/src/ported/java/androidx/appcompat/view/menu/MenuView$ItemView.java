package androidx.appcompat.view.menu;

/** MenuView.java */
public interface MenuView$ItemView {
    androidx.appcompat.view.menu.MenuItemImpl getItemData();

    void initialize(androidx.appcompat.view.menu.MenuItemImpl menuItemImpl, int value);

    boolean prefersCondensedTitle();

    void setCheckable(boolean flag);

    void setChecked(boolean flag);

    void setEnabled(boolean flag);

    void setIcon(android.graphics.drawable.Drawable drawable);

    void setShortcut(boolean flag, char value);

    void setTitle(CharSequence charSequence);

    boolean showsIcon();
}
