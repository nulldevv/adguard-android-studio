package lowered.T4;

/** JsonReader.java (T4.c$b) */
public final class JsonReader$b {
    /** [LT4/c$b; */
    public static Object[] $VALUES;
    /** LT4/c$b; */
    public static Object BEGIN_ARRAY;
    /** LT4/c$b; */
    public static Object BEGIN_OBJECT;
    /** LT4/c$b; */
    public static Object BOOLEAN;
    /** LT4/c$b; */
    public static Object END_ARRAY;
    /** LT4/c$b; */
    public static Object END_DOCUMENT;
    /** LT4/c$b; */
    public static Object END_OBJECT;
    /** LT4/c$b; */
    public static Object NAME;
    /** LT4/c$b; */
    public static Object NULL;
    /** LT4/c$b; */
    public static Object NUMBER;
    /** LT4/c$b; */
    public static Object STRING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = api.T4.JsonReader$b.$allocate();
        o1 = "BEGIN_ARRAY";
        i2 = 0;
        o2 = null;
        ((api.T4.JsonReader$b) o0).$init(o1, i2);
        api.T4.JsonReader$b.BEGIN_ARRAY = o0;
        o1 = api.T4.JsonReader$b.$allocate();
        o2 = "END_ARRAY";
        i3 = 1;
        ((api.T4.JsonReader$b) o1).$init(o2, i3);
        api.T4.JsonReader$b.END_ARRAY = o1;
        o2 = api.T4.JsonReader$b.$allocate();
        o3 = "BEGIN_OBJECT";
        i4 = 2;
        ((api.T4.JsonReader$b) o2).$init(o3, i4);
        api.T4.JsonReader$b.BEGIN_OBJECT = o2;
        o3 = api.T4.JsonReader$b.$allocate();
        o4 = "END_OBJECT";
        i5 = 3;
        ((api.T4.JsonReader$b) o3).$init(o4, i5);
        api.T4.JsonReader$b.END_OBJECT = o3;
        o4 = api.T4.JsonReader$b.$allocate();
        o5 = "NAME";
        i6 = 4;
        ((api.T4.JsonReader$b) o4).$init(o5, i6);
        api.T4.JsonReader$b.NAME = o4;
        o5 = api.T4.JsonReader$b.$allocate();
        o6 = "STRING";
        i7 = 5;
        ((api.T4.JsonReader$b) o5).$init(o6, i7);
        api.T4.JsonReader$b.STRING = o5;
        o6 = api.T4.JsonReader$b.$allocate();
        o7 = "NUMBER";
        i8 = 6;
        ((api.T4.JsonReader$b) o6).$init(o7, i8);
        api.T4.JsonReader$b.NUMBER = o6;
        o7 = api.T4.JsonReader$b.$allocate();
        o8 = "BOOLEAN";
        i9 = 7;
        ((api.T4.JsonReader$b) o7).$init(o8, i9);
        api.T4.JsonReader$b.BOOLEAN = o7;
        o8 = api.T4.JsonReader$b.$allocate();
        o9 = "NULL";
        i10 = 8;
        ((api.T4.JsonReader$b) o8).$init(o9, i10);
        api.T4.JsonReader$b.NULL = o8;
        o9 = api.T4.JsonReader$b.$allocate();
        o10 = "END_DOCUMENT";
        i11 = 9;
        ((api.T4.JsonReader$b) o9).$init(o10, i11);
        api.T4.JsonReader$b.END_DOCUMENT = o9;
        o0 = new api.T4.JsonReader$b[] {(api.T4.JsonReader$b) o0, (api.T4.JsonReader$b) o1, (api.T4.JsonReader$b) o2, (api.T4.JsonReader$b) o3, (api.T4.JsonReader$b) o4, (api.T4.JsonReader$b) o5, (api.T4.JsonReader$b) o6, (api.T4.JsonReader$b) o7, (api.T4.JsonReader$b) o8, (api.T4.JsonReader$b) o9};
        api.T4.JsonReader$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LT4/c$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T4.JsonReader$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T4.JsonReader$b.class);
        return arg1;
    }

    /** values()[LT4/c$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T4.JsonReader$b.$VALUES;
        o0 = ((api.arrays.api_T4_c$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T4.JsonReader$b[].class);
        return o0;
    }
}
