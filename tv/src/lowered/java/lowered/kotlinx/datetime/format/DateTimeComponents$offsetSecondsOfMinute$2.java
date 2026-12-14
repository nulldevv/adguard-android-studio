package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DateTimeComponents$offsetSecondsOfMinute$2 */
public final class DateTimeComponents$offsetSecondsOfMinute$2 {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        o4 = "getSecondsOfMinute()Ljava/lang/Integer;";
        i5 = 0;
        o5 = null;
        o2 = api.kotlinx.datetime.format.IncompleteUtcOffset.class;
        o3 = "secondsOfMinute";
        o0 = self;
        o1 = arg1;
        ((api.kotlin.jvm.internal.t) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.format.IncompleteUtcOffset.class);
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).getSecondsOfMinute();
        return o0;
    }

    /** set(Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.format.IncompleteUtcOffset.class);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).setSecondsOfMinute(arg1);
        return;
    }
}
