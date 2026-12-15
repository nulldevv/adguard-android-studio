package lowered.androidx.constraintlayout.widget;

/** ConstraintAttribute.java (androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) */
public final class ConstraintAttribute$AttributeType {
    /** [Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object BOOLEAN_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object COLOR_DRAWABLE_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object COLOR_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object DIMENSION_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object FLOAT_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object INT_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object REFERENCE_TYPE;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object STRING_TYPE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o1 = "INT_TYPE";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o0).$init(o1, i2);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.INT_TYPE = o0;
        o1 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o2 = "FLOAT_TYPE";
        i3 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o1).$init(o2, i3);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.FLOAT_TYPE = o1;
        o2 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o3 = "COLOR_TYPE";
        i4 = 2;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o2).$init(o3, i4);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.COLOR_TYPE = o2;
        o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o4 = "COLOR_DRAWABLE_TYPE";
        i5 = 3;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o3).$init(o4, i5);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE = o3;
        o4 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o5 = "STRING_TYPE";
        i6 = 4;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o4).$init(o5, i6);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.STRING_TYPE = o4;
        o5 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o6 = "BOOLEAN_TYPE";
        i7 = 5;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o5).$init(o6, i7);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.BOOLEAN_TYPE = o5;
        o6 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o7 = "DIMENSION_TYPE";
        i8 = 6;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o6).$init(o7, i8);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.DIMENSION_TYPE = o6;
        o7 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$allocate();
        o8 = "REFERENCE_TYPE";
        i9 = 7;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o7).$init(o8, i9);
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.REFERENCE_TYPE = o7;
        o0 = new api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType[] {(api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o0, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o1, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o2, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o3, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o4, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o5, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o6, (api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType) o7};
        api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_widget_ConstraintAttribute$AttributeType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType[].class);
        return o0;
    }
}
