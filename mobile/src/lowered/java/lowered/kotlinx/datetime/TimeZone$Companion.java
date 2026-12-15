package lowered.kotlinx.datetime;

/** TimeZoneJvm.kt (kotlinx.datetime.TimeZone$Companion) */
public final class TimeZone$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.TimeZone$Companion) self).$init();
        return;
    }

    /** currentSystemDefault()Lkotlinx/datetime/TimeZone; */
    public static Object currentSystemDefault(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.time.ZoneId.systemDefault();
        o1 = "systemDefault(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = ((api.kotlinx.datetime.TimeZone$Companion) self).ofZone(o0);
        return o0;
    }

    /** getAvailableZoneIds()Ljava/util/Set; */
    public static Object getAvailableZoneIds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.time.ZoneId.getAvailableZoneIds();
        o1 = "getAvailableZoneIds(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** getUTC()Lkotlinx/datetime/FixedOffsetTimeZone; */
    public static Object getUTC(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.TimeZone.access$getUTC$cp();
        return o0;
    }

    /** of(Ljava/lang/String;)Lkotlinx/datetime/TimeZone; */
    public static Object of(Object self, Object zoneId) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zoneId";
                    api.kotlin.jvm.internal.Intrinsics.g(zoneId, o0);
                case 1:
                    try {
                        zoneId = api.java.time.ZoneId.of(zoneId);
                        o0 = "of(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(zoneId, o0);
                        zoneId = ((api.kotlinx.datetime.TimeZone$Companion) self).ofZone(zoneId);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return zoneId;
                case 3:
                    zoneId = caughtError;
                    i0 = (zoneId instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.kotlinx.datetime.IllegalTimeZoneException.$allocate();
                    ((api.kotlinx.datetime.IllegalTimeZoneException) o0).$init(zoneId);
                    throw (Throwable) o0;
                case 5:
                    throw (Throwable) zoneId;
            }
        }
    }

    /** ofZone$kotlinx_datetime(Ljava/time/ZoneId;)Lkotlinx/datetime/TimeZone; */
    public static Object ofZone(Object self, Object zoneId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zoneId";
                    api.kotlin.jvm.internal.Intrinsics.g(zoneId, o0);
                    i0 = (zoneId instanceof api.java.time.ZoneOffset ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.kotlinx.datetime.FixedOffsetTimeZone.$allocate();
                    o1 = api.kotlinx.datetime.UtcOffset.$allocate();
                    zoneId = bridge.Runtime.cast(zoneId, api.java.time.ZoneOffset.class);
                    ((api.kotlinx.datetime.UtcOffset) o1).$init(zoneId);
                    ((api.kotlinx.datetime.FixedOffsetTimeZone) o0).$init(o1);
                    block = 5; continue;
                case 2:
                    i0 = api.kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.access$isFixedOffset(zoneId);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.kotlinx.datetime.FixedOffsetTimeZone.$allocate();
                    o1 = api.kotlinx.datetime.UtcOffset.$allocate();
                    o2 = ((api.java.time.ZoneId) zoneId).normalized();
                    o3 = "null cannot be cast to non-null type java.time.ZoneOffset";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.java.time.ZoneOffset.class);
                    ((api.kotlinx.datetime.UtcOffset) o1).$init(o2);
                    ((api.kotlinx.datetime.FixedOffsetTimeZone) o0).$init(o1, zoneId);
                    block = 5; continue;
                case 4:
                    o0 = api.kotlinx.datetime.TimeZone.$allocate();
                    ((api.kotlinx.datetime.TimeZone) o0).$init(zoneId);
                case 5:
                    return o0;
            }
        }
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.TimeZoneSerializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
