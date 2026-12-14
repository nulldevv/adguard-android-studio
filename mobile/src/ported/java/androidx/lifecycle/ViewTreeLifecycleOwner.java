package androidx.lifecycle;

/** ViewTreeLifecycleOwner.kt */
public final class ViewTreeLifecycleOwner {
    private ViewTreeLifecycleOwner() {}

    public static final androidx.lifecycle.LifecycleOwner get(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1 item = androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1.INSTANCE;
        M8.h item2 = M8.k.h((Object) view, (kotlin.jvm.functions.Function1) item);
        androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 item3 = androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2.INSTANCE;
        M8.h item4 = M8.k.z(item2, (kotlin.jvm.functions.Function1) item3);
        Object object = M8.k.r(item4);
        return (androidx.lifecycle.LifecycleOwner) object;
    }

    public static final void set(android.view.View view, androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        int value = androidx.lifecycle.runtime.R.id.view_tree_lifecycle_owner;
        view.setTag(value, (Object) lifecycleOwner);
    }
}
