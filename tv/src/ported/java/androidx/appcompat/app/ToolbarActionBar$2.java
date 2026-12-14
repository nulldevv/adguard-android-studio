package androidx.appcompat.app;

/** ToolbarActionBar.java */
class ToolbarActionBar$2 implements androidx.appcompat.widget.Toolbar$OnMenuItemClickListener {
    final androidx.appcompat.app.ToolbarActionBar this$0;

    public ToolbarActionBar$2(androidx.appcompat.app.ToolbarActionBar toolbarActionBar) {
        this.this$0 = toolbarActionBar;
    }

    public boolean onMenuItemClick(android.view.MenuItem menuItem) {
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        android.view.Window.Callback callback = toolbarActionBar.mWindowCallback;
        return callback.onMenuItemSelected(0, menuItem);
    }
}
