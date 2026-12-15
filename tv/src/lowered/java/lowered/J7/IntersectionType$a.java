package lowered.J7;

/** IntersectionType.kt (J7.w$a) */
public abstract class IntersectionType$a {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LJ7/w$a; */
    public static Object[] $VALUES;
    /** LJ7/w$a; */
    public static Object ACCEPT_NULL;
    /** LJ7/w$a; */
    public static Object NOT_NULL;
    /** LJ7/w$a; */
    public static Object START;
    /** LJ7/w$a; */
    public static Object UNKNOWN;

    /** combine(LI7/w0;)LJ7/w$a; */
    public abstract Object combine(Object arg1);

    /** $values()[LJ7/w$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.J7.IntersectionType$a.START;
        o1 = api.J7.IntersectionType$a.ACCEPT_NULL;
        o2 = api.J7.IntersectionType$a.UNKNOWN;
        o3 = api.J7.IntersectionType$a.NOT_NULL;
        o0 = new api.J7.IntersectionType$a[] {(api.J7.IntersectionType$a) o0, (api.J7.IntersectionType$a) o1, (api.J7.IntersectionType$a) o2, (api.J7.IntersectionType$a) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.J7.IntersectionType$a$c.$allocate();
        o1 = "START";
        i2 = 0;
        o2 = null;
        ((api.J7.IntersectionType$a$c) o0).$init(o1, i2);
        api.J7.IntersectionType$a.START = o0;
        o0 = api.J7.IntersectionType$a$a.$allocate();
        o1 = "ACCEPT_NULL";
        i2 = 1;
        ((api.J7.IntersectionType$a$a) o0).$init(o1, i2);
        api.J7.IntersectionType$a.ACCEPT_NULL = o0;
        o0 = api.J7.IntersectionType$a$d.$allocate();
        o1 = "UNKNOWN";
        i2 = 2;
        ((api.J7.IntersectionType$a$d) o0).$init(o1, i2);
        api.J7.IntersectionType$a.UNKNOWN = o0;
        o0 = api.J7.IntersectionType$a$b.$allocate();
        o1 = "NOT_NULL";
        i2 = 3;
        ((api.J7.IntersectionType$a$b) o0).$init(o1, i2);
        api.J7.IntersectionType$a.NOT_NULL = o0;
        o0 = api.J7.IntersectionType$a.$values();
        api.J7.IntersectionType$a.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.J7.IntersectionType$a.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.J7.IntersectionType$a) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LJ7/w$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.J7.IntersectionType$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.IntersectionType$a.class);
        return arg1;
    }

    /** values()[LJ7/w$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.J7.IntersectionType$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.J7.IntersectionType$a[].class);
        return o0;
    }

    /** getResultNullability(LI7/w0;)LJ7/w$a; */
    public static Object getResultNullability(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.I7.KotlinType$G) arg1).K0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.J7.IntersectionType$a.ACCEPT_NULL;
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.I7.SpecialTypes$p ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.SpecialTypes$p.class);
                    o0 = ((api.I7.SpecialTypes$p) o0).V0();
                    i0 = (o0 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.J7.IntersectionType$a.NOT_NULL;
                    block = 10; continue;
                case 5:
                    i0 = (arg1 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.J7.IntersectionType$a.UNKNOWN;
                    block = 10; continue;
                case 7:
                    o0 = api.J7.NewKotlinTypeChecker$o.a;
                    iA1 = ((api.J7.NewKotlinTypeChecker$o) o0).a(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.J7.IntersectionType$a.NOT_NULL;
                    block = 10; continue;
                case 9:
                    arg1 = api.J7.IntersectionType$a.UNKNOWN;
                case 10:
                    return arg1;
            }
        }
    }
}
