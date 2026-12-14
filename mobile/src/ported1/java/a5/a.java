package a5;

/** R8$$SyntheticClass */
public final class a implements androidx.core.view.OnApplyWindowInsetsListener {
    public final a5.b a;
    public final android.view.View b;
    public final int c;

    public a(a5.b item, android.view.View view, int value) {
        this.a = item;
        this.b = view;
        this.c = value;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        a5.b item = this.a;
        android.view.View view2 = this.b;
        int value = this.c;
        return a5.b.c(item, view2, value, view, windowInsetsCompat);
    }
}
