package androidx.lifecycle;

/** ViewTreeViewModelStoreOwner.kt */
final class ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1 INSTANCE;

    static {
        androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1 item = new androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1();
        INSTANCE = item;
    }

    public ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1() {
        super(1);
    }

    public final android.view.View invoke(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        android.view.ViewParent viewParent = view.getParent();
        boolean flag = viewParent instanceof android.view.View;
        if (!flag) {
            return null;
        }
        android.view.View view2 = (android.view.View) viewParent;
        return view2;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = this.invoke(view);
        return view2;
    }
}
