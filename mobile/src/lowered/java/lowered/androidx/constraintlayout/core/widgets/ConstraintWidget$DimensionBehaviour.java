package lowered.androidx.constraintlayout.core.widgets;

/** ConstraintWidget.java (androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) */
public final class ConstraintWidget$DimensionBehaviour {
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object FIXED;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object MATCH_CONSTRAINT;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object MATCH_PARENT;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object WRAP_CONTENT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$allocate();
        o1 = "FIXED";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED = o0;
        o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$allocate();
        o2 = "WRAP_CONTENT";
        i3 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT = o1;
        o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$allocate();
        o3 = "MATCH_CONSTRAINT";
        i4 = 2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT = o2;
        o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$allocate();
        o4 = "MATCH_PARENT";
        i5 = 3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT = o3;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o0, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o1, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o2, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o3};
        api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_widgets_ConstraintWidget$DimensionBehaviour$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[].class);
        return o0;
    }
}
