package lowered.T5;

/** Mask.java (T5.h$a) */
public final class Mask$a {
    /** [LT5/h$a; */
    public static Object[] $VALUES;
    /** LT5/h$a; */
    public static Object MASK_MODE_ADD;
    /** LT5/h$a; */
    public static Object MASK_MODE_INTERSECT;
    /** LT5/h$a; */
    public static Object MASK_MODE_NONE;
    /** LT5/h$a; */
    public static Object MASK_MODE_SUBTRACT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.T5.Mask$a.$allocate();
        o1 = "MASK_MODE_ADD";
        i2 = 0;
        o2 = null;
        ((api.T5.Mask$a) o0).$init(o1, i2);
        api.T5.Mask$a.MASK_MODE_ADD = o0;
        o1 = api.T5.Mask$a.$allocate();
        o2 = "MASK_MODE_SUBTRACT";
        i3 = 1;
        ((api.T5.Mask$a) o1).$init(o2, i3);
        api.T5.Mask$a.MASK_MODE_SUBTRACT = o1;
        o2 = api.T5.Mask$a.$allocate();
        o3 = "MASK_MODE_INTERSECT";
        i4 = 2;
        ((api.T5.Mask$a) o2).$init(o3, i4);
        api.T5.Mask$a.MASK_MODE_INTERSECT = o2;
        o3 = api.T5.Mask$a.$allocate();
        o4 = "MASK_MODE_NONE";
        i5 = 3;
        ((api.T5.Mask$a) o3).$init(o4, i5);
        api.T5.Mask$a.MASK_MODE_NONE = o3;
        o0 = new api.T5.Mask$a[] {(api.T5.Mask$a) o0, (api.T5.Mask$a) o1, (api.T5.Mask$a) o2, (api.T5.Mask$a) o3};
        api.T5.Mask$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LT5/h$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T5.Mask$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T5.Mask$a.class);
        return arg1;
    }

    /** values()[LT5/h$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T5.Mask$a.$VALUES;
        o0 = ((api.arrays.api_T5_h$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T5.Mask$a[].class);
        return o0;
    }
}
