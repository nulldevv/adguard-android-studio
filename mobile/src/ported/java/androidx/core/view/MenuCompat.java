package androidx.core.view;

/** MenuCompat.java */
public final class MenuCompat {
    private MenuCompat() {}

    public static void setGroupDividerEnabled(android.view.Menu menu, boolean flag) {
        boolean flag2 = menu instanceof androidx.core.internal.view.SupportMenu;
        if (!flag2) {
            androidx.core.view.MenuCompat$Api28Impl.setGroupDividerEnabled(menu, flag);
            return;
        }
        androidx.core.internal.view.SupportMenu supportMenu = (androidx.core.internal.view.SupportMenu) menu;
        supportMenu.setGroupDividerEnabled(flag);
    }

    public static void setShowAsAction(android.view.MenuItem menuItem, int value) {
        menuItem.setShowAsAction(value);
    }
}
