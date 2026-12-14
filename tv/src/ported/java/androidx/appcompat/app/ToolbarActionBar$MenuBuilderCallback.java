package androidx.appcompat.app;

/** ToolbarActionBar.java */
final class ToolbarActionBar$MenuBuilderCallback implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final androidx.appcompat.app.ToolbarActionBar this$0;

    public ToolbarActionBar$MenuBuilderCallback(androidx.appcompat.app.ToolbarActionBar toolbarActionBar) {
        this.this$0 = toolbarActionBar;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        return false;
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        androidx.appcompat.widget.DecorToolbar decorToolbar = toolbarActionBar.mDecorToolbar;
        boolean flag = decorToolbar.isOverflowMenuShowing();
        if (!flag) {
            androidx.appcompat.app.ToolbarActionBar toolbarActionBar2 = this.this$0;
            android.view.Window.Callback callback = toolbarActionBar2.mWindowCallback;
            boolean flag2 = callback.onPreparePanel(0, (android.view.View) null, (android.view.Menu) menuBuilder);
            if (!flag2) {
                return;
            }
            androidx.appcompat.app.ToolbarActionBar toolbarActionBar3 = this.this$0;
            android.view.Window.Callback callback2 = toolbarActionBar3.mWindowCallback;
            callback2.onMenuOpened(108, (android.view.Menu) menuBuilder);
            return;
        }
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar4 = this.this$0;
        android.view.Window.Callback callback3 = toolbarActionBar4.mWindowCallback;
        callback3.onPanelClosed(108, (android.view.Menu) menuBuilder);
    }
}
