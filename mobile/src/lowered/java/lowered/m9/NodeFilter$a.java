package lowered.m9;

/** NodeFilter.java (m9.e$a) */
public final class NodeFilter$a {
    /** [Lm9/e$a; */
    public static Object[] $VALUES;
    /** Lm9/e$a; */
    public static Object CONTINUE;
    /** Lm9/e$a; */
    public static Object REMOVE;
    /** Lm9/e$a; */
    public static Object SKIP_CHILDREN;
    /** Lm9/e$a; */
    public static Object SKIP_ENTIRELY;
    /** Lm9/e$a; */
    public static Object STOP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.m9.NodeFilter$a.$allocate();
        o1 = "CONTINUE";
        i2 = 0;
        o2 = null;
        ((api.m9.NodeFilter$a) o0).$init(o1, i2);
        api.m9.NodeFilter$a.CONTINUE = o0;
        o1 = api.m9.NodeFilter$a.$allocate();
        o2 = "SKIP_CHILDREN";
        i3 = 1;
        ((api.m9.NodeFilter$a) o1).$init(o2, i3);
        api.m9.NodeFilter$a.SKIP_CHILDREN = o1;
        o2 = api.m9.NodeFilter$a.$allocate();
        o3 = "SKIP_ENTIRELY";
        i4 = 2;
        ((api.m9.NodeFilter$a) o2).$init(o3, i4);
        api.m9.NodeFilter$a.SKIP_ENTIRELY = o2;
        o3 = api.m9.NodeFilter$a.$allocate();
        o4 = "REMOVE";
        i5 = 3;
        ((api.m9.NodeFilter$a) o3).$init(o4, i5);
        api.m9.NodeFilter$a.REMOVE = o3;
        o4 = api.m9.NodeFilter$a.$allocate();
        o5 = "STOP";
        i6 = 4;
        ((api.m9.NodeFilter$a) o4).$init(o5, i6);
        api.m9.NodeFilter$a.STOP = o4;
        o0 = new api.m9.NodeFilter$a[] {(api.m9.NodeFilter$a) o0, (api.m9.NodeFilter$a) o1, (api.m9.NodeFilter$a) o2, (api.m9.NodeFilter$a) o3, (api.m9.NodeFilter$a) o4};
        api.m9.NodeFilter$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lm9/e$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m9.NodeFilter$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m9.NodeFilter$a.class);
        return arg1;
    }

    /** values()[Lm9/e$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.m9.NodeFilter$a.$VALUES;
        o0 = ((api.arrays.api_m9_e$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.m9.NodeFilter$a[].class);
        return o0;
    }
}
