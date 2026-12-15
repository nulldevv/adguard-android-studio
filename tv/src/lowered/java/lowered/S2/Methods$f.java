package lowered.S2;

/** Methods.kt (S2.f) */
public final class Methods$f {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LS2/f; */
    public static Object[] $VALUES;
    /** LS2/f; */
    public static Object Canceled;
    /** LS2/f; */
    public static Object Done;
    /** LS2/f; */
    public static Object InProgress;
    /** LS2/f$a; */
    public Object cause;

    /** $values()[LS2/f; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.S2.Methods$f.InProgress;
        o1 = api.S2.Methods$f.Done;
        o2 = api.S2.Methods$f.Canceled;
        o0 = new api.S2.Methods$f[] {(api.S2.Methods$f) o0, (api.S2.Methods$f) o1, (api.S2.Methods$f) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o6 = api.S2.Methods$f.$allocate();
        i4 = 1;
        i5 = 0;
        o5 = null;
        o1 = "InProgress";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.S2.Methods$f) o0).$init(o1, i2, o3, i4, o5);
        api.S2.Methods$f.InProgress = o6;
        o0 = api.S2.Methods$f.$allocate();
        i11 = 1;
        i12 = 0;
        o12 = null;
        o8 = "Done";
        i9 = 1;
        i10 = 0;
        o10 = null;
        o7 = o0;
        ((api.S2.Methods$f) o7).$init(o8, i9, o10, i11, o12);
        api.S2.Methods$f.Done = o0;
        o0 = api.S2.Methods$f.$allocate();
        i5 = 1;
        i6 = 0;
        o6 = null;
        o2 = "Canceled";
        i3 = 2;
        i4 = 0;
        o4 = null;
        o1 = o0;
        ((api.S2.Methods$f) o1).$init(o2, i3, o4, i5, o6);
        api.S2.Methods$f.Canceled = o0;
        o0 = api.S2.Methods$f.$values();
        api.S2.Methods$f.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.S2.Methods$f.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILS2/f$a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.S2.Methods$f) self).cause = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;ILS2/f$a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.S2.Methods$a.NoCause;
                case 2:
                    ((api.S2.Methods$f) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.S2.Methods$f.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LS2/f; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.S2.Methods$f.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.S2.Methods$f.class);
        return arg1;
    }

    /** values()[LS2/f; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.S2.Methods$f.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.S2.Methods$f[].class);
        return o0;
    }

    /** getCause()LS2/f$a; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.Methods$f) self).cause;
        return o0;
    }

    /** setCause(LS2/f$a;)V */
    public static void setCause(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.S2.Methods$f) self).cause = arg1;
        return;
    }

    /** with(LS2/f$a;)LS2/f; */
    public static Object with(Object self, Object cause) throws Throwable {
        Object o0 = null;
        o0 = "cause";
        api.kotlin.jvm.internal.Intrinsics.f(cause, o0);
        ((api.S2.Methods$f) self).cause = cause;
        return self;
    }
}
