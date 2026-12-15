package lowered.io.sentry.android.replay;

/** ReplayCache.kt (io.sentry.android.replay.c) */
public final class c {
    /** Lio/sentry/android/replay/s; */
    public Object recorderConfig;
    /** Lio/sentry/android/replay/h; */
    public Object cache;
    /** Ljava/util/Date; */
    public Object timestamp;
    public int d;
    public long duration;
    /** Lio/sentry/r2$b; */
    public Object replayType;
    public String screenAtStart;
    /** Ljava/util/List; */
    public Object events;

    /** <init>(Lio/sentry/android/replay/s;Lio/sentry/android/replay/h;Ljava/util/Date;IJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object recorderConfig, Object cache, Object timestamp, int id, long duration, Object replayType, Object screenAtStart, Object events) throws Throwable {
        Object o0 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.Intrinsics.f(recorderConfig, o0);
        o0 = "cache";
        api.kotlin.jvm.internal.Intrinsics.f(cache, o0);
        o0 = "timestamp";
        api.kotlin.jvm.internal.Intrinsics.f(timestamp, o0);
        o0 = "replayType";
        api.kotlin.jvm.internal.Intrinsics.f(replayType, o0);
        o0 = "events";
        api.kotlin.jvm.internal.Intrinsics.f(events, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.c) self).recorderConfig = recorderConfig;
        ((api.io.sentry.android.replay.c) self).cache = cache;
        ((api.io.sentry.android.replay.c) self).timestamp = timestamp;
        ((api.io.sentry.android.replay.c) self).d = id;
        ((api.io.sentry.android.replay.c) self).duration = duration;
        ((api.io.sentry.android.replay.c) self).replayType = replayType;
        ((api.io.sentry.android.replay.c) self).screenAtStart = screenAtStart;
        ((api.io.sentry.android.replay.c) self).events = events;
        return;
    }

    /** a()Lio/sentry/android/replay/h; */
    public static Object getCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).cache;
        return o0;
    }

    /** b()J */
    public static long getDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.android.replay.c) self).duration;
        return l0;
    }

    /** c()Ljava/util/List; */
    public static Object getEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).events;
        return o0;
    }

    /** d()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.c) self).d;
        return i0;
    }

    /** e()Lio/sentry/android/replay/s; */
    public static Object getRecorderConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).recorderConfig;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.io.sentry.android.replay.c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.io.sentry.android.replay.c.class);
                    o1 = ((api.io.sentry.android.replay.c) self).recorderConfig;
                    o3 = ((api.io.sentry.android.replay.c) other).recorderConfig;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.io.sentry.android.replay.c) self).cache;
                    o3 = ((api.io.sentry.android.replay.c) other).cache;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.io.sentry.android.replay.c) self).timestamp;
                    o3 = ((api.io.sentry.android.replay.c) other).timestamp;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.io.sentry.android.replay.c) self).d;
                    i3 = ((api.io.sentry.android.replay.c) other).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.io.sentry.android.replay.c) self).duration;
                    l5 = ((api.io.sentry.android.replay.c) other).duration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.io.sentry.android.replay.c) self).replayType;
                    o3 = ((api.io.sentry.android.replay.c) other).replayType;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.io.sentry.android.replay.c) self).screenAtStart;
                    o3 = ((api.io.sentry.android.replay.c) other).screenAtStart;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.io.sentry.android.replay.c) self).events;
                    other = ((api.io.sentry.android.replay.c) other).events;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Lio/sentry/r2$b; */
    public static Object getReplayType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).replayType;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getScreenAtStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).screenAtStart;
        return o0;
    }

    /** h()Ljava/util/Date; */
    public static Object getTimestamp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).timestamp;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.c) self).recorderConfig;
                    i0 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).cache;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).timestamp;
                    i1 = ((api.java.util.Date) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.io.sentry.android.replay.c) self).d;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.io.sentry.android.replay.c) self).duration;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).replayType;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).screenAtStart;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).events;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "LastSegmentData(recorderConfig=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).recorderConfig;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", cache=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).cache;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", timestamp=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).timestamp;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", id=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.io.sentry.android.replay.c) self).d;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", duration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.io.sentry.android.replay.c) self).duration;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", replayType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).replayType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", screenAtStart=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).screenAtStart;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", events=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).events;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
