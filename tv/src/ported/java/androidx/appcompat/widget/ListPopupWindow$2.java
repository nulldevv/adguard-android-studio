package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$2 implements Runnable {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$2(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public void run() {
        androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
        android.view.View view = listPopupWindow.getAnchorView();
        if (view == null) {
            return;
        }
        android.os.IBinder iBinder = view.getWindowToken();
        if (iBinder == null) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow2 = this.this$0;
        listPopupWindow2.show();
    }
}
