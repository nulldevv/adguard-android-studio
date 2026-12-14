package androidx.lifecycle;

/** ViewTreeViewModel.kt */
public final class ViewTreeViewModelKt {
    private ViewTreeViewModelKt() {}

    public static final androidx.lifecycle.ViewModelStoreOwner findViewTreeViewModelStoreOwner(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        return androidx.lifecycle.ViewTreeViewModelStoreOwner.get(view);
    }
}
