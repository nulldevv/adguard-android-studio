package androidx.activity;

/** ViewTreeOnBackPressedDispatcherOwner.kt */
public final class ViewTreeOnBackPressedDispatcherOwner {
    private ViewTreeOnBackPressedDispatcherOwner() {}

    public static final androidx.activity.OnBackPressedDispatcherOwner get(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1 item = androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1.INSTANCE;
        U7.h item2 = U7.k.i((Object) view, (kotlin.jvm.functions.Function1) item);
        androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 item3 = androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2.INSTANCE;
        U7.h item4 = U7.k.z(item2, (kotlin.jvm.functions.Function1) item3);
        Object object = U7.k.r(item4);
        return (androidx.activity.OnBackPressedDispatcherOwner) object;
    }

    public static final void set(android.view.View view, androidx.activity.OnBackPressedDispatcherOwner onBackPressedDispatcherOwner) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        kotlin.jvm.internal.p.f((Object) onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        int value = androidx.activity.R.id.view_tree_on_back_pressed_dispatcher_owner;
        view.setTag(value, (Object) onBackPressedDispatcherOwner);
    }
}
