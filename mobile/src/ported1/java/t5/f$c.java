package t5;

/** View.kt */
public final class f$c implements android.view.View.OnLayoutChangeListener {
    public final t5.f a;
    public final android.view.View b;
    public final android.view.View c;
    public final k5.f d;

    public f$c(t5.f item, android.view.View view, android.view.View view2, k5.f item2) {
        this.a = item;
        this.b = view;
        this.c = view2;
        this.d = item2;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        t5.f item = this.a;
        android.view.View view2 = this.b;
        android.view.View view3 = this.c;
        k5.f item2 = this.d;
        t5.f.g(item, view2, view3, item2);
    }
}
