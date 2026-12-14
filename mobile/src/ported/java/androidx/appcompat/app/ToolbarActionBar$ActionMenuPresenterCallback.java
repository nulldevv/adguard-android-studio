package androidx.appcompat.app;

/** ToolbarActionBar.java */
final class ToolbarActionBar$ActionMenuPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter$Callback {
    private boolean mClosingActionMenu;
    final androidx.appcompat.app.ToolbarActionBar this$0;

    public ToolbarActionBar$ActionMenuPresenterCallback(androidx.appcompat.app.ToolbarActionBar toolbarActionBar) {
        this.this$0 = toolbarActionBar;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        boolean flag2 = this.mClosingActionMenu;
        if (!flag2) {
            this.mClosingActionMenu = true;
            androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
            androidx.appcompat.widget.DecorToolbar decorToolbar = toolbarActionBar.mDecorToolbar;
            decorToolbar.dismissPopupMenus();
            androidx.appcompat.app.ToolbarActionBar toolbarActionBar2 = this.this$0;
            android.view.Window.Callback callback = toolbarActionBar2.mWindowCallback;
            callback.onPanelClosed(108, (android.view.Menu) menuBuilder);
            this.mClosingActionMenu = false;
            return;
        }
    }

    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        android.view.Window.Callback callback = toolbarActionBar.mWindowCallback;
        callback.onMenuOpened(108, (android.view.Menu) menuBuilder);
        return true;
    }
}
