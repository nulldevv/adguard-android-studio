package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$3 implements android.widget.AdapterView.OnItemSelectedListener {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$3(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        if (value == -1) {
            return;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
        androidx.appcompat.widget.DropDownListView dropDownListView = listPopupWindow.mDropDownList;
        if (dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
    }

    public void onNothingSelected(android.widget.AdapterView adapterView) {

    }
}
