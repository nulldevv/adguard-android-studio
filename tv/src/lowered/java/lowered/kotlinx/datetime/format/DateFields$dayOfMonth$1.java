package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DateFields$dayOfMonth$1 */
public final class DateFields$dayOfMonth$1 {
    /** Lkotlinx/datetime/format/DateFields$dayOfMonth$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateFields$dayOfMonth$1.$allocate();
        ((api.kotlinx.datetime.format.DateFields$dayOfMonth$1) o0).$init();
        api.kotlinx.datetime.format.DateFields$dayOfMonth$1.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "getDayOfMonth()Ljava/lang/Integer;";
        i1 = 0;
        o1 = null;
        o2 = api.kotlinx.datetime.format.DateFieldContainer.class;
        o3 = "dayOfMonth";
        ((api.kotlin.jvm.internal.v) self).$init(o2, o3, o0, i1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateFieldContainer.class);
        arg1 = ((api.kotlinx.datetime.format.DateFieldContainer) arg1).getDayOfMonth();
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateFieldContainer.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
        ((api.kotlinx.datetime.format.DateFieldContainer) arg1).setDayOfMonth(arg2);
        return;
    }
}
