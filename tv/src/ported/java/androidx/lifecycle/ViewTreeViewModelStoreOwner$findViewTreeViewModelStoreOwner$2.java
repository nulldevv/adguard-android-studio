package androidx.lifecycle;

/** ViewTreeViewModelStoreOwner.kt */
final class ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 INSTANCE;

    static {
        androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 item = new androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2();
        INSTANCE = item;
    }

    public ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2() {
        super(1);
    }

    public final androidx.lifecycle.ViewModelStoreOwner invoke(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = androidx.lifecycle.viewmodel.R.id.view_tree_view_model_store_owner;
        Object object = view.getTag(value);
        boolean flag = object instanceof androidx.lifecycle.ViewModelStoreOwner;
        if (!flag) {
            return null;
        }
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = (androidx.lifecycle.ViewModelStoreOwner) object;
        return viewModelStoreOwner;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = this.invoke(view);
        return viewModelStoreOwner;
    }
}
