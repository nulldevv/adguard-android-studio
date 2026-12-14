package androidx.appcompat.app;

/** ToolbarActionBar.java */
class ToolbarActionBar$ToolbarMenuCallback implements androidx.appcompat.app.AppCompatDelegateImpl$ActionBarMenuCallback {
    final androidx.appcompat.app.ToolbarActionBar this$0;

    public ToolbarActionBar$ToolbarMenuCallback(androidx.appcompat.app.ToolbarActionBar toolbarActionBar) {
        this.this$0 = toolbarActionBar;
    }

    public android.view.View onCreatePanelView(int value) {
        if (value != 0) {
            return null;
        }
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        androidx.appcompat.widget.DecorToolbar decorToolbar = toolbarActionBar.mDecorToolbar;
        android.content.Context context = decorToolbar.getContext();
        return new android.view.View(context);
    }

    public boolean onPreparePanel(int value) {
        if (value != 0) {
            return false;
        }
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        boolean flag = toolbarActionBar.mToolbarMenuPrepared;
        if (flag) {
            return false;
        }
        androidx.appcompat.widget.DecorToolbar decorToolbar = toolbarActionBar.mDecorToolbar;
        decorToolbar.setMenuPrepared();
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar2 = this.this$0;
        toolbarActionBar2.mToolbarMenuPrepared = true;
        return false;
    }
}
