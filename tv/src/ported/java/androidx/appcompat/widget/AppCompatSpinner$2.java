package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$2 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    final androidx.appcompat.widget.AppCompatSpinner this$0;

    public AppCompatSpinner$2(androidx.appcompat.widget.AppCompatSpinner appCompatSpinner) {
        this.this$0 = appCompatSpinner;
    }

    public void onGlobalLayout() {
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner = this.this$0;
        androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup spinnerPopup = appCompatSpinner.getInternalPopup();
        boolean flag = spinnerPopup.isShowing();
        if (flag) {
            androidx.appcompat.widget.AppCompatSpinner appCompatSpinner2 = this.this$0;
            android.view.ViewTreeObserver viewTreeObserver = ((android.view.View) appCompatSpinner2).getViewTreeObserver();
            if (viewTreeObserver == null) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
            return;
        }
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner3 = this.this$0;
        appCompatSpinner3.showPopup();
        androidx.appcompat.widget.AppCompatSpinner appCompatSpinner4 = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver2 = ((android.view.View) appCompatSpinner4).getViewTreeObserver();
        if (viewTreeObserver2 == null) {
            return;
        }
        viewTreeObserver2.removeOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) this);
    }
}
