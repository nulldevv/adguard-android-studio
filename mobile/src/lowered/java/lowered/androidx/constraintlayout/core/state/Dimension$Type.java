package lowered.androidx.constraintlayout.core.state;

/** Dimension.java (androidx.constraintlayout.core.state.Dimension$Type) */
public final class Dimension$Type {
    /** [Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object FIXED;
    /** Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object MATCH_CONSTRAINT;
    /** Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object MATCH_PARENT;
    /** Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object WRAP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.constraintlayout.core.state.Dimension$Type.$allocate();
        o1 = "FIXED";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.state.Dimension$Type) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.state.Dimension$Type.FIXED = o0;
        o1 = api.androidx.constraintlayout.core.state.Dimension$Type.$allocate();
        o2 = "WRAP";
        i3 = 1;
        ((api.androidx.constraintlayout.core.state.Dimension$Type) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.state.Dimension$Type.WRAP = o1;
        o2 = api.androidx.constraintlayout.core.state.Dimension$Type.$allocate();
        o3 = "MATCH_PARENT";
        i4 = 2;
        ((api.androidx.constraintlayout.core.state.Dimension$Type) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.state.Dimension$Type.MATCH_PARENT = o2;
        o3 = api.androidx.constraintlayout.core.state.Dimension$Type.$allocate();
        o4 = "MATCH_CONSTRAINT";
        i5 = 3;
        ((api.androidx.constraintlayout.core.state.Dimension$Type) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.state.Dimension$Type.MATCH_CONSTRAINT = o3;
        o0 = new api.androidx.constraintlayout.core.state.Dimension$Type[] {(api.androidx.constraintlayout.core.state.Dimension$Type) o0, (api.androidx.constraintlayout.core.state.Dimension$Type) o1, (api.androidx.constraintlayout.core.state.Dimension$Type) o2, (api.androidx.constraintlayout.core.state.Dimension$Type) o3};
        api.androidx.constraintlayout.core.state.Dimension$Type.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension$Type.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Dimension$Type.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/state/Dimension$Type; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.Dimension$Type.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_state_Dimension$Type$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Dimension$Type[].class);
        return o0;
    }
}
