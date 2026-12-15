package lowered.io.sentry.android.replay.capture;

/** CaptureStrategy.kt (io.sentry.android.replay.capture.h$c$a) */
public final class CaptureStrategy$c$a {
    /** Lio/sentry/r2; */
    public Object replay;
    /** Lio/sentry/a1; */
    public Object recording;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lio/sentry/r2;Lio/sentry/a1;)V */
    public static void initialize(Object self, Object replay, Object recording) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "replay";
        api.kotlin.jvm.internal.Intrinsics.f(replay, o0);
        o0 = "recording";
        api.kotlin.jvm.internal.Intrinsics.f(recording, o0);
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.replay.capture.CaptureStrategy$c) self).$init(o0);
        ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay = replay;
        ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording = recording;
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
                    arg3 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) arg3).$init();
                case 2:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) arg1).a(arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lio/sentry/O;Lio/sentry/C;)V */
    public static void a(Object self, Object hub, Object hint) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.Intrinsics.f(hint, o0);
                    if (hub == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
                    o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording;
                    ((api.io.sentry.Hint) hint).l(o1);
                    o1 = api.m6.Unit.a;
                    ((api.io.sentry.IHub) hub).t(o0, hint);
                case 2:
                    return;
            }
        }
    }

    /** c()Lio/sentry/r2; */
    public static Object getReplay(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
        return o0;
    }

    /** d(I)V */
    public static void d(Object self, int segmentId) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
                    ((api.io.sentry.SentryReplayEvent) o0).m0(segmentId);
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording;
                    o0 = ((api.io.sentry.ReplayRecording) o0).a();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.RRWebEvent.class);
                    i2 = (o1 instanceof api.io.sentry.rrweb.RRWebVideoEvent ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.RRWebVideoEvent.class);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o1).C(segmentId);
                    block = 2; continue;
                case 5:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.io.sentry.android.replay.capture.CaptureStrategy$c$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.io.sentry.android.replay.capture.CaptureStrategy$c$a.class);
                    o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
                    o3 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) other).replay;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording;
                    other = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) other).recording;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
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
        o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
        i0 = ((api.io.sentry.SentryReplayEvent) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording;
        i1 = ((api.io.sentry.ReplayRecording) o1).$hashCode();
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
        o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).replay;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", recording=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) self).recording;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
