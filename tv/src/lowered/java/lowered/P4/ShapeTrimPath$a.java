package lowered.P4;

/** ShapeTrimPath.java (P4.s$a) */
public final class ShapeTrimPath$a {
    /** [LP4/s$a; */
    public static Object[] $VALUES;
    /** LP4/s$a; */
    public static Object INDIVIDUALLY;
    /** LP4/s$a; */
    public static Object SIMULTANEOUSLY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.P4.ShapeTrimPath$a.$allocate();
        o1 = "SIMULTANEOUSLY";
        i2 = 0;
        o2 = null;
        ((api.P4.ShapeTrimPath$a) o0).$init(o1, i2);
        api.P4.ShapeTrimPath$a.SIMULTANEOUSLY = o0;
        o1 = api.P4.ShapeTrimPath$a.$allocate();
        o2 = "INDIVIDUALLY";
        i3 = 1;
        ((api.P4.ShapeTrimPath$a) o1).$init(o2, i3);
        api.P4.ShapeTrimPath$a.INDIVIDUALLY = o1;
        o0 = new api.P4.ShapeTrimPath$a[] {(api.P4.ShapeTrimPath$a) o0, (api.P4.ShapeTrimPath$a) o1};
        api.P4.ShapeTrimPath$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** forId(I)LP4/s$a; */
    public static Object forId(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    oA0 = api.P4.ShapeTrimPath$a.INDIVIDUALLY;
                    return oA0;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown trim path type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 4:
                    oA0 = api.P4.ShapeTrimPath$a.SIMULTANEOUSLY;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)LP4/s$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.P4.ShapeTrimPath$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.P4.ShapeTrimPath$a.class);
        return arg1;
    }

    /** values()[LP4/s$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.P4.ShapeTrimPath$a.$VALUES;
        o0 = ((api.arrays.api_P4_s$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.P4.ShapeTrimPath$a[].class);
        return o0;
    }
}
