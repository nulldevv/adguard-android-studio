package androidx.navigation;

/** NavController.kt */
final class NavController$executeRestoreState$3 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.Bundle $args;
    final java.util.List $entries;
    final kotlin.jvm.internal.E $lastNavigatedIndex;
    final kotlin.jvm.internal.D $navigated;
    final androidx.navigation.NavController this$0;

    public NavController$executeRestoreState$3(kotlin.jvm.internal.D item, java.util.List list, kotlin.jvm.internal.E item2, androidx.navigation.NavController navController, android.os.Bundle bundle) {
        super(1);
        this.$navigated = item;
        this.$entries = list;
        this.$lastNavigatedIndex = item2;
        this.this$0 = navController;
        this.$args = bundle;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        this.invoke(navBackStackEntry);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.navigation.NavBackStackEntry entry) {
        kotlin.jvm.internal.p.g((Object) entry, "entry");
        kotlin.jvm.internal.D item = this.$navigated;
        item.e = true;
        java.util.List list = this.$entries;
        int value = list.indexOf((Object) entry);
        if (value == -1) {
            java.util.List list2 = f7.q.m();
            androidx.navigation.NavController navController = this.this$0;
            androidx.navigation.NavDestination navDestination = entry.getDestination();
            android.os.Bundle bundle = this.$args;
            androidx.navigation.NavController.access$addEntryToBackStack(navController, navDestination, bundle, entry, list2);
            return;
        }
        java.util.List list3 = this.$entries;
        kotlin.jvm.internal.E item2 = this.$lastNavigatedIndex;
        int value2 = item2.e;
        int value3 = (value + 1);
        java.util.List list4 = list3.subList(value2, value3);
        kotlin.jvm.internal.E item3 = this.$lastNavigatedIndex;
        item3.e = value3;
        androidx.navigation.NavController navController2 = this.this$0;
        androidx.navigation.NavDestination navDestination2 = entry.getDestination();
        android.os.Bundle bundle2 = this.$args;
        androidx.navigation.NavController.access$addEntryToBackStack(navController2, navDestination2, bundle2, entry, list4);
    }
}
