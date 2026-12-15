package lowered.androidx.constraintlayout.core;

/** SolverVariable.java (androidx.constraintlayout.core.SolverVariable$Type) */
public final class SolverVariable$Type {
    /** [Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object CONSTANT;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object ERROR;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object SLACK;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object UNKNOWN;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object UNRESTRICTED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.androidx.constraintlayout.core.SolverVariable$Type.$allocate();
        o1 = "UNRESTRICTED";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.SolverVariable$Type) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED = o0;
        o1 = api.androidx.constraintlayout.core.SolverVariable$Type.$allocate();
        o2 = "CONSTANT";
        i3 = 1;
        ((api.androidx.constraintlayout.core.SolverVariable$Type) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.SolverVariable$Type.CONSTANT = o1;
        o2 = api.androidx.constraintlayout.core.SolverVariable$Type.$allocate();
        o3 = "SLACK";
        i4 = 2;
        ((api.androidx.constraintlayout.core.SolverVariable$Type) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.SolverVariable$Type.SLACK = o2;
        o3 = api.androidx.constraintlayout.core.SolverVariable$Type.$allocate();
        o4 = "ERROR";
        i5 = 3;
        ((api.androidx.constraintlayout.core.SolverVariable$Type) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.SolverVariable$Type.ERROR = o3;
        o4 = api.androidx.constraintlayout.core.SolverVariable$Type.$allocate();
        o5 = "UNKNOWN";
        i6 = 4;
        ((api.androidx.constraintlayout.core.SolverVariable$Type) o4).$init(o5, i6);
        api.androidx.constraintlayout.core.SolverVariable$Type.UNKNOWN = o4;
        o0 = new api.androidx.constraintlayout.core.SolverVariable$Type[] {(api.androidx.constraintlayout.core.SolverVariable$Type) o0, (api.androidx.constraintlayout.core.SolverVariable$Type) o1, (api.androidx.constraintlayout.core.SolverVariable$Type) o2, (api.androidx.constraintlayout.core.SolverVariable$Type) o3, (api.androidx.constraintlayout.core.SolverVariable$Type) o4};
        api.androidx.constraintlayout.core.SolverVariable$Type.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.SolverVariable$Type.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.SolverVariable$Type.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/SolverVariable$Type; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.SolverVariable$Type.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_SolverVariable$Type$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.SolverVariable$Type[].class);
        return o0;
    }
}
