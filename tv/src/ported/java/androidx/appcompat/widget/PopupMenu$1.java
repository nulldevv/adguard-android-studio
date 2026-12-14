package androidx.appcompat.widget;

/** PopupMenu.java */
class PopupMenu$1 implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    final androidx.appcompat.widget.PopupMenu this$0;

    public PopupMenu$1(androidx.appcompat.widget.PopupMenu popupMenu) {
        this.this$0 = popupMenu;
    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        androidx.appcompat.widget.PopupMenu popupMenu = this.this$0;
        androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener onMenuItemClickListener = popupMenu.mMenuItemClickListener;
        if (onMenuItemClickListener == null) {
            return false;
        }
        return onMenuItemClickListener.onMenuItemClick(menuItem);
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {

    }
}
