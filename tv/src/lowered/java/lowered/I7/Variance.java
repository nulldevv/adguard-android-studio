package lowered.I7;

/** Variance.kt (I7.x0) */
public final class Variance {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LI7/x0; */
    public static Object[] $VALUES;
    /** LI7/x0; */
    public static Object INVARIANT;
    /** LI7/x0; */
    public static Object IN_VARIANCE;
    /** LI7/x0; */
    public static Object OUT_VARIANCE;
    public boolean allowsInPosition;
    public boolean allowsOutPosition;
    public String label;
    public int superpositionFactor;

    /** $values()[LI7/x0; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.I7.Variance.INVARIANT;
        o1 = api.I7.Variance.IN_VARIANCE;
        o2 = api.I7.Variance.OUT_VARIANCE;
        o0 = new api.I7.Variance[] {(api.I7.Variance) o0, (api.I7.Variance) o1, (api.I7.Variance) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o13 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0;
        o7 = api.I7.Variance.$allocate();
        i5 = 1;
        i6 = 0;
        o6 = null;
        o1 = "INVARIANT";
        i2 = 0;
        o2 = null;
        o3 = "";
        i4 = 1;
        o0 = o7;
        ((api.I7.Variance) o0).$init(o1, i2, o3, i4, i5, i6);
        api.I7.Variance.INVARIANT = o7;
        o0 = api.I7.Variance.$allocate();
        i13 = 0;
        o13 = null;
        i14 = -1;
        o9 = "IN_VARIANCE";
        i10 = 1;
        o11 = "in";
        i12 = 1;
        o8 = o0;
        ((api.I7.Variance) o8).$init(o9, i10, o11, i12, i13, i14);
        api.I7.Variance.IN_VARIANCE = o0;
        o0 = api.I7.Variance.$allocate();
        i6 = 1;
        i7 = 1;
        o2 = "OUT_VARIANCE";
        i3 = 2;
        o4 = "out";
        i5 = 0;
        o5 = null;
        o1 = o0;
        ((api.I7.Variance) o1).$init(o2, i3, o4, i5, i6, i7);
        api.I7.Variance.OUT_VARIANCE = o0;
        o0 = api.I7.Variance.$values();
        api.I7.Variance.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.I7.Variance.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;ZZI)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.I7.Variance) self).label = arg3;
        ((api.I7.Variance) self).allowsInPosition = arg4;
        ((api.I7.Variance) self).allowsOutPosition = arg5;
        ((api.I7.Variance) self).superpositionFactor = arg6;
        return;
    }

    /** valueOf(Ljava/lang/String;)LI7/x0; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.I7.Variance.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I7.Variance.class);
        return arg1;
    }

    /** values()[LI7/x0; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.I7.Variance.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.I7.Variance[].class);
        return o0;
    }

    /** getAllowsOutPosition()Z */
    public static int getAllowsOutPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I7.Variance) self).allowsOutPosition;
        return i0;
    }

    /** getLabel()Ljava/lang/String; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.Variance) self).label;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.Variance) self).label;
        return o0;
    }
}
