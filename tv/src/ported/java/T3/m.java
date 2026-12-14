package T3;

/** R8$$SyntheticClass */
public final class m implements android.view.ViewTreeObserver.OnPreDrawListener {
    public final android.view.View e;
    public final android.graphics.Rect i;
    public final T3.l j;
    public final T3.l k;

    public m(android.view.View view, android.graphics.Rect rect, T3.l item, T3.l item2) {
        this.e = view;
        this.i = rect;
        this.j = item;
        this.k = item2;
    }

    public final boolean onPreDraw() {
        android.view.View view = this.e;
        android.graphics.Rect rect = this.i;
        T3.l item = this.j;
        T3.l item2 = this.k;
        return T3.n.a(view, rect, item, item2);
    }
}
