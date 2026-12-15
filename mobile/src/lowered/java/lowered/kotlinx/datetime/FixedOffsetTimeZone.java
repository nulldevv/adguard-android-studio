package lowered.kotlinx.datetime;

/** TimeZoneJvm.kt (kotlinx.datetime.FixedOffsetTimeZone) */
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
    public static void initialize(Object self, Object offset) throws Throwable {
        Object o0 = null;
        o0 = "offset";
        api.kotlin.jvm.internal.Intrinsics.g(offset, o0);
        o0 = ((api.kotlinx.datetime.UtcOffset) offset).getZoneOffset();
        ((api.kotlinx.datetime.FixedOffsetTimeZone) self).$init(offset, o0);
        return;
    }

    /** <init>(Lkotlinx/datetime/UtcOffset;Ljava/time/ZoneId;)V */
    public static void initialize$2(Object self, Object offset, Object zoneId) throws Throwable {
        Object o0 = null;
        o0 = "offset";
        api.kotlin.jvm.internal.Intrinsics.g(offset, o0);
        o0 = "zoneId";
        api.kotlin.jvm.internal.Intrinsics.g(zoneId, o0);
        ((api.kotlinx.datetime.TimeZone) self).$init(zoneId);
        ((api.kotlinx.datetime.FixedOffsetTimeZone) self).offset = offset;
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
