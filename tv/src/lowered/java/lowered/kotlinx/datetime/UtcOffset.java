package lowered.kotlinx.datetime;

/** UtcOffsetJvm.kt (kotlinx.datetime.UtcOffset) */
public final class UtcOffset {
    /** Lkotlinx/datetime/UtcOffset$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/UtcOffset; */
    public static Object ZERO;
    /** Ljava/time/ZoneOffset; */
    public Object zoneOffset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.UtcOffset$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.UtcOffset$Companion) o0).$init(o1);
        api.kotlinx.datetime.UtcOffset.Companion = o0;
        o0 = api.kotlinx.datetime.UtcOffset.$allocate();
        o1 = api.java.time.ZoneOffset.UTC;
        o2 = "UTC";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.UtcOffset) o0).$init(o1);
        api.kotlinx.datetime.UtcOffset.ZERO = o0;
        return;
    }

    /** <init>(Ljava/time/ZoneOffset;)V */
    public static void initialize(Object self, Object zoneOffset) throws Throwable {
        Object o0 = null;
        o0 = "zoneOffset";
        api.kotlin.jvm.internal.Intrinsics.f(zoneOffset, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.UtcOffset) self).zoneOffset = zoneOffset;
        return;
    }

    /** access$getZERO$cp()Lkotlinx/datetime/UtcOffset; */
    public static Object access$getZERO$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffset.ZERO;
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
                    i0 = (other instanceof api.kotlinx.datetime.UtcOffset ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.UtcOffset) self).zoneOffset;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.UtcOffset.class);
                    other = ((api.kotlinx.datetime.UtcOffset) other).zoneOffset;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getTotalSeconds()I */
    public static int getTotalSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.UtcOffset) self).zoneOffset;
        i0 = ((api.java.time.ZoneOffset) o0).getTotalSeconds();
        return i0;
    }

    /** getZoneOffset$kotlinx_datetime()Ljava/time/ZoneOffset; */
    public static Object getZoneOffset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.UtcOffset) self).zoneOffset;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.UtcOffset) self).zoneOffset;
        i0 = ((api.java.time.ZoneOffset) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.UtcOffset) self).zoneOffset;
        o0 = ((api.java.time.ZoneOffset) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
