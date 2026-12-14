package androidx.savedstate;

/** ViewTreeSavedStateRegistryOwner.kt */
public final class ViewTreeSavedStateRegistryOwner {
    private ViewTreeSavedStateRegistryOwner() {}

    public static final androidx.savedstate.SavedStateRegistryOwner get(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1 item = androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1.INSTANCE;
        M8.h item2 = M8.k.h((Object) view, (kotlin.jvm.functions.Function1) item);
        androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2 item3 = androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2.INSTANCE;
        M8.h item4 = M8.k.z(item2, (kotlin.jvm.functions.Function1) item3);
        Object object = M8.k.r(item4);
        return (androidx.savedstate.SavedStateRegistryOwner) object;
    }

    public static final void set(android.view.View view, androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        int value = androidx.savedstate.R.id.view_tree_saved_state_registry_owner;
        view.setTag(value, (Object) savedStateRegistryOwner);
    }
}
