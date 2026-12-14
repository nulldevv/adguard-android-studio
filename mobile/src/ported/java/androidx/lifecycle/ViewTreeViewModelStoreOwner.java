package androidx.lifecycle;

/** ViewTreeViewModelStoreOwner.kt */
public final class ViewTreeViewModelStoreOwner {
    private ViewTreeViewModelStoreOwner() {}

    public static final androidx.lifecycle.ViewModelStoreOwner get(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1 item = androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1.INSTANCE;
        M8.h item2 = M8.k.h((Object) view, (kotlin.jvm.functions.Function1) item);
        androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 item3 = androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2.INSTANCE;
        M8.h item4 = M8.k.z(item2, (kotlin.jvm.functions.Function1) item3);
        Object object = M8.k.r(item4);
        return (androidx.lifecycle.ViewModelStoreOwner) object;
    }

    public static final void set(android.view.View view, androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        int value = androidx.lifecycle.viewmodel.R.id.view_tree_view_model_store_owner;
        view.setTag(value, (Object) viewModelStoreOwner);
    }
}
