package androidx.appcompat.view.menu;

/** CascadingMenuPopup.java */
class CascadingMenuPopup$CascadingMenuInfo {
    public final androidx.appcompat.view.menu.MenuBuilder menu;
    public final int position;
    public final androidx.appcompat.widget.MenuPopupWindow window;

    public CascadingMenuPopup$CascadingMenuInfo(androidx.appcompat.widget.MenuPopupWindow menuPopupWindow, androidx.appcompat.view.menu.MenuBuilder menuBuilder, int value) {
        this.window = menuPopupWindow;
        this.menu = menuBuilder;
        this.position = value;
    }

    public android.widget.ListView getListView() {
        androidx.appcompat.widget.MenuPopupWindow menuPopupWindow = this.window;
        return ((androidx.appcompat.widget.ListPopupWindow) menuPopupWindow).getListView();
    }
}
