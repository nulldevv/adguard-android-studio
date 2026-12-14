package androidx.navigation;

/** ActivityNavigatorDestinationBuilder.kt */
public final class ActivityNavigatorDestinationBuilderKt {
    private ActivityNavigatorDestinationBuilderKt() {}

    public static final void activity(androidx.navigation.NavGraphBuilder navGraphBuilder, int value, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.ActivityNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.ActivityNavigator activityNavigator = (androidx.navigation.ActivityNavigator) navigator;
        androidx.navigation.ActivityNavigatorDestinationBuilder activityNavigatorDestinationBuilder = new androidx.navigation.ActivityNavigatorDestinationBuilder(activityNavigator, value);
        builder.invoke((Object) activityNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) activityNavigatorDestinationBuilder);
    }

    public static final void activity(androidx.navigation.NavGraphBuilder navGraphBuilder, String route, kotlin.jvm.functions.Function1 builder) {
        kotlin.jvm.internal.p.f((Object) navGraphBuilder, "<this>");
        kotlin.jvm.internal.p.f((Object) route, "route");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        androidx.navigation.NavigatorProvider navigatorProvider = navGraphBuilder.getProvider();
        Class type = androidx.navigation.ActivityNavigator.class;
        androidx.navigation.Navigator navigator = navigatorProvider.getNavigator(type);
        androidx.navigation.ActivityNavigator activityNavigator = (androidx.navigation.ActivityNavigator) navigator;
        androidx.navigation.ActivityNavigatorDestinationBuilder activityNavigatorDestinationBuilder = new androidx.navigation.ActivityNavigatorDestinationBuilder(activityNavigator, route);
        builder.invoke((Object) activityNavigatorDestinationBuilder);
        navGraphBuilder.destination((androidx.navigation.NavDestinationBuilder) activityNavigatorDestinationBuilder);
    }
}
