package B6;

/** ViewExtension.kt */
public final class e {
    private e() {}

    public static final void a(android.view.View view, long value) {
        kotlin.jvm.internal.p.g((Object) view, "$this$circularRevealed");
        view.setVisibility(4);
        B6.e$a item = new B6.e$a(view, value);
        view.post((Runnable) item);
    }

    public static final int b(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "$this$getStatusBarHeight");
        android.graphics.Rect rect = new android.graphics.Rect();
        android.content.Context context = view.getContext();
        boolean flag2 = context instanceof android.app.Activity;
        if (!flag2) {
            return 0;
        }
        if (!flag) {
            return 0;
        }
        android.app.Activity activity = (android.app.Activity) context;
        android.view.Window window = activity.getWindow();
        kotlin.jvm.internal.p.f((Object) window, "context.window");
        android.view.View view2 = window.getDecorView();
        view2.getWindowVisibleDisplayFrame(rect);
        int value = rect.top;
        return value;
    }

    public static final android.graphics.Point c(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "$this$getViewPointOnScreen");
        int[] array = new int[] {0, 0};
        view.getLocationOnScreen(array);
        int value = array[0];
        int value2 = array[1];
        return new android.graphics.Point(value, value2);
    }

    public static final void d(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "$this$visible");
        if (!flag) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
    }
}
