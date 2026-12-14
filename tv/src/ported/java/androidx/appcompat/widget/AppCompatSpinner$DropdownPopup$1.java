package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$DropdownPopup$1 implements android.widget.AdapterView.OnItemClickListener {
    final androidx.appcompat.widget.AppCompatSpinner$DropdownPopup this$1;
    final androidx.appcompat.widget.AppCompatSpinner val$this$0;

    public AppCompatSpinner$DropdownPopup$1(androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup, androidx.appcompat.widget.AppCompatSpinner appCompatSpinner) {
        this.this$1 = dropdownPopup;
        this.val$this$0 = appCompatSpinner;
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup = this.this$1;
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = dropdownPopup.this$0;
        ((android.widget.AdapterView) appCompatSpinner).setSelection(value);
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup2 = this.this$1;
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner2 = dropdownPopup2.this$0;
        android.widget.AdapterView.OnItemClickListener onItemClickListener = ((android.widget.AdapterView) appCompatSpinner2).getOnItemClickListener();
        if (onItemClickListener == null) {
            androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup3 = this.this$1;
            ((androidx.appcompat.widget.ListPopupWindow) dropdownPopup3).dismiss();
            return;
        }
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup4 = this.this$1;
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner3 = dropdownPopup4.this$0;
        android.widget.ListAdapter listAdapter = dropdownPopup4.mAdapter;
        long value3 = ((android.widget.Adapter) listAdapter).getItemId(value);
        ((android.widget.AdapterView) appCompatSpinner3).performItemClick(view, value, value3);
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup5 = this.this$1;
        ((androidx.appcompat.widget.ListPopupWindow) dropdownPopup5).dismiss();
    }
}
