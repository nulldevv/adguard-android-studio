package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.h$c$a */
public final class h$c$a {
    /** Lio/sentry/r2; */
    public Object a;
    /** Lio/sentry/a1; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lio/sentry/r2;Lio/sentry/a1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "replay";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "recording";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.replay.capture.h$c) self).$init(o0);
        ((api.io.sentry.android.replay.capture.h$c$a) self).a = arg1;
        ((api.io.sentry.android.replay.capture.h$c$a) self).b = arg2;
        return;
    }

    /** b(Lio/sentry/android/replay/capture/h$c$a;Lio/sentry/O;Lio/sentry/C;ILjava/lang/Object;)V */
    public static void b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.io.sentry.C.$allocate();
                    ((api.io.sentry.C) arg3).$init();
                case 2:
                    ((api.io.sentry.android.replay.capture.h$c$a) arg1).a(arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lio/sentry/O;Lio/sentry/C;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
                    o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).b;
                    ((api.io.sentry.C) arg2).l(o1);
                    o1 = api.m6.E.a;
                    ((api.io.sentry.O) arg1).t(o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** c()Lio/sentry/r2; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
        return o0;
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
                    ((api.io.sentry.r2) o0).m0(arg1);
                    o0 = ((api.io.sentry.android.replay.capture.h$c$a) self).b;
                    o0 = ((api.io.sentry.a1) o0).a();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.b.class);
                    i2 = (o1 instanceof api.io.sentry.rrweb.i ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.i.class);
                    ((api.io.sentry.rrweb.i) o1).C(arg1);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.io.sentry.android.replay.capture.h$c$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.capture.h$c$a.class);
                    o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
                    o3 = ((api.io.sentry.android.replay.capture.h$c$a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).b;
                    arg1 = ((api.io.sentry.android.replay.capture.h$c$a) arg1).b;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
        i0 = ((api.io.sentry.r2) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).b;
        i1 = ((api.io.sentry.a1) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Created(replay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", recording=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.capture.h$c$a) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
