package androidx.appcompat.view.menu;

/** CascadingMenuPopup.java */
class CascadingMenuPopup$3$1 implements Runnable {
    final androidx.appcompat.view.menu.CascadingMenuPopup$3 this$1;
    final android.view.MenuItem val$item;
    final androidx.appcompat.view.menu.MenuBuilder val$menu;
    final androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo val$nextInfo;

    public CascadingMenuPopup$3$1(androidx.appcompat.view.menu.CascadingMenuPopup$3 item, androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo cascadingMenuInfo, android.view.MenuItem menuItem, androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        this.this$1 = item;
        this.val$nextInfo = cascadingMenuInfo;
        this.val$item = menuItem;
        this.val$menu = menuBuilder;
    }

    public void run() {
        androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo cascadingMenuInfo = this.val$nextInfo;
        if (cascadingMenuInfo == null) {
            android.view.MenuItem menuItem = this.val$item;
            boolean flag = menuItem.isEnabled();
            if (!flag) {
                return;
            }
            android.view.MenuItem menuItem2 = this.val$item;
            boolean flag2 = menuItem2.hasSubMenu();
            if (!flag2) {
                return;
            }
            androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.val$menu;
            android.view.MenuItem menuItem3 = this.val$item;
            menuBuilder.performItemAction(menuItem3, 4);
            return;
        }
        androidx.appcompat.view.menu.CascadingMenuPopup$3 item = this.this$1;
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup = item.this$0;
        cascadingMenuPopup.mShouldCloseImmediately = true;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = cascadingMenuInfo.menu;
        menuBuilder2.close(false);
        androidx.appcompat.view.menu.CascadingMenuPopup$3 item2 = this.this$1;
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup2 = item2.this$0;
        cascadingMenuPopup2.mShouldCloseImmediately = false;
        android.view.MenuItem menuItem4 = this.val$item;
        boolean flag3 = menuItem4.isEnabled();
        if (!flag3) {
            return;
        }
        android.view.MenuItem menuItem5 = this.val$item;
        boolean flag4 = menuItem5.hasSubMenu();
        if (!flag4) {
            return;
        }
        androidx.appcompat.view.menu.MenuBuilder menuBuilder3 = this.val$menu;
        android.view.MenuItem menuItem6 = this.val$item;
        menuBuilder3.performItemAction(menuItem6, 4);
    }
}
