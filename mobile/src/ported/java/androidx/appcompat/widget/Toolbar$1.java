package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$1 implements androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener {
    final androidx.appcompat.widget.Toolbar this$0;

    public Toolbar$1(androidx.appcompat.widget.Toolbar toolbar) {
        this.this$0 = toolbar;
    }

    public boolean onMenuItemClick(android.view.MenuItem menuItem) {
        androidx.appcompat.widget.Toolbar toolbar = this.this$0;
        androidx.core.view.MenuHostHelper menuHostHelper = toolbar.mMenuHostHelper;
        boolean flag = menuHostHelper.onMenuItemSelected(menuItem);
        if (!flag) {
            androidx.appcompat.widget.Toolbar toolbar2 = this.this$0;
            androidx.appcompat.widget.Toolbar$OnMenuItemClickListener onMenuItemClickListener = toolbar2.mOnMenuItemClickListener;
            if (onMenuItemClickListener == null) {
                return false;
            }
            return onMenuItemClickListener.onMenuItemClick(menuItem);
        }
        return true;
    }
}
