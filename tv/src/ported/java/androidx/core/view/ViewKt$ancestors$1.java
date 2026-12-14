package androidx.core.view;

/** View.kt */
final class ViewKt$ancestors$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final androidx.core.view.ViewKt$ancestors$1 INSTANCE;

    static {
        androidx.core.view.ViewKt$ancestors$1 item = new androidx.core.view.ViewKt$ancestors$1();
        INSTANCE = item;
    }

    public ViewKt$ancestors$1() {
        super(1, android.view.ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    public final android.view.ViewParent invoke(android.view.ViewParent viewParent) {
        return viewParent.getParent();
    }

    public Object invoke(Object object) {
        android.view.ViewParent viewParent = (android.view.ViewParent) object;
        android.view.ViewParent viewParent2 = this.invoke(viewParent);
        return viewParent2;
    }
}
