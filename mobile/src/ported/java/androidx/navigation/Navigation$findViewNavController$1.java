package androidx.navigation;

/** Navigation.kt */
final class Navigation$findViewNavController$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.Navigation$findViewNavController$1 INSTANCE;

    static {
        androidx.navigation.Navigation$findViewNavController$1 item = new androidx.navigation.Navigation$findViewNavController$1();
        INSTANCE = item;
    }

    public Navigation$findViewNavController$1() {
        super(1);
    }

    public final android.view.View invoke(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.view.ViewParent viewParent = it.getParent();
        boolean flag = viewParent instanceof android.view.View;
        if (!flag) {
            return null;
        }
        android.view.View view = (android.view.View) viewParent;
        return view;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = this.invoke(view);
        return view2;
    }
}
