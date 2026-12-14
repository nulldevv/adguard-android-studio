package lowered.S6;

/** S6.e */
public final class e {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LS6/e; */
    public static Object[] $VALUES;
    /** LS6/e; */
    public static Object CONSTRUCTOR_PARAMETER;
    /** LS6/e; */
    public static Object FIELD;
    /** LS6/e; */
    public static Object FILE;
    /** LS6/e; */
    public static Object PROPERTY;
    /** LS6/e; */
    public static Object PROPERTY_DELEGATE_FIELD;
    /** LS6/e; */
    public static Object PROPERTY_GETTER;
    /** LS6/e; */
    public static Object PROPERTY_SETTER;
    /** LS6/e; */
    public static Object RECEIVER;
    /** LS6/e; */
    public static Object SETTER_PARAMETER;
    public String renderName;

    /** $values()[LS6/e; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = api.S6.e.FIELD;
        o1 = api.S6.e.FILE;
        o2 = api.S6.e.PROPERTY;
        o3 = api.S6.e.PROPERTY_GETTER;
        o4 = api.S6.e.PROPERTY_SETTER;
        o5 = api.S6.e.RECEIVER;
        o6 = api.S6.e.CONSTRUCTOR_PARAMETER;
        o7 = api.S6.e.SETTER_PARAMETER;
        o8 = api.S6.e.PROPERTY_DELEGATE_FIELD;
        o0 = new api.S6.e[] {(api.S6.e) o0, (api.S6.e) o1, (api.S6.e) o2, (api.S6.e) o3, (api.S6.e) o4, (api.S6.e) o5, (api.S6.e) o6, (api.S6.e) o7, (api.S6.e) o8};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o6 = api.S6.e.$allocate();
        i4 = 1;
        i5 = 0;
        o5 = null;
        o1 = "FIELD";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.S6.e) o0).$init(o1, i2, o3, i4, o5);
        api.S6.e.FIELD = o6;
        o0 = api.S6.e.$allocate();
        i11 = 1;
        i12 = 0;
        o12 = null;
        o8 = "FILE";
        i9 = 1;
        i10 = 0;
        o10 = null;
        o7 = o0;
        ((api.S6.e) o7).$init(o8, i9, o10, i11, o12);
        api.S6.e.FILE = o0;
        o0 = api.S6.e.$allocate();
        i5 = 1;
        i6 = 0;
        o6 = null;
        o2 = "PROPERTY";
        i3 = 2;
        i4 = 0;
        o4 = null;
        o1 = o0;
        ((api.S6.e) o1).$init(o2, i3, o4, i5, o6);
        api.S6.e.PROPERTY = o0;
        o0 = api.S6.e.$allocate();
        i1 = 3;
        o2 = "get";
        o3 = "PROPERTY_GETTER";
        ((api.S6.e) o0).$init(o3, i1, o2);
        api.S6.e.PROPERTY_GETTER = o0;
        o0 = api.S6.e.$allocate();
        i1 = 4;
        o2 = "set";
        o3 = "PROPERTY_SETTER";
        ((api.S6.e) o0).$init(o3, i1, o2);
        api.S6.e.PROPERTY_SETTER = o0;
        o0 = api.S6.e.$allocate();
        i8 = 1;
        i9 = 0;
        o9 = null;
        o5 = "RECEIVER";
        i6 = 5;
        i7 = 0;
        o7 = null;
        o4 = o0;
        ((api.S6.e) o4).$init(o5, i6, o7, i8, o9);
        api.S6.e.RECEIVER = o0;
        o0 = api.S6.e.$allocate();
        i1 = 6;
        o2 = "param";
        o3 = "CONSTRUCTOR_PARAMETER";
        ((api.S6.e) o0).$init(o3, i1, o2);
        api.S6.e.CONSTRUCTOR_PARAMETER = o0;
        o0 = api.S6.e.$allocate();
        i1 = 7;
        o2 = "setparam";
        o3 = "SETTER_PARAMETER";
        ((api.S6.e) o0).$init(o3, i1, o2);
        api.S6.e.SETTER_PARAMETER = o0;
        o0 = api.S6.e.$allocate();
        i1 = 8;
        o2 = "delegate";
        o3 = "PROPERTY_DELEGATE_FIELD";
        ((api.S6.e) o0).$init(o3, i1, o2);
        api.S6.e.PROPERTY_DELEGATE_FIELD = o0;
        o0 = api.S6.e.$values();
        api.S6.e.$VALUES = o0;
        o0 = api.u6.b.a(o0);
        api.S6.e.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Enum) self).$init(arg1, arg2);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Enum) self).name();
                    arg3 = api.Q7.a.f(arg1);
                case 2:
                    ((api.S6.e) self).renderName = arg3;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    ((api.S6.e) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)LS6/e; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.S6.e.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.S6.e.class);
        return arg1;
    }

    /** values()[LS6/e; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.S6.e.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.S6.e[].class);
        return o0;
    }

    /** getRenderName()Ljava/lang/String; */
    public static Object getRenderName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S6.e) self).renderName;
        return o0;
    }
}
