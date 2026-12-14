package W4;

/** R8$$SyntheticClass */
public final class e implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    public final kotlin.jvm.functions.Function1 e;
    public final android.view.View i;
    public final kotlin.jvm.internal.G j;

    public e(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.G item) {
        this.e = function1;
        this.i = view;
        this.j = item;
    }

    public final void onGlobalLayout() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.view.View view = this.i;
        kotlin.jvm.internal.G item = this.j;
        W4.f.a(function1, view, item);
    }
}
