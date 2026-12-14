package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$ResizePopupRunnable implements Runnable {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$ResizePopupRunnable(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public void run() {
        androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
        androidx.appcompat.widget.DropDownListView dropDownListView = listPopupWindow.mDropDownList;
        if (dropDownListView == null) {
            return;
        }
        boolean flag = ((android.view.View) dropDownListView).isAttachedToWindow();
        if (!flag) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow2 = this.this$0;
        androidx.appcompat.widget.DropDownListView dropDownListView2 = listPopupWindow2.mDropDownList;
        int value = ((android.widget.AdapterView) dropDownListView2).getCount();
        androidx.appcompat.widget.ListPopupWindow listPopupWindow3 = this.this$0;
        androidx.appcompat.widget.DropDownListView dropDownListView3 = listPopupWindow3.mDropDownList;
        int value2 = ((android.view.ViewGroup) dropDownListView3).getChildCount();
        if (value <= value2) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow4 = this.this$0;
        androidx.appcompat.widget.DropDownListView dropDownListView4 = listPopupWindow4.mDropDownList;
        int value3 = ((android.view.ViewGroup) dropDownListView4).getChildCount();
        androidx.appcompat.widget.ListPopupWindow listPopupWindow5 = this.this$0;
        int value4 = listPopupWindow5.mListItemExpandMaximum;
        if (value3 > value4) {
            return;
        }
        android.widget.PopupWindow popupWindow = listPopupWindow5.mPopup;
        popupWindow.setInputMethodMode(2);
        androidx.appcompat.widget.ListPopupWindow listPopupWindow6 = this.this$0;
        listPopupWindow6.show();
    }
}
