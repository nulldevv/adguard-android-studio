package lowered.T5;

/** ShapeStroke.java (T5.r$c) */
public final class ShapeStroke$c {
    /** [LT5/r$c; */
    public static Object[] $VALUES;
    /** LT5/r$c; */
    public static Object BEVEL;
    /** LT5/r$c; */
    public static Object MITER;
    /** LT5/r$c; */
    public static Object ROUND;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.T5.ShapeStroke$c.$allocate();
        o1 = "MITER";
        i2 = 0;
        o2 = null;
        ((api.T5.ShapeStroke$c) o0).$init(o1, i2);
        api.T5.ShapeStroke$c.MITER = o0;
        o1 = api.T5.ShapeStroke$c.$allocate();
        o2 = "ROUND";
        i3 = 1;
        ((api.T5.ShapeStroke$c) o1).$init(o2, i3);
        api.T5.ShapeStroke$c.ROUND = o1;
        o2 = api.T5.ShapeStroke$c.$allocate();
        o3 = "BEVEL";
        i4 = 2;
        ((api.T5.ShapeStroke$c) o2).$init(o3, i4);
        api.T5.ShapeStroke$c.BEVEL = o2;
        o0 = new api.T5.ShapeStroke$c[] {(api.T5.ShapeStroke$c) o0, (api.T5.ShapeStroke$c) o1, (api.T5.ShapeStroke$c) o2};
        api.T5.ShapeStroke$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LT5/r$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T5.ShapeStroke$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T5.ShapeStroke$c.class);
        return arg1;
    }

    /** values()[LT5/r$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T5.ShapeStroke$c.$VALUES;
        o0 = ((api.arrays.api_T5_r$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T5.ShapeStroke$c[].class);
        return o0;
    }

    /** toPaintJoin()Landroid/graphics/Paint$Join; */
    public static Object toPaintJoin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T5.ShapeStroke$a.b;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    o0 = api.android.graphics.Paint$Join.ROUND;
                    return o0;
                case 5:
                    o0 = api.android.graphics.Paint$Join.MITER;
                    return o0;
                case 6:
                    o0 = api.android.graphics.Paint$Join.BEVEL;
                    return o0;
            }
        }
    }
}
