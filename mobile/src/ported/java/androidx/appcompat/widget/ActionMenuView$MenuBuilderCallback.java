package androidx.appcompat.widget;

/** ActionMenuView.java */
class ActionMenuView$MenuBuilderCallback implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final androidx.appcompat.widget.ActionMenuView this$0;

    public ActionMenuView$MenuBuilderCallback(androidx.appcompat.widget.ActionMenuView actionMenuView) {
        this.this$0 = actionMenuView;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.this$0;
        androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener onMenuItemClickListener = actionMenuView.mOnMenuItemClickListener;
        if (onMenuItemClickListener == null) {
            return false;
        }
        boolean flag = onMenuItemClickListener.onMenuItemClick(menuItem);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder$Callback callback = actionMenuView.mMenuBuilderCallback;
        if (callback == null) {
            return;
        }
        callback.onMenuModeChange(menuBuilder);
    }
}
