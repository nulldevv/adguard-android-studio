package androidx.lifecycle;

/** ViewTreeLifecycleOwner.kt */
final class ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1 INSTANCE;

    static {
        androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1 item = new androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1();
        INSTANCE = item;
    }

    public ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1() {
        super(1);
    }

    public final android.view.View invoke(android.view.View currentView) {
        kotlin.jvm.internal.p.g((Object) currentView, "currentView");
        android.view.ViewParent viewParent = currentView.getParent();
        boolean flag = viewParent instanceof android.view.View;
        if (!flag) {
            return null;
        }
        android.view.View view = (android.view.View) viewParent;
        return view;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = this.invoke(view);
        return view2;
    }
}
