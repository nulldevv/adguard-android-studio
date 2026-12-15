package lowered.androidx.navigation;

/** NavDestinationBuilder.kt (androidx.navigation.NavActionBuilder) */
public final class NavActionBuilder {
    /** Ljava/util/Map; */
    public Object defaultArguments;
    public int destinationId;
    /** Landroidx/navigation/NavOptions; */
    public Object navOptions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.navigation.NavActionBuilder) self).defaultArguments = o0;
        return;
    }

    /** build$navigation_common_release()Landroidx/navigation/NavAction; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.NavAction.$allocate();
                    i1 = ((api.androidx.navigation.NavActionBuilder) self).destinationId;
                    o2 = ((api.androidx.navigation.NavActionBuilder) self).navOptions;
                    o3 = ((api.androidx.navigation.NavActionBuilder) self).defaultArguments;
                    i3 = ((api.java.util.Map) o3).isEmpty();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    i3 = 0;
                    o3 = null;
                    block = 3; continue;
                case 2:
                    o3 = ((api.androidx.navigation.NavActionBuilder) self).defaultArguments;
                    o3 = api.n6.L.y(o3);
                    i4 = 0;
                    o4 = null;
                    o4 = new api.m6.Tuples$n[i4];
                    o3 = ((api.java.util.Collection) o3).toArray(o4);
                    o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n[].class);
                    i4 = java.lang.reflect.Array.getLength(o3);
                    o3 = api.java.util.Arrays.copyOf$2(o3, i4);
                    o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n[].class);
                    o3 = api.androidx.core.os.BundleKt.bundleOf(o3);
                case 3:
                    ((api.androidx.navigation.NavAction) o0).$init(i1, o2, o3);
                    return o0;
            }
        }
    }

    /** getDefaultArguments()Ljava/util/Map; */
    public static Object getDefaultArguments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavActionBuilder) self).defaultArguments;
        return o0;
    }

    /** getDestinationId()I */
    public static int getDestinationId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavActionBuilder) self).destinationId;
        return i0;
    }

    /** navOptions(Lkotlin/jvm/functions/Function1;)V */
    public static void navOptions(Object self, Object optionsBuilder) throws Throwable {
        Object o0 = null;
        o0 = "optionsBuilder";
        api.kotlin.jvm.internal.Intrinsics.f(optionsBuilder, o0);
        o0 = api.androidx.navigation.NavOptionsBuilder.$allocate();
        ((api.androidx.navigation.NavOptionsBuilder) o0).$init();
        ((api.kotlin.jvm.functions.Function1) optionsBuilder).invoke(o0);
        optionsBuilder = ((api.androidx.navigation.NavOptionsBuilder) o0).build();
        ((api.androidx.navigation.NavActionBuilder) self).navOptions = optionsBuilder;
        return;
    }

    /** setDestinationId(I)V */
    public static void setDestinationId(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.NavActionBuilder) self).destinationId = arg1;
        return;
    }
}
