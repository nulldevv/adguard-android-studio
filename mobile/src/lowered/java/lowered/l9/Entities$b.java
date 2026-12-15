package lowered.l9;

/** Entities.java (l9.i$b) */
public final class Entities$b {
    /** [Ll9/i$b; */
    public static Object[] $VALUES;
    /** Ll9/i$b; */
    public static Object ascii;
    /** Ll9/i$b; */
    public static Object fallback;
    /** Ll9/i$b; */
    public static Object utf;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.l9.Entities$b.$allocate();
        o1 = "ascii";
        i2 = 0;
        o2 = null;
        ((api.l9.Entities$b) o0).$init(o1, i2);
        api.l9.Entities$b.ascii = o0;
        o1 = api.l9.Entities$b.$allocate();
        o2 = "utf";
        i3 = 1;
        ((api.l9.Entities$b) o1).$init(o2, i3);
        api.l9.Entities$b.utf = o1;
        o2 = api.l9.Entities$b.$allocate();
        o3 = "fallback";
        i4 = 2;
        ((api.l9.Entities$b) o2).$init(o3, i4);
        api.l9.Entities$b.fallback = o2;
        o0 = new api.l9.Entities$b[] {(api.l9.Entities$b) o0, (api.l9.Entities$b) o1, (api.l9.Entities$b) o2};
        api.l9.Entities$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** byName(Ljava/lang/String;)Ll9/i$b; */
    public static Object byName(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "US-ASCII";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.l9.Entities$b.ascii;
                    return arg1;
                case 2:
                    o0 = "UTF-";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.l9.Entities$b.utf;
                    return arg1;
                case 4:
                    arg1 = api.l9.Entities$b.fallback;
                    return arg1;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ll9/i$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Entities$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l9.Entities$b.class);
        return arg1;
    }

    /** values()[Ll9/i$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l9.Entities$b.$VALUES;
        o0 = ((api.arrays.api_l9_i$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l9.Entities$b[].class);
        return o0;
    }
}
