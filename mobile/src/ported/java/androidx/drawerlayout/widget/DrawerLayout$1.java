package androidx.drawerlayout.widget;

/** DrawerLayout.java */
class DrawerLayout$1 implements androidx.core.view.accessibility.AccessibilityViewCommand {
    final androidx.drawerlayout.widget.DrawerLayout this$0;

    public DrawerLayout$1(androidx.drawerlayout.widget.DrawerLayout drawerLayout) {
        this.this$0 = drawerLayout;
    }

    public boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        androidx.drawerlayout.widget.DrawerLayout drawerLayout = this.this$0;
        boolean flag = drawerLayout.isDrawerOpen(view);
        if (!flag) {
            return false;
        }
        androidx.drawerlayout.widget.DrawerLayout drawerLayout2 = this.this$0;
        int value = drawerLayout2.getDrawerLockMode(view);
        if (value == 2) {
            return false;
        }
        androidx.drawerlayout.widget.DrawerLayout drawerLayout3 = this.this$0;
        drawerLayout3.closeDrawer(view);
        return true;
    }
}
