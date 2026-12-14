package androidx.navigation.fragment;

/** DialogFragmentNavigatorDestinationBuilder.kt */
public final class DialogFragmentNavigatorDestinationBuilderKt {
    private DialogFragmentNavigatorDestinationBuilderKt() {}

    public static final void dialog(androidx.navigation.NavGraphBuilder navGraphBuilder, int value) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.DialogFragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator = (androidx.navigation.fragment.DialogFragmentNavigator) navigator;
        kotlin.jvm.internal.p.l(4, "F");
        Class type2 = androidx.fragment.app.DialogFragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type2);
        androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder dialogFragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder(dialogFragmentNavigator, value, kClass);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) dialogFragmentNavigatorDestinationBuilder);
    }

    public static final void dialog(androidx.navigation.NavGraphBuilder navGraphBuilder, int value, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.DialogFragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator = (androidx.navigation.fragment.DialogFragmentNavigator) navigator;
        kotlin.jvm.internal.p.l(4, "F");
        Class type2 = androidx.fragment.app.DialogFragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type2);
        androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder dialogFragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder(dialogFragmentNavigator, value, kClass);
        builder.invoke((Object) dialogFragmentNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) dialogFragmentNavigatorDestinationBuilder);
    }

    public static final void dialog(androidx.navigation.NavGraphBuilder navGraphBuilder, String route) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.f((Object) route, "route");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.DialogFragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator = (androidx.navigation.fragment.DialogFragmentNavigator) navigator;
        kotlin.jvm.internal.p.l(4, "F");
        Class type2 = androidx.fragment.app.DialogFragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type2);
        androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder dialogFragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder(dialogFragmentNavigator, route, kClass);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) dialogFragmentNavigatorDestinationBuilder);
    }

    public static final void dialog(androidx.navigation.NavGraphBuilder navGraphBuilder, String route, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.f((Object) route, "route");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.DialogFragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator = (androidx.navigation.fragment.DialogFragmentNavigator) navigator;
        kotlin.jvm.internal.p.l(4, "F");
        Class type2 = androidx.fragment.app.DialogFragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type2);
        androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder dialogFragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder(dialogFragmentNavigator, route, kClass);
        builder.invoke((Object) dialogFragmentNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) dialogFragmentNavigatorDestinationBuilder);
    }
}
