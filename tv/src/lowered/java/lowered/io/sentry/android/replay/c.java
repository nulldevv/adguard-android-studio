package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.c */
public final class c {
    /** Lio/sentry/android/replay/s; */
    public Object a;
    /** Lio/sentry/android/replay/h; */
    public Object b;
    /** Ljava/util/Date; */
    public Object c;
    public int d;
    public long e;
    /** Lio/sentry/r2$b; */
    public Object f;
    public String g;
    /** Ljava/util/List; */
    public Object h;

    /** <init>(Lio/sentry/android/replay/s;Lio/sentry/android/replay/h;Ljava/util/Date;IJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, long arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "cache";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "timestamp";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "replayType";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "events";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.c) self).a = arg1;
        ((api.io.sentry.android.replay.c) self).b = arg2;
        ((api.io.sentry.android.replay.c) self).c = arg3;
        ((api.io.sentry.android.replay.c) self).d = arg4;
        ((api.io.sentry.android.replay.c) self).e = arg5;
        ((api.io.sentry.android.replay.c) self).f = arg6;
        ((api.io.sentry.android.replay.c) self).g = arg7;
        ((api.io.sentry.android.replay.c) self).h = arg8;
        return;
    }

    /** a()Lio/sentry/android/replay/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).b;
        return o0;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.android.replay.c) self).e;
        return l0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).h;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.c) self).d;
        return i0;
    }

    /** e()Lio/sentry/android/replay/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).a;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.io.sentry.android.replay.c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.c.class);
                    o1 = ((api.io.sentry.android.replay.c) self).a;
                    o3 = ((api.io.sentry.android.replay.c) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.io.sentry.android.replay.c) self).b;
                    o3 = ((api.io.sentry.android.replay.c) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.io.sentry.android.replay.c) self).c;
                    o3 = ((api.io.sentry.android.replay.c) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.io.sentry.android.replay.c) self).d;
                    i3 = ((api.io.sentry.android.replay.c) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.io.sentry.android.replay.c) self).e;
                    l5 = ((api.io.sentry.android.replay.c) arg1).e;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.io.sentry.android.replay.c) self).f;
                    o3 = ((api.io.sentry.android.replay.c) arg1).f;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.io.sentry.android.replay.c) self).g;
                    o3 = ((api.io.sentry.android.replay.c) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.io.sentry.android.replay.c) self).h;
                    arg1 = ((api.io.sentry.android.replay.c) arg1).h;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Lio/sentry/r2$b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).f;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).g;
        return o0;
    }

    /** h()Ljava/util/Date; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.c) self).c;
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
                    o0 = ((api.io.sentry.android.replay.c) self).a;
                    i0 = ((api.io.sentry.android.replay.s) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).c;
                    i1 = ((api.java.util.Date) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.io.sentry.android.replay.c) self).d;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.io.sentry.android.replay.c) self).e;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).f;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.io.sentry.android.replay.c) self).g;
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
                    o1 = ((api.io.sentry.android.replay.c) self).h;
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
        o1 = ((api.io.sentry.android.replay.c) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", cache=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", timestamp=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", id=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.io.sentry.android.replay.c) self).d;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", duration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.io.sentry.android.replay.c) self).e;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", replayType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).f;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", screenAtStart=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).g;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", events=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.c) self).h;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
