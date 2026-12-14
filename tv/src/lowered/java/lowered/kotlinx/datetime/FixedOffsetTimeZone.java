package lowered.kotlinx.datetime;

/** kotlinx.datetime.FixedOffsetTimeZone */
public final class FixedOffsetTimeZone {
    /** Lkotlinx/datetime/FixedOffsetTimeZone$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/UtcOffset; */
    public Object offset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.FixedOffsetTimeZone$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.FixedOffsetTimeZone$Companion) o0).$init(o1);
        api.kotlinx.datetime.FixedOffsetTimeZone.Companion = o0;
        return;
    }

    /** <init>(Lkotlinx/datetime/UtcOffset;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "offset";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlinx.datetime.UtcOffset) arg1).getZoneOffset$kotlinx_datetime();
        ((api.kotlinx.datetime.FixedOffsetTimeZone) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lkotlinx/datetime/UtcOffset;Ljava/time/ZoneId;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "offset";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "zoneId";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.kotlinx.datetime.TimeZone) self).$init(arg2);
        ((api.kotlinx.datetime.FixedOffsetTimeZone) self).offset = arg1;
        return;
    }

    /** getTotalSeconds$annotations()V */
    public static void getTotalSeconds$annotations() throws Throwable {
        return;
    }

    /** getOffset()Lkotlinx/datetime/UtcOffset; */
    public static Object getOffset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.FixedOffsetTimeZone) self).offset;
        return o0;
    }

    /** getTotalSeconds()I */
    public static int getTotalSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.FixedOffsetTimeZone) self).offset;
        i0 = ((api.kotlinx.datetime.UtcOffset) o0).getTotalSeconds();
        return i0;
    }
}
