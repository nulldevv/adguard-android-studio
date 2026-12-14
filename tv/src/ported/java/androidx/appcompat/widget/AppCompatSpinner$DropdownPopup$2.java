package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$DropdownPopup$2 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    final androidx.appcompat.widget.AppCompatSpinner$DropdownPopup this$1;

    public AppCompatSpinner$DropdownPopup$2(androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup) {
        this.this$1 = dropdownPopup;
    }

    public void onGlobalLayout() {
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup = this.this$1;
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = dropdownPopup.this$0;
        boolean flag = dropdownPopup.isVisibleToUser((android.view.View) appCompatSpinner);
        if (flag) {
            androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup2 = this.this$1;
            dropdownPopup2.computeContentWidth();
            androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup3 = this.this$1;
            androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.access$001(dropdownPopup3);
            return;
        }
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup4 = this.this$1;
        ((androidx.appcompat.widget.ListPopupWindow) dropdownPopup4).dismiss();
    }
}
