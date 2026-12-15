package lowered.l9;

/** Document.java (l9.f$a$a) */
public final class Document$a$a {
    /** [Ll9/f$a$a; */
    public static Object[] $VALUES;
    /** Ll9/f$a$a; */
    public static Object html;
    /** Ll9/f$a$a; */
    public static Object xml;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.l9.Document$a$a.$allocate();
        o1 = "html";
        i2 = 0;
        o2 = null;
        ((api.l9.Document$a$a) o0).$init(o1, i2);
        api.l9.Document$a$a.html = o0;
        o1 = api.l9.Document$a$a.$allocate();
        o2 = "xml";
        i3 = 1;
        ((api.l9.Document$a$a) o1).$init(o2, i3);
        api.l9.Document$a$a.xml = o1;
        o0 = new api.l9.Document$a$a[] {(api.l9.Document$a$a) o0, (api.l9.Document$a$a) o1};
        api.l9.Document$a$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Ll9/f$a$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Document$a$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l9.Document$a$a.class);
        return arg1;
    }

    /** values()[Ll9/f$a$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l9.Document$a$a.$VALUES;
        o0 = ((api.arrays.api_l9_f$a$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l9.Document$a$a[].class);
        return o0;
    }
}
