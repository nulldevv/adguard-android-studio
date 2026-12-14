package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$3 implements androidx.core.view.OnApplyWindowInsetsListener {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$3(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        int value = windowInsetsCompat.getSystemWindowInsetTop();
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        int value2 = appCompatDelegateImpl.updateStatusGuard(windowInsetsCompat, (android.graphics.Rect) null);
        if (value == value2) {
            return androidx.core.view.ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
        }
        int value3 = windowInsetsCompat.getSystemWindowInsetLeft();
        int value4 = windowInsetsCompat.getSystemWindowInsetRight();
        int value5 = windowInsetsCompat.getSystemWindowInsetBottom();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = windowInsetsCompat.replaceSystemWindowInsets(value3, value2, value4, value5);
        return androidx.core.view.ViewCompat.onApplyWindowInsets(view, windowInsetsCompat2);
    }
}
