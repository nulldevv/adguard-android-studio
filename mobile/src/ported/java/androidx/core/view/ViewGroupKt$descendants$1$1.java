package androidx.core.view;

/** ViewGroup.kt */
final class ViewGroupKt$descendants$1$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.core.view.ViewGroupKt$descendants$1$1 INSTANCE;

    static {
        androidx.core.view.ViewGroupKt$descendants$1$1 item = new androidx.core.view.ViewGroupKt$descendants$1$1();
        INSTANCE = item;
    }

    public ViewGroupKt$descendants$1$1() {
        super(1);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        java.util.Iterator iterator = this.invoke(view);
        return iterator;
    }

    public final java.util.Iterator invoke(android.view.View view) {
        boolean flag = view instanceof android.view.ViewGroup;
        if (!flag) {
            if (0 == 0) {
                return null;
            }
            M8.h item = androidx.core.view.ViewGroupKt.getChildren((android.view.ViewGroup) null);
            if (item == null) {
                return null;
            }
            return item.iterator();
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
        if (viewGroup == null) {
            return null;
        }
        M8.h item2 = androidx.core.view.ViewGroupKt.getChildren(viewGroup);
        if (item2 == null) {
            return null;
        }
        return item2.iterator();
    }
}
