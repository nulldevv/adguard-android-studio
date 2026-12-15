package lowered.O5;

/** CoreProps.java (O5.b$a) */
public final class CoreProps$a {
    /** [LO5/b$a; */
    public static Object[] $VALUES;
    /** LO5/b$a; */
    public static Object BULLET;
    /** LO5/b$a; */
    public static Object ORDERED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.O5.CoreProps$a.$allocate();
        o1 = "BULLET";
        i2 = 0;
        o2 = null;
        ((api.O5.CoreProps$a) o0).$init(o1, i2);
        api.O5.CoreProps$a.BULLET = o0;
        o1 = api.O5.CoreProps$a.$allocate();
        o2 = "ORDERED";
        i3 = 1;
        ((api.O5.CoreProps$a) o1).$init(o2, i3);
        api.O5.CoreProps$a.ORDERED = o1;
        o0 = new api.O5.CoreProps$a[] {(api.O5.CoreProps$a) o0, (api.O5.CoreProps$a) o1};
        api.O5.CoreProps$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LO5/b$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O5.CoreProps$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.O5.CoreProps$a.class);
        return arg1;
    }

    /** values()[LO5/b$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.O5.CoreProps$a.$VALUES;
        o0 = ((api.arrays.api_O5_b$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.O5.CoreProps$a[].class);
        return o0;
    }
}
