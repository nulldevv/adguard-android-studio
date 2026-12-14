package androidx.navigation;

/** NavController.kt */
final class NavController$activity$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.navigation.NavController$activity$1 INSTANCE;

    static {
        androidx.navigation.NavController$activity$1 item = new androidx.navigation.NavController$activity$1();
        INSTANCE = item;
    }

    public NavController$activity$1() {
        super(1);
    }

    public final android.content.Context invoke(android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof android.content.ContextWrapper;
        if (!flag) {
            return null;
        }
        android.content.ContextWrapper contextWrapper = (android.content.ContextWrapper) it;
        android.content.Context context = contextWrapper.getBaseContext();
        return context;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        android.content.Context context2 = this.invoke(context);
        return context2;
    }
}
