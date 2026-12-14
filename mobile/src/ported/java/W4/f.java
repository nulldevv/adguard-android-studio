package W4;

/** ListenerExtensions.kt */
public final class f {
    private f() {}

    public static void a(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.G item) {
        W4.f.c(function1, view, item);
    }

    public static final void b(android.view.View view, kotlin.jvm.functions.Function1 action) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        kotlin.jvm.internal.p.g((Object) action, "action");
        kotlin.jvm.internal.G item = new kotlin.jvm.internal.G();
        W4.e item2 = new W4.e(action, view, item);
        item.e = item2;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Object object = item.e;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (android.view.ViewTreeObserver.OnGlobalLayoutListener) object;
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.G item) {
        kotlin.jvm.internal.p.g((Object) function1, "$action");
        kotlin.jvm.internal.p.g((Object) view, "$this_addOnViewDrawnListener");
        kotlin.jvm.internal.p.g((Object) item, "$listener");
        function1.invoke((Object) view);
        Object object = item.e;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (android.view.ViewTreeObserver.OnGlobalLayoutListener) object;
        if (onGlobalLayoutListener == null) {
            return;
        }
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }
}
