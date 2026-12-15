package lowered.androidx.constraintlayout.core.state;

/** State.java (androidx.constraintlayout.core.state.State$Helper) */
public final class State$Helper {
    /** [Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object ALIGN_HORIZONTALLY;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object ALIGN_VERTICALLY;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object BARRIER;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object FLOW;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object HORIZONTAL_CHAIN;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object LAYER;
    /** Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object VERTICAL_CHAIN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o1 = "HORIZONTAL_CHAIN";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.state.State$Helper) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.state.State$Helper.HORIZONTAL_CHAIN = o0;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o2 = "VERTICAL_CHAIN";
        i3 = 1;
        ((api.androidx.constraintlayout.core.state.State$Helper) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.state.State$Helper.VERTICAL_CHAIN = o1;
        o2 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o3 = "ALIGN_HORIZONTALLY";
        i4 = 2;
        ((api.androidx.constraintlayout.core.state.State$Helper) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.state.State$Helper.ALIGN_HORIZONTALLY = o2;
        o3 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o4 = "ALIGN_VERTICALLY";
        i5 = 3;
        ((api.androidx.constraintlayout.core.state.State$Helper) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.state.State$Helper.ALIGN_VERTICALLY = o3;
        o4 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o5 = "BARRIER";
        i6 = 4;
        ((api.androidx.constraintlayout.core.state.State$Helper) o4).$init(o5, i6);
        api.androidx.constraintlayout.core.state.State$Helper.BARRIER = o4;
        o5 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o6 = "LAYER";
        i7 = 5;
        ((api.androidx.constraintlayout.core.state.State$Helper) o5).$init(o6, i7);
        api.androidx.constraintlayout.core.state.State$Helper.LAYER = o5;
        o6 = api.androidx.constraintlayout.core.state.State$Helper.$allocate();
        o7 = "FLOW";
        i8 = 6;
        ((api.androidx.constraintlayout.core.state.State$Helper) o6).$init(o7, i8);
        api.androidx.constraintlayout.core.state.State$Helper.FLOW = o6;
        o0 = new api.androidx.constraintlayout.core.state.State$Helper[] {(api.androidx.constraintlayout.core.state.State$Helper) o0, (api.androidx.constraintlayout.core.state.State$Helper) o1, (api.androidx.constraintlayout.core.state.State$Helper) o2, (api.androidx.constraintlayout.core.state.State$Helper) o3, (api.androidx.constraintlayout.core.state.State$Helper) o4, (api.androidx.constraintlayout.core.state.State$Helper) o5, (api.androidx.constraintlayout.core.state.State$Helper) o6};
        api.androidx.constraintlayout.core.state.State$Helper.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.State$Helper.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/state/State$Helper; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Helper.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_state_State$Helper$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.State$Helper[].class);
        return o0;
    }
}
