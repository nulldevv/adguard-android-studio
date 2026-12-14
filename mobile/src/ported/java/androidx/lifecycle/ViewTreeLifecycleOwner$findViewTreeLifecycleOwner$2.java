package androidx.lifecycle;

/** ViewTreeLifecycleOwner.kt */
final class ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 INSTANCE;

    static {
        androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 item = new androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2();
        INSTANCE = item;
    }

    public ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2() {
        super(1);
    }

    public final androidx.lifecycle.LifecycleOwner invoke(android.view.View viewParent) {
        kotlin.jvm.internal.p.g((Object) viewParent, "viewParent");
        int value = androidx.lifecycle.runtime.R.id.view_tree_lifecycle_owner;
        Object object = viewParent.getTag(value);
        boolean flag = object instanceof androidx.lifecycle.LifecycleOwner;
        if (!flag) {
            return null;
        }
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        return lifecycleOwner;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.lifecycle.LifecycleOwner lifecycleOwner = this.invoke(view);
        return lifecycleOwner;
    }
}
