package lowered.androidx.constraintlayout.core.state;

/** State.java (androidx.constraintlayout.core.state.State$Chain) */
public final class State$Chain {
    /** [Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object PACKED;
    /** Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object SPREAD;
    /** Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object SPREAD_INSIDE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.androidx.constraintlayout.core.state.State$Chain.$allocate();
        o1 = "SPREAD";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.state.State$Chain) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.state.State$Chain.SPREAD = o0;
        o1 = api.androidx.constraintlayout.core.state.State$Chain.$allocate();
        o2 = "SPREAD_INSIDE";
        i3 = 1;
        ((api.androidx.constraintlayout.core.state.State$Chain) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.state.State$Chain.SPREAD_INSIDE = o1;
        o2 = api.androidx.constraintlayout.core.state.State$Chain.$allocate();
        o3 = "PACKED";
        i4 = 2;
        ((api.androidx.constraintlayout.core.state.State$Chain) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.state.State$Chain.PACKED = o2;
        o0 = new api.androidx.constraintlayout.core.state.State$Chain[] {(api.androidx.constraintlayout.core.state.State$Chain) o0, (api.androidx.constraintlayout.core.state.State$Chain) o1, (api.androidx.constraintlayout.core.state.State$Chain) o2};
        api.androidx.constraintlayout.core.state.State$Chain.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Chain.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.State$Chain.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/state/State$Chain; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Chain.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_state_State$Chain$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.State$Chain[].class);
        return o0;
    }
}
