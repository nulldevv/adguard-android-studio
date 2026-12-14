package lowered.androidx.navigation.fragment;

/** androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder */
public final class DialogFragmentNavigatorDestinationBuilder {
    /** Lkotlin/reflect/KClass; */
    public Object fragmentClass;

    /** <init>(Landroidx/navigation/fragment/DialogFragmentNavigator;ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(arg1, arg2);
        ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass = arg3;
        return;
    }

    /** <init>(Landroidx/navigation/fragment/DialogFragmentNavigator;Ljava/lang/String;Lkotlin/reflect/KClass;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "route";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "fragmentClass";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(arg1, arg2);
        ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass = arg3;
        return;
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).build();
        return o0;
    }

    /** build()Landroidx/navigation/fragment/DialogFragmentNavigator$Destination; */
    public static Object build$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.navigation.NavDestinationBuilder) self).$parent$build();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.DialogFragmentNavigator$Destination.class);
        o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigatorDestinationBuilder) self).fragmentClass;
        o1 = api.s7.a.b(o1);
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "fragmentClass.java.name";
        api.kotlin.jvm.internal.p.f(o1, o2);
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$Destination) o0).setClassName(o1);
        return o0;
    }
}
