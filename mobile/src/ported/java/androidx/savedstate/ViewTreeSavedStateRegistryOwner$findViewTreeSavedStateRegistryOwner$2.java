package androidx.savedstate;

/** ViewTreeSavedStateRegistryOwner.kt */
final class ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 INSTANCE;

    static {
        androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 item = new androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2();
        INSTANCE = item;
    }

    public ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2() {
        super(1);
    }

    public final androidx.savedstate.SavedStateRegistryOwner invoke(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = androidx.savedstate.R.id.view_tree_saved_state_registry_owner;
        Object object = view.getTag(value);
        boolean flag = object instanceof androidx.savedstate.SavedStateRegistryOwner;
        if (!flag) {
            return null;
        }
        androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) object;
        return savedStateRegistryOwner;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner = this.invoke(view);
        return savedStateRegistryOwner;
    }
}
