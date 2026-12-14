package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$ListSelectorHider implements Runnable {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$ListSelectorHider(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public void run() {
        androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
        listPopupWindow.clearListSelection();
    }
}
