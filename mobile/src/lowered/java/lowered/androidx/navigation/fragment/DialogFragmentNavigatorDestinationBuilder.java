package lowered.androidx.navigation.fragment;

/** DialogFragmentNavigatorDestinationBuilder.kt (androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) */
public final class DialogFragmentNavigatorDestinationBuilder {
    /** Lkotlin/reflect/KClass; */
    public Object fragmentClass;

    /** <init>(Landroidx/navigation/fragment/DialogFragmentNavigator;ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object navigator, int id, Object fragmentClass) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentClass, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, id);
        ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass = fragmentClass;
        return;
    }

    /** <init>(Landroidx/navigation/fragment/DialogFragmentNavigator;Ljava/lang/String;Lkotlin/reflect/KClass;)V */
    public static void initialize$2(Object self, Object navigator, Object route, Object fragmentClass) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(route, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentClass, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, route);
        ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass = fragmentClass;
        return;
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).build();
        return o0;
    }

    /** build()Landroidx/navigation/fragment/DialogFragmentNavigator$Destination; */
    public static Object build2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).build2();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.DialogFragmentNavigator$Destination.class);
        o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass;
        o1 = api.s7.JvmClassMapping.b(o1);
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "fragmentClass.java.name";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$Destination) o0).setClassName(o1);
        return o0;
    }
}
