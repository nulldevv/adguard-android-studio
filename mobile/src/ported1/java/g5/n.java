package g5;

/** R8$$SyntheticClass */
public final class n implements androidx.core.view.OnApplyWindowInsetsListener {
    public final g5.q a;
    public final int b;
    public final boolean c;
    public final android.view.View d;

    public n(g5.q item, int value, boolean flag, android.view.View view) {
        this.a = item;
        this.b = value;
        this.c = flag;
        this.d = view;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        g5.q item = this.a;
        int value = this.b;
        boolean flag = this.c;
        android.view.View view2 = this.d;
        return g5.q.c(item, value, flag, view2, view, windowInsetsCompat);
    }
}
