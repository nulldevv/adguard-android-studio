package androidx.activity;

/** ViewTreeOnBackPressedDispatcherOwner.kt */
final class ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 INSTANCE;

    static {
        androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 item = new androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2();
        INSTANCE = item;
    }

    public ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2() {
        super(1);
    }

    public final androidx.activity.OnBackPressedDispatcherOwner invoke(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = androidx.activity.R.id.view_tree_on_back_pressed_dispatcher_owner;
        Object object = it.getTag(value);
        boolean flag = object instanceof androidx.activity.OnBackPressedDispatcherOwner;
        if (!flag) {
            return null;
        }
        androidx.activity.OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (androidx.activity.OnBackPressedDispatcherOwner) object;
        return onBackPressedDispatcherOwner;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.activity.OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = this.invoke(view);
        return onBackPressedDispatcherOwner;
    }
}
