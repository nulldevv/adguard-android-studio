package lowered.P4;

/** ShapeStroke.java (P4.r$b) */
public final class ShapeStroke$b {
    /** [LP4/r$b; */
    public static Object[] $VALUES;
    /** LP4/r$b; */
    public static Object BUTT;
    /** LP4/r$b; */
    public static Object ROUND;
    /** LP4/r$b; */
    public static Object UNKNOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.P4.ShapeStroke$b.$allocate();
        o1 = "BUTT";
        i2 = 0;
        o2 = null;
        ((api.P4.ShapeStroke$b) o0).$init(o1, i2);
        api.P4.ShapeStroke$b.BUTT = o0;
        o1 = api.P4.ShapeStroke$b.$allocate();
        o2 = "ROUND";
        i3 = 1;
        ((api.P4.ShapeStroke$b) o1).$init(o2, i3);
        api.P4.ShapeStroke$b.ROUND = o1;
        o2 = api.P4.ShapeStroke$b.$allocate();
        o3 = "UNKNOWN";
        i4 = 2;
        ((api.P4.ShapeStroke$b) o2).$init(o3, i4);
        api.P4.ShapeStroke$b.UNKNOWN = o2;
        o0 = new api.P4.ShapeStroke$b[] {(api.P4.ShapeStroke$b) o0, (api.P4.ShapeStroke$b) o1, (api.P4.ShapeStroke$b) o2};
        api.P4.ShapeStroke$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LP4/r$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.P4.ShapeStroke$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.P4.ShapeStroke$b.class);
        return arg1;
    }

    /** values()[LP4/r$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.P4.ShapeStroke$b.$VALUES;
        o0 = ((api.arrays.api_P4_r$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.P4.ShapeStroke$b[].class);
        return o0;
    }

    /** toPaintCap()Landroid/graphics/Paint$Cap; */
    public static Object toPaintCap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P4.ShapeStroke$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.android.graphics.Paint$Cap.SQUARE;
                    return o0;
                case 3:
                    o0 = api.android.graphics.Paint$Cap.ROUND;
                    return o0;
                case 4:
                    o0 = api.android.graphics.Paint$Cap.BUTT;
                    return o0;
            }
        }
    }
}
