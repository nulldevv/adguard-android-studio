package androidx.navigation;

/** NavController.kt */
final class NavController$NavControllerNavigatorState$pop$1 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.navigation.NavBackStackEntry $popUpTo;
    final boolean $saveState;
    final androidx.navigation.NavController$NavControllerNavigatorState this$0;

    public NavController$NavControllerNavigatorState$pop$1(androidx.navigation.NavController$NavControllerNavigatorState navControllerNavigatorState, androidx.navigation.NavBackStackEntry navBackStackEntry, boolean flag) {
        super(0);
        this.this$0 = navControllerNavigatorState;
        this.$popUpTo = navBackStackEntry;
        this.$saveState = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.navigation.NavController$NavControllerNavigatorState navControllerNavigatorState = this.this$0;
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.$popUpTo;
        boolean flag = this.$saveState;
        androidx.navigation.NavController$NavControllerNavigatorState.access$pop$s261051546(navControllerNavigatorState, navBackStackEntry, flag);
    }
}
