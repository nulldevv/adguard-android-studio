package W4;

/** R8$$SyntheticClass */
public final class n implements android.view.ViewTreeObserver.OnPreDrawListener {
    public final android.view.View e;
    public final android.graphics.Rect i;
    public final W4.m j;
    public final W4.m k;

    public n(android.view.View view, android.graphics.Rect rect, W4.m item, W4.m item2) {
        this.e = view;
        this.i = rect;
        this.j = item;
        this.k = item2;
    }

    public final boolean onPreDraw() {
        android.view.View view = this.e;
        android.graphics.Rect rect = this.i;
        W4.m item = this.j;
        W4.m item2 = this.k;
        return W4.o.a(view, rect, item, item2);
    }
}
