package lowered.androidx.work;

/** Constraints.kt (androidx.work.Constraints) */
public final class Constraints {
    /** Landroidx/work/Constraints$Companion; */
    public static Object Companion;
    /** Landroidx/work/Constraints; */
    public static Object NONE;
    public long contentTriggerMaxDelayMillis;
    public long contentTriggerUpdateDelayMillis;
    /** Ljava/util/Set; */
    public Object contentUriTriggers;
    /** Landroidx/work/NetworkType; */
    public Object requiredNetworkType;
    public boolean requiresBatteryNotLow;
    public boolean requiresCharging;
    public boolean requiresDeviceIdle;
    public boolean requiresStorageNotLow;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.androidx.work.Constraints$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.Constraints$Companion) o0).$init(o1);
        api.androidx.work.Constraints.Companion = o0;
        o0 = api.androidx.work.Constraints.$allocate();
        i7 = 15;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o2 = o0;
        ((api.androidx.work.Constraints) o2).$init(o3, i4, i5, i6, i7, o8);
        api.androidx.work.Constraints.NONE = o0;
        return;
    }

    /** <init>(Landroidx/work/Constraints;)V */
    public static void initialize(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        ((api.java.lang.Object) self).$init();
        i0 = ((api.androidx.work.Constraints) other).requiresCharging;
        ((api.androidx.work.Constraints) self).requiresCharging = i0;
        i0 = ((api.androidx.work.Constraints) other).requiresDeviceIdle;
        ((api.androidx.work.Constraints) self).requiresDeviceIdle = i0;
        o0 = ((api.androidx.work.Constraints) other).requiredNetworkType;
        ((api.androidx.work.Constraints) self).requiredNetworkType = o0;
        i0 = ((api.androidx.work.Constraints) other).requiresBatteryNotLow;
        ((api.androidx.work.Constraints) self).requiresBatteryNotLow = i0;
        i0 = ((api.androidx.work.Constraints) other).requiresStorageNotLow;
        ((api.androidx.work.Constraints) self).requiresStorageNotLow = i0;
        o0 = ((api.androidx.work.Constraints) other).contentUriTriggers;
        ((api.androidx.work.Constraints) self).contentUriTriggers = o0;
        l0 = ((api.androidx.work.Constraints) other).contentTriggerUpdateDelayMillis;
        ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis = l0;
        l0 = ((api.androidx.work.Constraints) other).contentTriggerMaxDelayMillis;
        ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis = l0;
        return;
    }

    /** <init>(Landroidx/work/NetworkType;ZZZ)V */
    public static void initialize$2(Object self, Object requiredNetworkType, int requiresCharging, int requiresBatteryNotLow, int requiresStorageNotLow) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "requiredNetworkType";
        api.kotlin.jvm.internal.Intrinsics.f(requiredNetworkType, o0);
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = requiredNetworkType;
        i3 = requiresCharging;
        i5 = requiresBatteryNotLow;
        i6 = requiresStorageNotLow;
        ((api.androidx.work.Constraints) o1).$init(o2, i3, i4, i5, i6);
        return;
    }

    /** <init>(Landroidx/work/NetworkType;ZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.NetworkType.NOT_REQUIRED;
                case 2:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = i0;
                case 8:
                    ((api.androidx.work.Constraints) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** <init>(Landroidx/work/NetworkType;ZZZZ)V */
    public static void initialize$4(Object self, Object requiredNetworkType, int requiresCharging, int requiresDeviceIdle, int requiresBatteryNotLow, int requiresStorageNotLow) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o11 = null, o13 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l7 = 0L, l9 = 0L;
        o0 = "requiredNetworkType";
        o2 = requiredNetworkType;
        api.kotlin.jvm.internal.Intrinsics.f(requiredNetworkType, o0);
        i12 = 192;
        i13 = 0;
        o13 = null;
        l7 = -1L;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        o1 = self;
        i3 = requiresCharging;
        i4 = requiresDeviceIdle;
        i5 = requiresBatteryNotLow;
        i6 = requiresStorageNotLow;
        ((api.androidx.work.Constraints) o1).$init(o2, i3, i4, i5, i6, l7, l9, o11, i12, o13);
        return;
    }

    /** <init>(Landroidx/work/NetworkType;ZZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$5(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 1;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.NetworkType.NOT_REQUIRED;
                case 2:
                    iA7 = arg6 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    iA7 = i0;
                    block = 5; continue;
                case 4:
                    iA7 = arg2;
                case 5:
                    arg2 = arg6 & 4;
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i1 = i0;
                    block = 8; continue;
                case 7:
                    i1 = arg3;
                case 8:
                    arg2 = arg6 & 8;
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    i2 = i0;
                    block = 11; continue;
                case 10:
                    i2 = arg4;
                case 11:
                    arg2 = arg6 & 16;
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = arg5;
                case 14:
                    oA2 = self;
                    oA3 = arg1;
                    arg4 = iA7;
                    arg5 = i1;
                    arg6 = i2;
                    iA7 = i0;
                    ((api.androidx.work.Constraints) oA2).$init(oA3, arg4, arg5, arg6, iA7);
                    return;
            }
        }
    }

    /** <init>(Landroidx/work/NetworkType;ZZZZJJLjava/util/Set;)V */
    public static void initialize$6(Object self, Object requiredNetworkType, int requiresCharging, int requiresDeviceIdle, int requiresBatteryNotLow, int requiresStorageNotLow, long contentTriggerUpdateDelayMillis, long contentTriggerMaxDelayMillis, Object contentUriTriggers) throws Throwable {
        Object o0 = null;
        o0 = "requiredNetworkType";
        api.kotlin.jvm.internal.Intrinsics.f(requiredNetworkType, o0);
        o0 = "contentUriTriggers";
        api.kotlin.jvm.internal.Intrinsics.f(contentUriTriggers, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.Constraints) self).requiredNetworkType = requiredNetworkType;
        ((api.androidx.work.Constraints) self).requiresCharging = requiresCharging;
        ((api.androidx.work.Constraints) self).requiresDeviceIdle = requiresDeviceIdle;
        ((api.androidx.work.Constraints) self).requiresBatteryNotLow = requiresBatteryNotLow;
        ((api.androidx.work.Constraints) self).requiresStorageNotLow = requiresStorageNotLow;
        ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis = contentTriggerUpdateDelayMillis;
        ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis = contentTriggerMaxDelayMillis;
        ((api.androidx.work.Constraints) self).contentUriTriggers = contentUriTriggers;
        return;
    }

    /** <init>(Landroidx/work/NetworkType;ZZZZJJLjava/util/Set;ILkotlin/jvm/internal/h;)V */
    public static void initialize$7(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, long arg6, long arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null, oA11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA6 = 0;
        long l7 = 0L, l9 = 0L, lA7 = 0L, lA9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.work.NetworkType.NOT_REQUIRED;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i2 = i0 & 2;
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = i3;
                    block = 6; continue;
                case 5:
                    i2 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i3;
                    block = 9; continue;
                case 8:
                    i4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    i5 = i3;
                    block = 12; continue;
                case 11:
                    i5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i3 = arg5;
                case 15:
                    i6 = i0 & 32;
                    l7 = -1L;
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    l9 = l7;
                    block = 18; continue;
                case 17:
                    l9 = arg6;
                case 18:
                    i6 = i0 & 64;
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    l7 = arg7;
                case 21:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.n6.V.d();
                    block = 24; continue;
                case 23:
                    o0 = arg8;
                case 24:
                    arg1 = self;
                    oA2 = o1;
                    arg3 = i2;
                    arg4 = i4;
                    arg5 = i5;
                    iA6 = i3;
                    lA7 = l9;
                    lA9 = l7;
                    oA11 = o0;
                    ((api.androidx.work.Constraints) arg1).$init(oA2, arg3, arg4, arg5, iA6, lA7, lA9, oA11);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != other) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (other == null) { block = 20; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) other).$getClass();
                    o2 = api.androidx.work.Constraints.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    other = bridge.Runtime.cast(other, api.androidx.work.Constraints.class);
                    i1 = ((api.androidx.work.Constraints) self).requiresCharging;
                    i2 = ((api.androidx.work.Constraints) other).requiresCharging;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i1 = ((api.androidx.work.Constraints) self).requiresDeviceIdle;
                    i2 = ((api.androidx.work.Constraints) other).requiresDeviceIdle;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    i1 = ((api.androidx.work.Constraints) self).requiresBatteryNotLow;
                    i2 = ((api.androidx.work.Constraints) other).requiresBatteryNotLow;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    i1 = ((api.androidx.work.Constraints) self).requiresStorageNotLow;
                    i2 = ((api.androidx.work.Constraints) other).requiresStorageNotLow;
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    return i0;
                case 13:
                    l1 = ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis;
                    l3 = ((api.androidx.work.Constraints) other).contentTriggerUpdateDelayMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    return i0;
                case 15:
                    l1 = ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis;
                    l3 = ((api.androidx.work.Constraints) other).contentTriggerMaxDelayMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    return i0;
                case 17:
                    o1 = ((api.androidx.work.Constraints) self).requiredNetworkType;
                    o2 = ((api.androidx.work.Constraints) other).requiredNetworkType;
                    if (o1 == o2) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o0 = ((api.androidx.work.Constraints) self).contentUriTriggers;
                    other = ((api.androidx.work.Constraints) other).contentUriTriggers;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                case 20:
                    return i0;
            }
        }
    }

    /** getContentTriggerMaxDelayMillis()J */
    public static long getContentTriggerMaxDelayMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis;
        return l0;
    }

    /** getContentTriggerUpdateDelayMillis()J */
    public static long getContentTriggerUpdateDelayMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis;
        return l0;
    }

    /** getContentUriTriggers()Ljava/util/Set; */
    public static Object getContentUriTriggers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Constraints) self).contentUriTriggers;
        return o0;
    }

    /** getRequiredNetworkType()Landroidx/work/NetworkType; */
    public static Object getRequiredNetworkType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Constraints) self).requiredNetworkType;
        return o0;
    }

    /** hasContentUriTriggers()Z */
    public static int hasContentUriTriggers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.Constraints) self).contentUriTriggers;
        i0 = ((api.java.util.Collection) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        o0 = ((api.androidx.work.Constraints) self).requiredNetworkType;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.androidx.work.Constraints) self).requiresCharging;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.Constraints) self).requiresDeviceIdle;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.Constraints) self).requiresBatteryNotLow;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.Constraints) self).requiresStorageNotLow;
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis;
        i3 = 32;
        l4 = l1 >>> i3;
        l1 = l1 ^ l4;
        i1 = (int) l1;
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis;
        l3 = l1 >>> i3;
        l1 = l1 ^ l3;
        i1 = (int) l1;
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.Constraints) self).contentUriTriggers;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** requiresBatteryNotLow()Z */
    public static int requiresBatteryNotLow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Constraints) self).requiresBatteryNotLow;
        return i0;
    }

    /** requiresCharging()Z */
    public static int requiresCharging(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Constraints) self).requiresCharging;
        return i0;
    }

    /** requiresDeviceIdle()Z */
    public static int requiresDeviceIdle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Constraints) self).requiresDeviceIdle;
        return i0;
    }

    /** requiresStorageNotLow()Z */
    public static int requiresStorageNotLow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Constraints) self).requiresStorageNotLow;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Constraints{requiredNetworkType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.Constraints) self).requiredNetworkType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", requiresCharging=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.Constraints) self).requiresCharging;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", requiresDeviceIdle=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.Constraints) self).requiresDeviceIdle;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", requiresBatteryNotLow=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.Constraints) self).requiresBatteryNotLow;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", requiresStorageNotLow=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.Constraints) self).requiresStorageNotLow;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", contentTriggerUpdateDelayMillis=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.Constraints) self).contentTriggerUpdateDelayMillis;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", contentTriggerMaxDelayMillis=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.Constraints) self).contentTriggerMaxDelayMillis;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", contentUriTriggers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.Constraints) self).contentUriTriggers;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", }";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
