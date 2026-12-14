package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api21Impl$1 implements android.view.View.OnApplyWindowInsetsListener {
    androidx.core.view.WindowInsetsCompat mLastInsets;
    final androidx.core.view.OnApplyWindowInsetsListener val$listener;
    final android.view.View val$v;

    public ViewCompat$Api21Impl$1(android.view.View view, androidx.core.view.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.val$v = view;
        this.val$listener = onApplyWindowInsetsListener;
        this.mLastInsets = null;
    }

    public android.view.WindowInsets onApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
        int value = android.os.Build.VERSION.SDK_INT;
        if (value >= 30) {
            this.mLastInsets = windowInsetsCompat;
            androidx.core.view.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.val$listener;
            androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsetsCompat);
            if (value < 30) {
                androidx.core.view.ViewCompat.requestApplyInsets(view);
                return windowInsetsCompat2.toWindowInsets();
            }
            return windowInsetsCompat2.toWindowInsets();
        }
        android.view.View view2 = this.val$v;
        androidx.core.view.ViewCompat$Api21Impl.callCompatInsetAnimationCallback(windowInsets, view2);
        androidx.core.view.WindowInsetsCompat windowInsetsCompat3 = this.mLastInsets;
        boolean flag = windowInsetsCompat.equals((Object) windowInsetsCompat3);
        if (!flag) {
            this.mLastInsets = windowInsetsCompat;
            androidx.core.view.OnApplyWindowInsetsListener onApplyWindowInsetsListener2 = this.val$listener;
            androidx.core.view.WindowInsetsCompat windowInsetsCompat4 = onApplyWindowInsetsListener2.onApplyWindowInsets(view, windowInsetsCompat);
            if (value < 30) {
                androidx.core.view.ViewCompat.requestApplyInsets(view);
                return windowInsetsCompat4.toWindowInsets();
            }
            return windowInsetsCompat4.toWindowInsets();
        }
        androidx.core.view.OnApplyWindowInsetsListener onApplyWindowInsetsListener3 = this.val$listener;
        androidx.core.view.WindowInsetsCompat windowInsetsCompat5 = onApplyWindowInsetsListener3.onApplyWindowInsets(view, windowInsetsCompat);
        return windowInsetsCompat5.toWindowInsets();
    }
}
