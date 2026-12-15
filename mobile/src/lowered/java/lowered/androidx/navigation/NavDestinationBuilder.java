package lowered.androidx.navigation;

/** NavDestinationBuilder.kt (androidx.navigation.NavDestinationBuilder) */
public final class NavDestinationBuilder {
    /** Ljava/util/Map; */
    public Object actions;
    /** Ljava/util/Map; */
    public Object arguments;
    /** Ljava/util/List; */
    public Object deepLinks;
    public int id;
    /** Ljava/lang/CharSequence; */
    public Object label;
    /** Landroidx/navigation/Navigator; */
    public Object navigator;
    public String route;

    /** <init>(Landroidx/navigation/Navigator;I)V */
    public static void initialize(Object self, Object navigator, int id) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, id, o0);
        return;
    }

    /** <init>(Landroidx/navigation/Navigator;ILjava/lang/String;)V */
    public static void initialize$2(Object self, Object navigator, int id, Object route) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavDestinationBuilder) self).navigator = navigator;
        ((api.androidx.navigation.NavDestinationBuilder) self).id = id;
        ((api.androidx.navigation.NavDestinationBuilder) self).route = route;
        navigator = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) navigator).$init();
        ((api.androidx.navigation.NavDestinationBuilder) self).arguments = navigator;
        navigator = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) navigator).$init();
        ((api.androidx.navigation.NavDestinationBuilder) self).deepLinks = navigator;
        navigator = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) navigator).$init();
        ((api.androidx.navigation.NavDestinationBuilder) self).actions = navigator;
        return;
    }

    /** <init>(Landroidx/navigation/Navigator;Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object navigator, Object route) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        i0 = -1;
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, i0, route);
        return;
    }

    /** action(ILkotlin/jvm/functions/Function1;)V */
    public static void action(Object self, int actionId, Object actionBuilder) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "actionBuilder";
        api.kotlin.jvm.internal.Intrinsics.g(actionBuilder, o0);
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).actions;
        oA1 = api.java.lang.Integer.valueOf(actionId);
        o1 = api.androidx.navigation.NavActionBuilder.$allocate();
        ((api.androidx.navigation.NavActionBuilder) o1).$init();
        ((api.kotlin.jvm.functions.Function1) actionBuilder).invoke(o1);
        actionBuilder = ((api.androidx.navigation.NavActionBuilder) o1).build();
        ((api.java.util.Map) o0).put(oA1, actionBuilder);
        return;
    }

    /** argument(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void argument(Object self, Object name, Object argumentBuilder) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "argumentBuilder";
        api.kotlin.jvm.internal.Intrinsics.g(argumentBuilder, o0);
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).arguments;
        o1 = api.androidx.navigation.NavArgumentBuilder.$allocate();
        ((api.androidx.navigation.NavArgumentBuilder) o1).$init();
        ((api.kotlin.jvm.functions.Function1) argumentBuilder).invoke(o1);
        argumentBuilder = ((api.androidx.navigation.NavArgumentBuilder) o1).build();
        ((api.java.util.Map) o0).put(name, argumentBuilder);
        return;
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDestinationBuilder) self).navigator;
                    o0 = ((api.androidx.navigation.Navigator) o0).createDestination();
                    o1 = ((api.androidx.navigation.NavDestinationBuilder) self).label;
                    ((api.androidx.navigation.NavDestination) o0).setLabel(o1);
                    o1 = ((api.androidx.navigation.NavDestinationBuilder) self).arguments;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavArgument.class);
                    ((api.androidx.navigation.NavDestination) o0).addArgument(o3, o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.navigation.NavDestinationBuilder) self).deepLinks;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavDeepLink.class);
                    ((api.androidx.navigation.NavDestination) o0).addDeepLink(o2);
                    block = 4; continue;
                case 6:
                    o1 = ((api.androidx.navigation.NavDestinationBuilder) self).actions;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavAction.class);
                    ((api.androidx.navigation.NavDestination) o0).putAction(i3, o2);
                    block = 7; continue;
                case 9:
                    o1 = ((api.androidx.navigation.NavDestinationBuilder) self).route;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.navigation.NavDestination) o0).setRoute(o1);
                case 11:
                    i1 = ((api.androidx.navigation.NavDestinationBuilder) self).id;
                    i2 = -1;
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    ((api.androidx.navigation.NavDestination) o0).setId(i1);
                case 13:
                    return o0;
            }
        }
    }

    /** deepLink(Ljava/lang/String;)V */
    public static void deepLink(Object self, Object uriPattern) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uriPattern";
        api.kotlin.jvm.internal.Intrinsics.g(uriPattern, o0);
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).deepLinks;
        o1 = api.androidx.navigation.NavDeepLink.$allocate();
        ((api.androidx.navigation.NavDeepLink) o1).$init(uriPattern);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** deepLink(Lkotlin/jvm/functions/Function1;)V */
    public static void deepLink2(Object self, Object navDeepLink) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "navDeepLink";
        api.kotlin.jvm.internal.Intrinsics.g(navDeepLink, o0);
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).deepLinks;
        o1 = api.androidx.navigation.NavDeepLinkDslBuilder.$allocate();
        ((api.androidx.navigation.NavDeepLinkDslBuilder) o1).$init();
        ((api.kotlin.jvm.functions.Function1) navDeepLink).invoke(o1);
        navDeepLink = ((api.androidx.navigation.NavDeepLinkDslBuilder) o1).build();
        ((api.java.util.List) o0).add(navDeepLink);
        return;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavDestinationBuilder) self).id;
        return i0;
    }

    /** getLabel()Ljava/lang/CharSequence; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).label;
        return o0;
    }

    /** getNavigator()Landroidx/navigation/Navigator; */
    public static Object getNavigator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).navigator;
        return o0;
    }

    /** getRoute()Ljava/lang/String; */
    public static Object getRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).route;
        return o0;
    }

    /** setLabel(Ljava/lang/CharSequence;)V */
    public static void setLabel(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDestinationBuilder) self).label = arg1;
        return;
    }
}
