package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$DropdownPopup$3 implements android.widget.PopupWindow.OnDismissListener {
    final androidx.appcompat.widget.AppCompatSpinner$DropdownPopup this$1;
    final android.view.ViewTreeObserver.OnGlobalLayoutListener val$layoutListener;

    public AppCompatSpinner$DropdownPopup$3(androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup, android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.this$1 = dropdownPopup;
        this.val$layoutListener = onGlobalLayoutListener;
    }

    public void onDismiss() {
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup dropdownPopup = this.this$1;
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = dropdownPopup.this$0;
        android.view.ViewTreeObserver viewTreeObserver = ((android.view.View) appCompatSpinner).getViewTreeObserver();
        if (viewTreeObserver == null) {
            return;
        }
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.val$layoutListener;
        viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
    }
}
