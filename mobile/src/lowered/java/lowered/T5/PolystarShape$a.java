package lowered.T5;

/** PolystarShape.java (T5.j$a) */
public final class PolystarShape$a {
    /** [LT5/j$a; */
    public static Object[] $VALUES;
    /** LT5/j$a; */
    public static Object POLYGON;
    /** LT5/j$a; */
    public static Object STAR;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.T5.PolystarShape$a.$allocate();
        o1 = "STAR";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.T5.PolystarShape$a) o0).$init(o1, i2, i3);
        api.T5.PolystarShape$a.STAR = o0;
        o1 = api.T5.PolystarShape$a.$allocate();
        o2 = "POLYGON";
        i4 = 2;
        ((api.T5.PolystarShape$a) o1).$init(o2, i3, i4);
        api.T5.PolystarShape$a.POLYGON = o1;
        o0 = new api.T5.PolystarShape$a[] {(api.T5.PolystarShape$a) o0, (api.T5.PolystarShape$a) o1};
        api.T5.PolystarShape$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.T5.PolystarShape$a) self).value = arg3;
        return;
    }

    /** forValue(I)LT5/j$a; */
    public static Object forValue(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T5.PolystarShape$a.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.T5.PolystarShape$a) o3).value;
                    if (i4 != arg1) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)LT5/j$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T5.PolystarShape$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T5.PolystarShape$a.class);
        return arg1;
    }

    /** values()[LT5/j$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T5.PolystarShape$a.$VALUES;
        o0 = ((api.arrays.api_T5_j$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T5.PolystarShape$a[].class);
        return o0;
    }
}
