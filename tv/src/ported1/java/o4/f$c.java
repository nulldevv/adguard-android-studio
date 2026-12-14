package o4;

/** View.kt */
public final class f$c implements android.view.View.OnLayoutChangeListener {
    public final o4.f a;
    public final android.view.View b;
    public final android.view.View c;
    public final g4.b d;

    public f$c(o4.f item, android.view.View view, android.view.View view2, g4.b item2) {
        this.a = item;
        this.b = view;
        this.c = view2;
        this.d = item2;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        o4.f item = this.a;
        android.view.View view2 = this.b;
        android.view.View view3 = this.c;
        g4.b item2 = this.d;
        o4.f.g(item, view2, view3, item2);
    }
}
