package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$4 implements androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$4(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void onFitSystemWindows(android.graphics.Rect rect) {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        int value = appCompatDelegateImpl.updateStatusGuard((androidx.core.view.WindowInsetsCompat) null, rect);
        rect.top = value;
    }
}
