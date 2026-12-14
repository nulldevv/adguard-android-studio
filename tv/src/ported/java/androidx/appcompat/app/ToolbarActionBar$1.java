package androidx.appcompat.app;

/** ToolbarActionBar.java */
class ToolbarActionBar$1 implements Runnable {
    final androidx.appcompat.app.ToolbarActionBar this$0;

    public ToolbarActionBar$1(androidx.appcompat.app.ToolbarActionBar toolbarActionBar) {
        this.this$0 = toolbarActionBar;
    }

    public void run() {
        androidx.appcompat.app.ToolbarActionBar toolbarActionBar = this.this$0;
        toolbarActionBar.populateOptionsMenu();
    }
}
