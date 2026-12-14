package androidx.appcompat.widget;

/** MenuItemHoverListener.java */
public interface MenuItemHoverListener {
    void onItemHoverEnter(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem);

    void onItemHoverExit(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem);
}
