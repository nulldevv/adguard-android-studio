package lowered.i9;

/** Connection.java (i9.a$c) */
public final class Connection$c {
    /** [Li9/a$c; */
    public static Object[] $VALUES;
    /** Li9/a$c; */
    public static Object DELETE;
    /** Li9/a$c; */
    public static Object GET;
    /** Li9/a$c; */
    public static Object HEAD;
    /** Li9/a$c; */
    public static Object OPTIONS;
    /** Li9/a$c; */
    public static Object PATCH;
    /** Li9/a$c; */
    public static Object POST;
    /** Li9/a$c; */
    public static Object PUT;
    /** Li9/a$c; */
    public static Object TRACE;
    public boolean hasBody;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.i9.Connection$c.$allocate();
        o1 = "GET";
        i2 = 0;
        o2 = null;
        ((api.i9.Connection$c) o0).$init(o1, i2, i2);
        api.i9.Connection$c.GET = o0;
        o1 = api.i9.Connection$c.$allocate();
        o3 = "POST";
        i4 = 1;
        ((api.i9.Connection$c) o1).$init(o3, i4, i4);
        api.i9.Connection$c.POST = o1;
        o3 = api.i9.Connection$c.$allocate();
        o5 = "PUT";
        i6 = 2;
        ((api.i9.Connection$c) o3).$init(o5, i6, i4);
        api.i9.Connection$c.PUT = o3;
        o5 = api.i9.Connection$c.$allocate();
        o6 = "DELETE";
        i7 = 3;
        ((api.i9.Connection$c) o5).$init(o6, i7, i2);
        api.i9.Connection$c.DELETE = o5;
        o6 = api.i9.Connection$c.$allocate();
        o7 = "PATCH";
        i8 = 4;
        ((api.i9.Connection$c) o6).$init(o7, i8, i4);
        api.i9.Connection$c.PATCH = o6;
        o7 = api.i9.Connection$c.$allocate();
        o4 = "HEAD";
        i8 = 5;
        ((api.i9.Connection$c) o7).$init(o4, i8, i2);
        api.i9.Connection$c.HEAD = o7;
        o8 = api.i9.Connection$c.$allocate();
        o4 = "OPTIONS";
        i9 = 6;
        ((api.i9.Connection$c) o8).$init(o4, i9, i2);
        api.i9.Connection$c.OPTIONS = o8;
        o9 = api.i9.Connection$c.$allocate();
        o4 = "TRACE";
        i10 = 7;
        ((api.i9.Connection$c) o9).$init(o4, i10, i2);
        api.i9.Connection$c.TRACE = o9;
        o2 = o3;
        o3 = o5;
        o4 = o6;
        o5 = o7;
        o6 = o8;
        o7 = o9;
        o0 = new api.i9.Connection$c[] {(api.i9.Connection$c) o0, (api.i9.Connection$c) o1, (api.i9.Connection$c) o2, (api.i9.Connection$c) o3, (api.i9.Connection$c) o4, (api.i9.Connection$c) o5, (api.i9.Connection$c) o6, (api.i9.Connection$c) o7};
        api.i9.Connection$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.i9.Connection$c) self).hasBody = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)Li9/a$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.i9.Connection$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.i9.Connection$c.class);
        return arg1;
    }

    /** values()[Li9/a$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.i9.Connection$c.$VALUES;
        o0 = ((api.arrays.api_i9_a$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.i9.Connection$c[].class);
        return o0;
    }

    /** hasBody()Z */
    public static int hasBody(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.i9.Connection$c) self).hasBody;
        return i0;
    }
}
