package androidx.activity;

/** ViewTreeOnBackPressedDispatcherOwner.kt */
final class ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1 INSTANCE;

    static {
        androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1 item = new androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1();
        INSTANCE = item;
    }

    public ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1() {
        super(1);
    }

    public final android.view.View invoke(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        android.view.ViewParent viewParent = it.getParent();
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
