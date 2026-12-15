package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** DependencyNode.java (androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) */
public final class DependencyNode$Type {
    /** [Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object BASELINE;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object BOTTOM;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object HORIZONTAL_DIMENSION;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object LEFT;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object RIGHT;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object TOP;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object UNKNOWN;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object VERTICAL_DIMENSION;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o1 = "UNKNOWN";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.UNKNOWN = o0;
        o1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o2 = "HORIZONTAL_DIMENSION";
        i3 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.HORIZONTAL_DIMENSION = o1;
        o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o3 = "VERTICAL_DIMENSION";
        i4 = 2;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.VERTICAL_DIMENSION = o2;
        o3 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o4 = "LEFT";
        i5 = 3;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.LEFT = o3;
        o4 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o5 = "RIGHT";
        i6 = 4;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o4).$init(o5, i6);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.RIGHT = o4;
        o5 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o6 = "TOP";
        i7 = 5;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o5).$init(o6, i7);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.TOP = o5;
        o6 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o7 = "BOTTOM";
        i8 = 6;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o6).$init(o7, i8);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.BOTTOM = o6;
        o7 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$allocate();
        o8 = "BASELINE";
        i9 = 7;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o7).$init(o8, i9);
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.BASELINE = o7;
        o0 = new api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[] {(api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o0, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o1, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o2, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o3, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o4, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o5, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o6, (api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type) o7};
        api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_widgets_analyzer_DependencyNode$Type$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type[].class);
        return o0;
    }
}
