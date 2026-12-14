package androidx.navigation;

/** NavController.kt */
final class NavController$executePopOperations$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlin.jvm.internal.D $popped;
    final kotlin.jvm.internal.D $receivedPop;
    final boolean $saveState;
    final n6.h $savedState;
    final androidx.navigation.NavController this$0;

    public NavController$executePopOperations$1(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, androidx.navigation.NavController navController, boolean flag, n6.h item3) {
        super(1);
        this.$receivedPop = item;
        this.$popped = item2;
        this.this$0 = navController;
        this.$saveState = flag;
        this.$savedState = item3;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        this.invoke(navBackStackEntry);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavBackStackEntry entry) {
        kotlin.jvm.internal.p.f((Object) entry, "entry");
        kotlin.jvm.internal.D item = this.$receivedPop;
        item.e = true;
        kotlin.jvm.internal.D item2 = this.$popped;
        item2.e = true;
        androidx.navigation.NavController navController = this.this$0;
        boolean flag = this.$saveState;
        n6.h item3 = this.$savedState;
        androidx.navigation.NavController.access$popEntryFromBackStack(navController, entry, flag, item3);
    }
}
