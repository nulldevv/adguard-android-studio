package lowered.T5;

/** MergePaths.java (T5.i$a) */
public final class MergePaths$a {
    /** [LT5/i$a; */
    public static Object[] $VALUES;
    /** LT5/i$a; */
    public static Object ADD;
    /** LT5/i$a; */
    public static Object EXCLUDE_INTERSECTIONS;
    /** LT5/i$a; */
    public static Object INTERSECT;
    /** LT5/i$a; */
    public static Object MERGE;
    /** LT5/i$a; */
    public static Object SUBTRACT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.T5.MergePaths$a.$allocate();
        o1 = "MERGE";
        i2 = 0;
        o2 = null;
        ((api.T5.MergePaths$a) o0).$init(o1, i2);
        api.T5.MergePaths$a.MERGE = o0;
        o1 = api.T5.MergePaths$a.$allocate();
        o2 = "ADD";
        i3 = 1;
        ((api.T5.MergePaths$a) o1).$init(o2, i3);
        api.T5.MergePaths$a.ADD = o1;
        o2 = api.T5.MergePaths$a.$allocate();
        o3 = "SUBTRACT";
        i4 = 2;
        ((api.T5.MergePaths$a) o2).$init(o3, i4);
        api.T5.MergePaths$a.SUBTRACT = o2;
        o3 = api.T5.MergePaths$a.$allocate();
        o4 = "INTERSECT";
        i5 = 3;
        ((api.T5.MergePaths$a) o3).$init(o4, i5);
        api.T5.MergePaths$a.INTERSECT = o3;
        o4 = api.T5.MergePaths$a.$allocate();
        o5 = "EXCLUDE_INTERSECTIONS";
        i6 = 4;
        ((api.T5.MergePaths$a) o4).$init(o5, i6);
        api.T5.MergePaths$a.EXCLUDE_INTERSECTIONS = o4;
        o0 = new api.T5.MergePaths$a[] {(api.T5.MergePaths$a) o0, (api.T5.MergePaths$a) o1, (api.T5.MergePaths$a) o2, (api.T5.MergePaths$a) o3, (api.T5.MergePaths$a) o4};
        api.T5.MergePaths$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** forId(I)LT5/i$a; */
    public static Object forId(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    oA0 = api.T5.MergePaths$a.MERGE;
                    return oA0;
                case 6:
                    oA0 = api.T5.MergePaths$a.EXCLUDE_INTERSECTIONS;
                    return oA0;
                case 7:
                    oA0 = api.T5.MergePaths$a.INTERSECT;
                    return oA0;
                case 8:
                    oA0 = api.T5.MergePaths$a.SUBTRACT;
                    return oA0;
                case 9:
                    oA0 = api.T5.MergePaths$a.ADD;
                    return oA0;
                case 10:
                    oA0 = api.T5.MergePaths$a.MERGE;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)LT5/i$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T5.MergePaths$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T5.MergePaths$a.class);
        return arg1;
    }

    /** values()[LT5/i$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T5.MergePaths$a.$VALUES;
        o0 = ((api.arrays.api_T5_i$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T5.MergePaths$a[].class);
        return o0;
    }
}
