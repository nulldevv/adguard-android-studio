package androidx.navigation.fragment;

/** FragmentNavigator.kt */
final class FragmentNavigator$fragmentViewObserver$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.navigation.fragment.FragmentNavigator this$0;

    public FragmentNavigator$fragmentViewObserver$1(androidx.navigation.fragment.FragmentNavigator fragmentNavigator) {
        super(1);
        this.this$0 = fragmentNavigator;
    }

    public static void a(androidx.navigation.fragment.FragmentNavigator fragmentNavigator, androidx.navigation.NavBackStackEntry navBackStackEntry, androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.navigation.fragment.FragmentNavigator$fragmentViewObserver$1.invoke$lambda$0(fragmentNavigator, navBackStackEntry, lifecycleOwner, event);
    }

    private static final void invoke$lambda$0(androidx.navigation.fragment.FragmentNavigator fragmentNavigator, androidx.navigation.NavBackStackEntry navBackStackEntry, androidx.lifecycle.LifecycleOwner owner, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) fragmentNavigator, "this$0");
        kotlin.jvm.internal.p.g((Object) navBackStackEntry, "$entry");
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        if (event != event2) {
            androidx.lifecycle.Lifecycle$Event event3 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event3) {
                return;
            }
            boolean flag = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag) {
                androidx.navigation.NavigatorState navigatorState = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
                navigatorState.markTransitionComplete(navBackStackEntry);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Marking transition complete for entry ");
            stringBuilder.append((Object) navBackStackEntry);
            stringBuilder.append(" due to fragment ");
            stringBuilder.append((Object) owner);
            stringBuilder.append(" view lifecycle reaching DESTROYED");
            String text = stringBuilder.toString();
            android.util.Log.v("FragmentNavigator", text);
            androidx.navigation.NavigatorState navigatorState2 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
            navigatorState2.markTransitionComplete(navBackStackEntry);
            return;
        }
        androidx.navigation.NavigatorState navigatorState3 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
        S8.w item = navigatorState3.getBackStack();
        Object object = item.getValue();
        java.util.List list = (java.util.List) object;
        boolean flag2 = list.contains((Object) navBackStackEntry);
        if (!flag2) {
            androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event4) {
                return;
            }
            boolean flag3 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag3) {
                androidx.navigation.NavigatorState navigatorState4 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
                navigatorState4.markTransitionComplete(navBackStackEntry);
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Marking transition complete for entry ");
            stringBuilder2.append((Object) navBackStackEntry);
            stringBuilder2.append(" due to fragment ");
            stringBuilder2.append((Object) owner);
            stringBuilder2.append(" view lifecycle reaching DESTROYED");
            String text2 = stringBuilder2.toString();
            android.util.Log.v("FragmentNavigator", text2);
            androidx.navigation.NavigatorState navigatorState5 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
            navigatorState5.markTransitionComplete(navBackStackEntry);
            return;
        }
        boolean flag4 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
        if (!flag4) {
            androidx.navigation.NavigatorState navigatorState6 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
            navigatorState6.markTransitionComplete(navBackStackEntry);
            androidx.lifecycle.Lifecycle$Event event5 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event5) {
                return;
            }
            boolean flag5 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag5) {
                androidx.navigation.NavigatorState navigatorState7 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
                navigatorState7.markTransitionComplete(navBackStackEntry);
                return;
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Marking transition complete for entry ");
            stringBuilder3.append((Object) navBackStackEntry);
            stringBuilder3.append(" due to fragment ");
            stringBuilder3.append((Object) owner);
            stringBuilder3.append(" view lifecycle reaching DESTROYED");
            String text3 = stringBuilder3.toString();
            android.util.Log.v("FragmentNavigator", text3);
            androidx.navigation.NavigatorState navigatorState8 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
            navigatorState8.markTransitionComplete(navBackStackEntry);
            return;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("Marking transition complete for entry ");
        stringBuilder4.append((Object) navBackStackEntry);
        stringBuilder4.append(" due to fragment ");
        stringBuilder4.append((Object) owner);
        stringBuilder4.append(" view lifecycle reaching RESUMED");
        String text4 = stringBuilder4.toString();
        android.util.Log.v("FragmentNavigator", text4);
        androidx.navigation.NavigatorState navigatorState9 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
        navigatorState9.markTransitionComplete(navBackStackEntry);
        androidx.lifecycle.Lifecycle$Event event6 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        if (event != event6) {
            return;
        }
        boolean flag6 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
        if (!flag6) {
            androidx.navigation.NavigatorState navigatorState10 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
            navigatorState10.markTransitionComplete(navBackStackEntry);
            return;
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("Marking transition complete for entry ");
        stringBuilder5.append((Object) navBackStackEntry);
        stringBuilder5.append(" due to fragment ");
        stringBuilder5.append((Object) owner);
        stringBuilder5.append(" view lifecycle reaching DESTROYED");
        String text5 = stringBuilder5.toString();
        android.util.Log.v("FragmentNavigator", text5);
        androidx.navigation.NavigatorState navigatorState11 = androidx.navigation.fragment.FragmentNavigator.access$getState(fragmentNavigator);
        navigatorState11.markTransitionComplete(navBackStackEntry);
    }

    public final androidx.lifecycle.LifecycleEventObserver invoke(androidx.navigation.NavBackStackEntry entry) {
        kotlin.jvm.internal.p.g((Object) entry, "entry");
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = this.this$0;
        androidx.navigation.fragment.d item = new androidx.navigation.fragment.d(fragmentNavigator, entry);
        return item;
    }

    public Object invoke(Object object) {
        androidx.navigation.NavBackStackEntry navBackStackEntry = (androidx.navigation.NavBackStackEntry) object;
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = this.invoke(navBackStackEntry);
        return lifecycleEventObserver;
    }
}
