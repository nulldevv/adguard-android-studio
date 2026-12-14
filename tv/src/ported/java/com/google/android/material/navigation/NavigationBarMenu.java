package com.google.android.material.navigation;

/** NavigationBarMenu.java */
public final class NavigationBarMenu extends androidx.appcompat.view.menu.MenuBuilder {
    private final int maxItemCount;
    private final Class viewClass;

    public NavigationBarMenu(android.content.Context context, Class type, int value) {
        super(context);
        this.viewClass = type;
        this.maxItemCount = value;
    }

    public android.view.MenuItem addInternal(int value, int value2, int value3, CharSequence charSequence) {
        int value4 = this.size();
        int value5 = (value4 + 1);
        int value6 = this.maxItemCount;
        if (value5 > value6) {
            Class type = this.viewClass;
            String text = type.getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Maximum number of items supported by ");
            stringBuilder.append(text);
            stringBuilder.append(" is ");
            int value7 = this.maxItemCount;
            stringBuilder.append(value7);
            stringBuilder.append(". Limit can be checked with ");
            stringBuilder.append(text);
            stringBuilder.append("#getMaxItemCount()");
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        this.stopDispatchingItemsChanged();
        android.view.MenuItem menuItem = super.addInternal(value, value2, value3, charSequence);
        boolean flag = menuItem instanceof androidx.appcompat.view.menu.MenuItemImpl;
        if (!flag) {
            this.startDispatchingItemsChanged();
            return menuItem;
        }
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = (androidx.appcompat.view.menu.MenuItemImpl) menuItem;
        menuItemImpl.setExclusiveCheckable(true);
        this.startDispatchingItemsChanged();
        return menuItem;
    }

    public android.view.SubMenu addSubMenu(int value, int value2, int value3, CharSequence charSequence) {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.viewClass;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(" does not support submenus");
        String text2 = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
        throw unsupportedOperationException;
    }

    public int getMaxItemCount() {
        return this.maxItemCount;
    }
}
