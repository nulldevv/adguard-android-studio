package lowered.i1;

/** IPv6RoutingStrategy.kt (i1.g) */
public final class IPv6RoutingStrategy {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Li1/g; */
    public static Object[] $VALUES;
    /** Li1/g; */
    public static Object DisableRouting;
    /** Li1/g; */
    public static Object DoNothing;
    /** Li1/g; */
    public static Object RouteUsingNatTable;
    /** Li1/g; */
    public static Object RouteUsingTransparentProxy;

    /** $values()[Li1/g; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.i1.IPv6RoutingStrategy.DisableRouting;
        o1 = api.i1.IPv6RoutingStrategy.DoNothing;
        o2 = api.i1.IPv6RoutingStrategy.RouteUsingTransparentProxy;
        o3 = api.i1.IPv6RoutingStrategy.RouteUsingNatTable;
        o0 = new api.i1.IPv6RoutingStrategy[] {(api.i1.IPv6RoutingStrategy) o0, (api.i1.IPv6RoutingStrategy) o1, (api.i1.IPv6RoutingStrategy) o2, (api.i1.IPv6RoutingStrategy) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.i1.IPv6RoutingStrategy.$allocate();
        o1 = "DisableRouting";
        i2 = 0;
        o2 = null;
        ((api.i1.IPv6RoutingStrategy) o0).$init(o1, i2);
        api.i1.IPv6RoutingStrategy.DisableRouting = o0;
        o0 = api.i1.IPv6RoutingStrategy.$allocate();
        o1 = "DoNothing";
        i2 = 1;
        ((api.i1.IPv6RoutingStrategy) o0).$init(o1, i2);
        api.i1.IPv6RoutingStrategy.DoNothing = o0;
        o0 = api.i1.IPv6RoutingStrategy.$allocate();
        o1 = "RouteUsingTransparentProxy";
        i2 = 2;
        ((api.i1.IPv6RoutingStrategy) o0).$init(o1, i2);
        api.i1.IPv6RoutingStrategy.RouteUsingTransparentProxy = o0;
        o0 = api.i1.IPv6RoutingStrategy.$allocate();
        o1 = "RouteUsingNatTable";
        i2 = 3;
        ((api.i1.IPv6RoutingStrategy) o0).$init(o1, i2);
        api.i1.IPv6RoutingStrategy.RouteUsingNatTable = o0;
        o0 = api.i1.IPv6RoutingStrategy.$values();
        api.i1.IPv6RoutingStrategy.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.i1.IPv6RoutingStrategy.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.i1.IPv6RoutingStrategy.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Li1/g; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.i1.IPv6RoutingStrategy.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.i1.IPv6RoutingStrategy.class);
        return arg1;
    }

    /** values()[Li1/g; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.i1.IPv6RoutingStrategy.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.i1.IPv6RoutingStrategy[].class);
        return o0;
    }

    /** getExplanation()Ljava/lang/String; */
    public static Object getExplanation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i1.IPv6RoutingStrategy$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = "Route using a nat table";
                    block = 9; continue;
                case 5:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 6:
                    o0 = "Route using transparent proxy";
                    block = 9; continue;
                case 7:
                    o0 = "Do nothing";
                    block = 9; continue;
                case 8:
                    o0 = "Disable routing";
                case 9:
                    return o0;
            }
        }
    }
}
