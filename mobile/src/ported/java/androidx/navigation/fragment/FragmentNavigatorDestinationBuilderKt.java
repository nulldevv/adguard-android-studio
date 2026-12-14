package androidx.navigation.fragment;

/** FragmentNavigatorDestinationBuilder.kt */
public final class FragmentNavigatorDestinationBuilderKt {
    private FragmentNavigatorDestinationBuilderKt() {}

    public static final void fragment(androidx.navigation.NavGraphBuilder navGraphBuilder, int value) {
        kotlin.jvm.internal.p.g((Object) navGraphBuilder, "<this>");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.FragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = (androidx.navigation.fragment.FragmentNavigator) navigator;
        kotlin.jvm.internal.p.m(4, "F");
        Class type2 = androidx.fragment.app.Fragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type2);
        androidx.navigation.fragment.FragmentNavigatorDestinationBuilder fragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.FragmentNavigatorDestinationBuilder(fragmentNavigator, value, kClass);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) fragmentNavigatorDestinationBuilder);
    }

    public static final void fragment(androidx.navigation.NavGraphBuilder navGraphBuilder, int value, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.g((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.FragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = (androidx.navigation.fragment.FragmentNavigator) navigator;
        kotlin.jvm.internal.p.m(4, "F");
        Class type2 = androidx.fragment.app.Fragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type2);
        androidx.navigation.fragment.FragmentNavigatorDestinationBuilder fragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.FragmentNavigatorDestinationBuilder(fragmentNavigator, value, kClass);
        builder.invoke((Object) fragmentNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) fragmentNavigatorDestinationBuilder);
    }

    public static final void fragment(androidx.navigation.NavGraphBuilder navGraphBuilder, String route) {
        kotlin.jvm.internal.p.g((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.g((Object) route, "route");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.FragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = (androidx.navigation.fragment.FragmentNavigator) navigator;
        kotlin.jvm.internal.p.m(4, "F");
        Class type2 = androidx.fragment.app.Fragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type2);
        androidx.navigation.fragment.FragmentNavigatorDestinationBuilder fragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.FragmentNavigatorDestinationBuilder(fragmentNavigator, route, kClass);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) fragmentNavigatorDestinationBuilder);
    }

    public static final void fragment(androidx.navigation.NavGraphBuilder navGraphBuilder, String route, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.g((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.g((Object) route, "route");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.fragment.FragmentNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = (androidx.navigation.fragment.FragmentNavigator) navigator;
        kotlin.jvm.internal.p.m(4, "F");
        Class type2 = androidx.fragment.app.Fragment.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type2);
        androidx.navigation.fragment.FragmentNavigatorDestinationBuilder fragmentNavigatorDestinationBuilder = new androidx.navigation.fragment.FragmentNavigatorDestinationBuilder(fragmentNavigator, route, kClass);
        builder.invoke((Object) fragmentNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) fragmentNavigatorDestinationBuilder);
    }
}
