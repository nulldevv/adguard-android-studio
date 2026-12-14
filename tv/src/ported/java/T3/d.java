package T3;

/** R8$$SyntheticClass */
public final class d implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    public final kotlin.jvm.functions.Function1 e;
    public final android.view.View i;
    public final kotlin.jvm.internal.F j;

    public d(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.F item) {
        this.e = function1;
        this.i = view;
        this.j = item;
    }

    public final void onGlobalLayout() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.view.View view = this.i;
        kotlin.jvm.internal.F item = this.j;
        T3.e.a(function1, view, item);
    }
}
