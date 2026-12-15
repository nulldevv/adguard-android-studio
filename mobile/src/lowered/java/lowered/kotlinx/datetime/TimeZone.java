package lowered.kotlinx.datetime;

/** TimeZoneJvm.kt (kotlinx.datetime.TimeZone) */
public final class TimeZone {
    /** Lkotlinx/datetime/TimeZone$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/FixedOffsetTimeZone; */
    public static Object UTC;
    /** Ljava/time/ZoneId; */
    public Object zoneId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.TimeZone$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.TimeZone$Companion) o0).$init(o1);
        api.kotlinx.datetime.TimeZone.Companion = o0;
        o0 = api.kotlinx.datetime.UtcOffset.$allocate();
        o1 = api.java.time.ZoneOffset.UTC;
        o2 = "UTC";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.kotlinx.datetime.UtcOffset) o0).$init(o1);
        o0 = api.kotlinx.datetime.UtcOffsetKt.asTimeZone(o0);
        api.kotlinx.datetime.TimeZone.UTC = o0;
        return;
    }

    /** <init>(Ljava/time/ZoneId;)V */
    public static void initialize(Object self, Object zoneId) throws Throwable {
        Object o0 = null;
        o0 = "zoneId";
        api.kotlin.jvm.internal.Intrinsics.g(zoneId, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.TimeZone) self).zoneId = zoneId;
        return;
    }

    /** access$getUTC$cp()Lkotlinx/datetime/FixedOffsetTimeZone; */
    public static Object access$getUTC$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.TimeZone.UTC;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == other) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.kotlinx.datetime.TimeZone ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.TimeZone) self).zoneId;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.TimeZone.class);
                    other = ((api.kotlinx.datetime.TimeZone) other).zoneId;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.TimeZone) self).zoneId;
        o0 = ((api.java.time.ZoneId) o0).getId();
        o1 = "getId(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** getZoneId$kotlinx_datetime()Ljava/time/ZoneId; */
    public static Object getZoneId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.TimeZone) self).zoneId;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.TimeZone) self).zoneId;
        i0 = ((api.java.time.ZoneId) o0).$hashCode();
        return i0;
    }

    /** toInstant(Lkotlinx/datetime/LocalDateTime;)Lkotlinx/datetime/Instant; */
    public static Object toInstant(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.kotlinx.datetime.TimeZoneKt.toInstant(arg1, self);
        return arg1;
    }

    /** toLocalDateTime(Lkotlinx/datetime/Instant;)Lkotlinx/datetime/LocalDateTime; */
    public static Object toLocalDateTime(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.kotlinx.datetime.TimeZoneKt.toLocalDateTime(arg1, self);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.TimeZone) self).zoneId;
        o0 = ((api.java.time.ZoneId) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }
}
