package lowered.androidx.navigation.fragment;

/** FragmentNavigatorDestinationBuilder.kt (androidx.navigation.fragment.FragmentNavigatorDestinationBuilder) */
public final class FragmentNavigatorDestinationBuilder {
    /** Lkotlin/reflect/KClass; */
    public Object fragmentClass;

    /** <init>(Landroidx/navigation/fragment/FragmentNavigator;ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object navigator, int id, Object fragmentClass) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentClass, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, id);
        ((api.androidx.navigation.fragment.FragmentNavigatorDestinationBuilder) self).fragmentClass = fragmentClass;
        return;
    }

    /** <init>(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;Lkotlin/reflect/KClass;)V */
    public static void initialize$2(Object self, Object navigator, Object route, Object fragmentClass) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(route, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentClass, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, route);
        ((api.androidx.navigation.fragment.FragmentNavigatorDestinationBuilder) self).fragmentClass = fragmentClass;
        return;
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.FragmentNavigatorDestinationBuilder) self).build();
        return o0;
    }

    /** build()Landroidx/navigation/fragment/FragmentNavigator$Destination; */
    public static Object build2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).build2();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.FragmentNavigator$Destination.class);
        o1 = ((api.androidx.navigation.fragment.FragmentNavigatorDestinationBuilder) self).fragmentClass;
        o1 = api.s7.JvmClassMapping.b(o1);
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "fragmentClass.java.name";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) o0).setClassName(o1);
        return o0;
    }
}
