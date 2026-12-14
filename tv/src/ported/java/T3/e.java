package T3;

/** ListenerExtensions.kt */
public final class e {
    private e() {}

    public static void a(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.F item) {
        T3.e.c(function1, view, item);
    }

    public static final void b(android.view.View view, kotlin.jvm.functions.Function1 action) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        kotlin.jvm.internal.p.f((Object) action, "action");
        kotlin.jvm.internal.F item = new kotlin.jvm.internal.F();
        T3.d item2 = new T3.d(action, view, item);
        item.e = item2;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Object object = item.e;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (android.view.ViewTreeObserver.OnGlobalLayoutListener) object;
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, android.view.View view, kotlin.jvm.internal.F item) {
        kotlin.jvm.internal.p.f((Object) function1, "$action");
        kotlin.jvm.internal.p.f((Object) view, "$this_addOnViewDrawnListener");
        kotlin.jvm.internal.p.f((Object) item, "$listener");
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
