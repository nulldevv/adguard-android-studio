package androidx.appcompat.widget;

/** ToolbarWidgetWrapper.java */
class ToolbarWidgetWrapper$1 implements android.view.View.OnClickListener {
    final androidx.appcompat.view.menu.ActionMenuItem mNavItem;
    final androidx.appcompat.widget.ToolbarWidgetWrapper this$0;

    public ToolbarWidgetWrapper$1(androidx.appcompat.widget.ToolbarWidgetWrapper toolbarWidgetWrapper) {
        this.this$0 = toolbarWidgetWrapper;
        androidx.appcompat.widget.Toolbar toolbar = toolbarWidgetWrapper.mToolbar;
        android.content.Context context = ((android.view.View) toolbar).getContext();
        CharSequence charSequence = toolbarWidgetWrapper.mTitle;
        androidx.appcompat.view.menu.ActionMenuItem actionMenuItem = new androidx.appcompat.view.menu.ActionMenuItem(context, 0, 0x102002c, 0, 0, charSequence);
        this.mNavItem = actionMenuItem;
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.widget.ToolbarWidgetWrapper toolbarWidgetWrapper = this.this$0;
        android.view.Window.Callback callback = toolbarWidgetWrapper.mWindowCallback;
        if (callback == null) {
            return;
        }
        boolean flag = toolbarWidgetWrapper.mMenuPrepared;
        if (!flag) {
            return;
        }
        androidx.appcompat.view.menu.ActionMenuItem actionMenuItem = this.mNavItem;
        callback.onMenuItemSelected(0, (android.view.MenuItem) actionMenuItem);
    }
}
