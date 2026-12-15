package lowered.androidx.navigation;

/** NavGraphBuilder.kt (androidx.navigation.NavGraphBuilder) */
public final class NavGraphBuilder {
    /** Ljava/util/List; */
    public Object destinations;
    /** Landroidx/navigation/NavigatorProvider; */
    public Object provider;
    public int startDestinationId;
    public String startDestinationRoute;

    /** <init>(Landroidx/navigation/NavigatorProvider;II)V */
    public static void initialize(Object self, Object provider, int id, int startDestination) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
        o0 = api.androidx.navigation.NavGraphNavigator.class;
        o0 = ((api.androidx.navigation.NavigatorProvider) provider).getNavigator(o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(o0, id);
        oA2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA2).$init();
        ((api.androidx.navigation.NavGraphBuilder) self).destinations = oA2;
        ((api.androidx.navigation.NavGraphBuilder) self).provider = provider;
        ((api.androidx.navigation.NavGraphBuilder) self).startDestinationId = startDestination;
        return;
    }

    /** <init>(Landroidx/navigation/NavigatorProvider;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object provider, Object startDestination, Object route) throws Throwable {
        Object o0 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
        o0 = "startDestination";
        api.kotlin.jvm.internal.Intrinsics.g(startDestination, o0);
        o0 = api.androidx.navigation.NavGraphNavigator.class;
        o0 = ((api.androidx.navigation.NavigatorProvider) provider).getNavigator(o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(o0, route);
        route = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) route).$init();
        ((api.androidx.navigation.NavGraphBuilder) self).destinations = route;
        ((api.androidx.navigation.NavGraphBuilder) self).provider = provider;
        ((api.androidx.navigation.NavGraphBuilder) self).startDestinationRoute = startDestination;
        return;
    }

    /** addDestination(Landroidx/navigation/NavDestination;)V */
    public static void addDestination(Object self, Object destination) throws Throwable {
        Object o0 = null;
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.g(destination, o0);
        o0 = ((api.androidx.navigation.NavGraphBuilder) self).destinations;
        ((api.java.util.Collection) o0).add(destination);
        return;
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphBuilder) self).build();
        return o0;
    }

    /** build()Landroidx/navigation/NavGraph; */
    public static Object build2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDestinationBuilder) self).build2();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    o1 = ((api.androidx.navigation.NavGraphBuilder) self).destinations;
                    ((api.androidx.navigation.NavGraph) o0).addDestinations(o1);
                    i1 = ((api.androidx.navigation.NavGraphBuilder) self).startDestinationId;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.androidx.navigation.NavGraphBuilder) self).startDestinationRoute;
                    if (o2 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavDestinationBuilder) self).getRoute();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must set a start destination route";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must set a start destination id";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o2 = ((api.androidx.navigation.NavGraphBuilder) self).startDestinationRoute;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.androidx.navigation.NavGraph) o0).setStartDestination(o2);
                    block = 8; continue;
                case 7:
                    ((api.androidx.navigation.NavGraph) o0).setStartDestination(i1);
                case 8:
                    return o0;
            }
        }
    }

    /** destination(Landroidx/navigation/NavDestinationBuilder;)V */
    public static void destination(Object self, Object navDestination) throws Throwable {
        Object o0 = null;
        o0 = "navDestination";
        api.kotlin.jvm.internal.Intrinsics.g(navDestination, o0);
        o0 = ((api.androidx.navigation.NavGraphBuilder) self).destinations;
        navDestination = ((api.androidx.navigation.NavDestinationBuilder) navDestination).build();
        ((api.java.util.Collection) o0).add(navDestination);
        return;
    }

    /** getProvider()Landroidx/navigation/NavigatorProvider; */
    public static Object getProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphBuilder) self).provider;
        return o0;
    }

    /** unaryPlus(Landroidx/navigation/NavDestination;)V */
    public static void unaryPlus(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.navigation.NavGraphBuilder) self).addDestination(arg1);
        return;
    }
}
