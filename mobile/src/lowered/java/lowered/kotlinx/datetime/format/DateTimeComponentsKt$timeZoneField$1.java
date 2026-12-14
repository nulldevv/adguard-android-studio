package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1 */
public final class DateTimeComponentsKt$timeZoneField$1 {
    /** Lkotlinx/datetime/format/DateTimeComponentsKt$timeZoneField$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1.$allocate();
        ((api.kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1) o0).$init();
        api.kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "getTimeZoneId()Ljava/lang/String;";
        i1 = 0;
        o1 = null;
        o2 = api.kotlinx.datetime.format.DateTimeComponentsContents.class;
        o3 = "timeZoneId";
        ((api.kotlin.jvm.internal.v) self).$init(o2, o3, o0, i1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeComponentsContents.class);
        arg1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) arg1).getTimeZoneId();
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeComponentsContents.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) arg1).setTimeZoneId(arg2);
        return;
    }
}
