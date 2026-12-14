package androidx.drawerlayout.widget;

/** DrawerLayout.java */
class DrawerLayout$2 implements android.view.View.OnApplyWindowInsetsListener {
    final androidx.drawerlayout.widget.DrawerLayout this$0;

    public DrawerLayout$2(androidx.drawerlayout.widget.DrawerLayout drawerLayout) {
        this.this$0 = drawerLayout;
    }

    public android.view.WindowInsets onApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
        androidx.drawerlayout.widget.DrawerLayout drawerLayout = (androidx.drawerlayout.widget.DrawerLayout) view;
        int value = windowInsets.getSystemWindowInsetTop();
        if (value <= 0) {
            drawerLayout.setChildInsets((Object) windowInsets, false);
            return windowInsets.consumeSystemWindowInsets();
        }
        drawerLayout.setChildInsets((Object) windowInsets, true);
        return windowInsets.consumeSystemWindowInsets();
    }
}
