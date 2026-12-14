package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$3 implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final androidx.appcompat.widget.Toolbar this$0;

    public Toolbar$3(androidx.appcompat.widget.Toolbar toolbar) {
        this.this$0 = toolbar;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        androidx.appcompat.widget.Toolbar toolbar = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder$Callback callback = toolbar.mMenuBuilderCallback;
        if (callback == null) {
            return false;
        }
        boolean flag = callback.onMenuItemSelected(menuBuilder, menuItem);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.widget.Toolbar toolbar = this.this$0;
        androidx.appcompat.widget.ActionMenuView actionMenuView = toolbar.mMenuView;
        boolean flag = actionMenuView.isOverflowMenuShowing();
        if (flag) {
            androidx.appcompat.widget.Toolbar toolbar2 = this.this$0;
            androidx.appcompat.view.menu.MenuBuilder$Callback callback = toolbar2.mMenuBuilderCallback;
            if (callback == null) {
                return;
            }
            callback.onMenuModeChange(menuBuilder);
            return;
        }
        androidx.appcompat.widget.Toolbar toolbar3 = this.this$0;
        androidx.core.view.MenuHostHelper menuHostHelper = toolbar3.mMenuHostHelper;
        menuHostHelper.onPrepareMenu((android.view.Menu) menuBuilder);
        androidx.appcompat.widget.Toolbar toolbar4 = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder$Callback callback2 = toolbar4.mMenuBuilderCallback;
        if (callback2 == null) {
            return;
        }
        callback2.onMenuModeChange(menuBuilder);
    }
}
