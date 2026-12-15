package lowered.androidx.constraintlayout.core.state;

/** State.java (androidx.constraintlayout.core.state.State$Direction) */
public final class State$Direction {
    /** [Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object BOTTOM;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object END;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object LEFT;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object RIGHT;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object START;
    /** Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object TOP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o1 = "LEFT";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.state.State$Direction) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.state.State$Direction.LEFT = o0;
        o1 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o2 = "RIGHT";
        i3 = 1;
        ((api.androidx.constraintlayout.core.state.State$Direction) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.state.State$Direction.RIGHT = o1;
        o2 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o3 = "START";
        i4 = 2;
        ((api.androidx.constraintlayout.core.state.State$Direction) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.state.State$Direction.START = o2;
        o3 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o4 = "END";
        i5 = 3;
        ((api.androidx.constraintlayout.core.state.State$Direction) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.state.State$Direction.END = o3;
        o4 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o5 = "TOP";
        i6 = 4;
        ((api.androidx.constraintlayout.core.state.State$Direction) o4).$init(o5, i6);
        api.androidx.constraintlayout.core.state.State$Direction.TOP = o4;
        o5 = api.androidx.constraintlayout.core.state.State$Direction.$allocate();
        o6 = "BOTTOM";
        i7 = 5;
        ((api.androidx.constraintlayout.core.state.State$Direction) o5).$init(o6, i7);
        api.androidx.constraintlayout.core.state.State$Direction.BOTTOM = o5;
        o0 = new api.androidx.constraintlayout.core.state.State$Direction[] {(api.androidx.constraintlayout.core.state.State$Direction) o0, (api.androidx.constraintlayout.core.state.State$Direction) o1, (api.androidx.constraintlayout.core.state.State$Direction) o2, (api.androidx.constraintlayout.core.state.State$Direction) o3, (api.androidx.constraintlayout.core.state.State$Direction) o4, (api.androidx.constraintlayout.core.state.State$Direction) o5};
        api.androidx.constraintlayout.core.state.State$Direction.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Direction.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.State$Direction.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/state/State$Direction; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Direction.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_state_State$Direction$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.State$Direction[].class);
        return o0;
    }
}
