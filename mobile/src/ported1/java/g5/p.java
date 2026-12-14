package g5;

/** R8$$SyntheticClass */
public final class p implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    public final android.view.View e;
    public final android.graphics.Rect i;
    public final t7.a j;
    public final kotlin.jvm.internal.E k;
    public final kotlin.jvm.functions.Function1 l;

    public p(android.view.View view, android.graphics.Rect rect, t7.a item, kotlin.jvm.internal.E item2, kotlin.jvm.functions.Function1 function1) {
        this.e = view;
        this.i = rect;
        this.j = item;
        this.k = item2;
        this.l = function1;
    }

    public final void onGlobalLayout() {
        android.view.View view = this.e;
        android.graphics.Rect rect = this.i;
        t7.a item = this.j;
        kotlin.jvm.internal.E item2 = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        g5.q.b(view, rect, item, item2, function1);
    }
}
