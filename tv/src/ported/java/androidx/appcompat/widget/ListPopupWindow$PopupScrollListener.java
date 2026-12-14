package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$PopupScrollListener implements android.widget.AbsListView.OnScrollListener {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$PopupScrollListener(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public void onScroll(android.widget.AbsListView absListView, int value, int value2, int value3) {

    }

    public void onScrollStateChanged(android.widget.AbsListView absListView, int value) {
        if (value != 1) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
        boolean flag = listPopupWindow.isInputMethodNotNeeded();
        if (flag) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow2 = this.this$0;
        android.widget.PopupWindow popupWindow = listPopupWindow2.mPopup;
        android.view.View view = popupWindow.getContentView();
        if (view == null) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow3 = this.this$0;
        android.os.Handler handler = listPopupWindow3.mHandler;
        androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable = listPopupWindow3.mResizePopupRunnable;
        handler.removeCallbacks((Runnable) resizePopupRunnable);
        androidx.appcompat.widget.ListPopupWindow listPopupWindow4 = this.this$0;
        androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable2 = listPopupWindow4.mResizePopupRunnable;
        resizePopupRunnable2.run();
    }
}
