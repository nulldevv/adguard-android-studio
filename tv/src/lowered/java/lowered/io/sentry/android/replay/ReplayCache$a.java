package lowered.io.sentry.android.replay;

/** ReplayCache.kt (io.sentry.android.replay.h$a) */
public final class ReplayCache$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.replay.ReplayCache$a) self).$init();
        return;
    }

    /** a(Lio/sentry/android/replay/h;Ljava/io/File;Ljava/lang/String;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.android.replay.ReplayCache$a.b(arg1, arg2, arg3);
        return iA0;
    }

    /** b(Lio/sentry/android/replay/h;Ljava/io/File;Ljava/lang/String;)Z */
    public static int b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$cache";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = ".jpg";
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.w(arg3, o2, i3, i0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o5 = api.java.io.File.$allocate();
                    ((api.java.io.File) o5).$init(arg2, arg3);
                    arg2 = api.y6.i.n(o5);
                    arg2 = api.V7.o.o(arg2);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    l6 = ((api.java.lang.Long) arg2).longValue();
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o4 = arg1;
                    api.io.sentry.android.replay.ReplayCache$h.u(o4, o5, l6, o8, i9, o10);
                case 3:
                    return i3;
            }
        }
    }

    /** c(Lio/sentry/q2;Lio/sentry/protocol/r;Lkotlin/jvm/functions/Function2;)Lio/sentry/android/replay/c; */
    public static Object c(Object self, Object options, Object replayId, Object replayCacheProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o22 = null, o23 = null, o24 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l4 = 0L, l8 = 0L, l12 = 0L, l20 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = options;
                    o1 = replayId;
                    o2 = replayCacheProvider;
                    o3 = "";
                    o4 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o4 = "replayId";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    o4 = ((api.io.sentry.android.replay.ReplayCache$a) self).d(options, replayId);
                    o5 = api.java.io.File.$allocate();
                    o6 = ".ongoing_segment";
                    ((api.java.io.File) o5).$init(o4, o6);
                    i6 = ((api.java.io.File) o5).exists();
                    i7 = 0;
                    o7 = null;
                    if (i6 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) options).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "No ongoing segment found for replay: %s";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) replayId};
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    api.io.sentry.util.FileUtils.a(o4);
                    return o7;
                case 2:
                    o6 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o6).$init();
                    o8 = api.V7.Charsets.b;
                    o9 = api.java.io.InputStreamReader.$allocate();
                    o10 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o10).$init(o5);
                    ((api.java.io.InputStreamReader) o9).$init(o10, o8);
                    i5 = (o9 instanceof api.java.io.BufferedReader ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o9 = bridge.Runtime.cast(o9, api.java.io.BufferedReader.class);
                    block = 5; continue;
                case 4:
                    o5 = api.java.io.BufferedReader.$allocate();
                    i8 = 8192;
                    ((api.java.io.BufferedReader) o5).$init(o9, i8);
                    o9 = o5;
                case 5:
                    try {
                        o5 = api.y6.ReadWrite$o.d(o9);
                        o5 = ((api.U7.Sequence) o5).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i8 = ((api.java.util.Iterator) o5).hasNext();
                        i10 = 1;
                        i11 = 0;
                        o11 = null;
                        if (i8 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o8 = ((api.java.util.Iterator) o5).next();
                        o12 = o8;
                        o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                        o8 = "=";
                        o13 = new api.java.lang.String[] {(api.java.lang.String) o8};
                        i16 = 2;
                        i17 = 0;
                        o17 = null;
                        i14 = 0;
                        o14 = null;
                        i15 = 2;
                        o8 = api.V7.o.D0(o12, o13, i14, i15, i16, o17);
                        o11 = ((api.java.util.List) o8).get(i11);
                        o11 = bridge.Runtime.cast(o11, api.java.lang.String.class);
                        o8 = ((api.java.util.List) o8).get(i10);
                        o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                        o8 = api.m6.Tuples$t.a(o11, o8);
                        o10 = ((api.m6.Tuples$n) o8).c();
                        o8 = ((api.m6.Tuples$n) o8).d();
                        ((api.java.util.Map) o6).put(o10, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    o0 = caughtError;
                    o1 = o0;
                    block = 71; continue;
                case 10:
                    api.y6.Closeable.a(o9, o7);
                    o5 = "config.height";
                    o5 = ((api.java.util.LinkedHashMap) o6).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o5 = api.V7.o.m(o5);
                    block = 13; continue;
                case 12:
                    o5 = o7;
                case 13:
                    o8 = "config.width";
                    o8 = ((api.java.util.LinkedHashMap) o6).get(o8);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    if (o8 == null) { block = 15; continue; }
                case 14:
                    o8 = api.V7.o.m(o8);
                    block = 16; continue;
                case 15:
                    o8 = o7;
                case 16:
                    o9 = "config.frame-rate";
                    o9 = ((api.java.util.LinkedHashMap) o6).get(o9);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    if (o9 == null) { block = 18; continue; }
                case 17:
                    o9 = api.V7.o.m(o9);
                    block = 19; continue;
                case 18:
                    o9 = o7;
                case 19:
                    o12 = "config.bit-rate";
                    o12 = ((api.java.util.LinkedHashMap) o6).get(o12);
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    if (o12 == null) { block = 21; continue; }
                case 20:
                    o12 = api.V7.o.m(o12);
                    block = 22; continue;
                case 21:
                    o12 = o7;
                case 22:
                    o13 = "segment.id";
                    o13 = ((api.java.util.LinkedHashMap) o6).get(o13);
                    o13 = bridge.Runtime.cast(o13, api.java.lang.String.class);
                    if (o13 == null) { block = 24; continue; }
                case 23:
                    o13 = api.V7.o.m(o13);
                    block = 25; continue;
                case 24:
                    o13 = o7;
                case 25:
                    try {
                        o14 = "segment.timestamp";
                        o14 = ((api.java.util.LinkedHashMap) o6).get(o14);
                        o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                        if (o14 != null) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 26:
                    try {
                        o14 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 27:
                    try {
                        o14 = api.io.sentry.DateUtils.e(o14);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    block = 30; continue;
                case 29:
                    o14 = o7;
                case 30:
                    try {
                        o15 = "replay.type";
                        o15 = ((api.java.util.LinkedHashMap) o6).get(o15);
                        o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                        if (o15 != null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 31:
                    try {
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 32:
                    try {
                        o3 = o15;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 33:
                    try {
                        o3 = api.io.sentry.SentryReplayEvent$b.valueOf(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    block = 36; continue;
                case 35:
                    o3 = o7;
                case 36:
                    if (o5 == null) { block = 70; continue; }
                case 37:
                    if (o8 == null) { block = 70; continue; }
                case 38:
                    if (o9 == null) { block = 70; continue; }
                case 39:
                    if (o12 == null) { block = 70; continue; }
                case 40:
                    if (o13 == null) { block = 70; continue; }
                case 41:
                    i15 = -1;
                    i11 = ((api.java.lang.Integer) o13).intValue();
                    if (i11 == i15) { block = 70; continue; }
                case 42:
                    if (o14 == null) { block = 70; continue; }
                case 43:
                    if (o3 != null) { block = 45; continue; }
                case 44:
                    block = 70; continue;
                case 45:
                    o11 = api.io.sentry.android.replay.ScreenshotRecorder$s.$allocate();
                    i18 = ((api.java.lang.Integer) o8).intValue();
                    i19 = ((api.java.lang.Integer) o5).intValue();
                    i22 = ((api.java.lang.Integer) o9).intValue();
                    i23 = ((api.java.lang.Integer) o12).intValue();
                    i20 = 0x3f800000;
                    i21 = 0x3f800000;
                    o17 = o11;
                    ((api.io.sentry.android.replay.ScreenshotRecorder$s) o17).$init(i18, i19, Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), i22, i23);
                    if (o2 == null) { block = 47; continue; }
                case 46:
                    o2 = ((api.kotlin.jvm.functions.Function2) o2).invoke(o1, o11);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.ReplayCache$h.class);
                    if (o2 != null) { block = 48; continue; }
                case 47:
                    o2 = api.io.sentry.android.replay.ReplayCache$h.$allocate();
                    ((api.io.sentry.android.replay.ReplayCache$h) o2).$init(o0, o1, o11);
                case 48:
                    o5 = ((api.io.sentry.android.replay.ReplayCache$h) o2).getReplayCacheDir();
                    if (o5 == null) { block = 50; continue; }
                case 49:
                    o8 = api.io.sentry.android.replay.g.$allocate();
                    ((api.io.sentry.android.replay.g) o8).$init(o2);
                    ((api.java.io.File) o5).listFiles(o8);
                case 50:
                    o5 = ((api.io.sentry.android.replay.ReplayCache$h) o2).getFrames();
                    i5 = ((api.java.util.List) o5).isEmpty();
                    if (i5 == 0) { block = 52; continue; }
                case 51:
                    o0 = ((api.io.sentry.SentryOptions) options).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "No frames found for replay: %s, deleting the replay";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) replayId};
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    api.io.sentry.util.FileUtils.a(o4);
                    return o7;
                case 52:
                    o1 = ((api.io.sentry.android.replay.ReplayCache$h) o2).getFrames();
                    i4 = ((api.java.util.List) o1).size();
                    if (i4 <= i10) { block = 54; continue; }
                case 53:
                    o4 = api.io.sentry.android.replay.Comparisons$a$a.$allocate();
                    ((api.io.sentry.android.replay.Comparisons$a$a) o4).$init();
                    api.n6.q.B(o1, o4);
                case 54:
                    o1 = api.io.sentry.SentryReplayEvent$b.SESSION;
                    if (o3 != o1) { block = 56; continue; }
                case 55:
                    i4 = ((api.java.lang.Integer) o13).intValue();
                    i19 = i4;
                    block = 57; continue;
                case 56:
                    i19 = 0;
                    o19 = null;
                case 57:
                    if (o3 != o1) { block = 59; continue; }
                case 58:
                    o18 = o14;
                    block = 60; continue;
                case 59:
                    o1 = ((api.io.sentry.android.replay.ReplayCache$h) o2).getFrames();
                    o1 = api.n6.q.m0(o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.ReplayCache$i.class);
                    l4 = ((api.io.sentry.android.replay.ReplayCache$i) o1).c();
                    o14 = api.io.sentry.DateUtils.d(l4);
                    o1 = "{\n                // in \u2026.timestamp)\n            }";
                    api.kotlin.jvm.internal.Intrinsics.e(o14, o1);
                    block = 58; continue;
                case 60:
                    o1 = ((api.io.sentry.android.replay.ReplayCache$h) o2).getFrames();
                    o1 = api.n6.q.x0(o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.ReplayCache$i.class);
                    l4 = ((api.io.sentry.android.replay.ReplayCache$i) o1).c();
                    l12 = ((api.java.util.Date) o18).getTime();
                    l4 = l4 - l12;
                    i1 = 1000;
                    i8 = ((api.java.lang.Integer) o9).intValue();
                    i1 = i1 / i8;
                    l8 = (long) i1;
                    l20 = l4 + l8;
                    o1 = "replay.recording";
                    o1 = ((api.java.util.LinkedHashMap) o6).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 68; continue; }
                case 61:
                    o4 = api.java.io.StringReader.$allocate();
                    ((api.java.io.StringReader) o4).$init(o1);
                    o0 = ((api.io.sentry.SentryOptions) options).getSerializer();
                    o1 = api.io.sentry.ReplayRecording.class;
                    o0 = ((api.io.sentry.ISerializer) o0).c(o4, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.ReplayRecording.class);
                    if (o0 == null) { block = 63; continue; }
                case 62:
                    o1 = ((api.io.sentry.ReplayRecording) o0).a();
                    block = 64; continue;
                case 63:
                    o1 = o7;
                case 64:
                    if (o1 == null) { block = 66; continue; }
                case 65:
                    o7 = api.java.util.LinkedList.$allocate();
                    o0 = ((api.io.sentry.ReplayRecording) o0).a();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.java.util.LinkedList) o7).$init(o0);
                case 66:
                    if (o7 == null) { block = 68; continue; }
                case 67:
                    block = 69; continue;
                case 68:
                    o7 = api.n6.q.m();
                case 69:
                    o0 = api.io.sentry.android.replay.c.$allocate();
                    o1 = "replay.screen-at-start";
                    o1 = ((api.java.util.LinkedHashMap) o6).get(o1);
                    o23 = o1;
                    o23 = bridge.Runtime.cast(o23, api.java.lang.String.class);
                    o1 = api.io.sentry.android.replay.Comparisons$a$b.$allocate();
                    ((api.io.sentry.android.replay.Comparisons$a$b) o1).$init();
                    o24 = api.n6.q.S0(o7, o1);
                    o15 = o0;
                    o16 = o11;
                    o17 = o2;
                    o22 = o3;
                    ((api.io.sentry.android.replay.c) o15).$init(o16, o17, o18, i19, l20, o22, o23, o24);
                    return o0;
                case 70:
                    o0 = ((api.io.sentry.SentryOptions) options).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Incorrect segment values found for replay: %s, deleting the replay";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) replayId};
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    api.io.sentry.util.FileUtils.a(o4);
                    return o7;
                case 71:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 72; continue;
                    }
                case 72:
                    o0 = caughtError;
                    o2 = o0;
                    api.y6.Closeable.a(o9, o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** d(Lio/sentry/q2;Lio/sentry/protocol/r;)Ljava/io/File; */
    public static Object d(Object self, Object options, Object replayId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(options, o0);
                    o0 = "replayId";
                    api.kotlin.jvm.internal.Intrinsics.f(replayId, o0);
                    o0 = ((api.io.sentry.SentryOptions) options).getCacheDirPath();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.io.File.$allocate();
                    options = ((api.io.sentry.SentryOptions) options).getCacheDirPath();
                    api.kotlin.jvm.internal.Intrinsics.c(options);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "replay_";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(replayId);
                    replayId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.File) o0).$init$2(options, replayId);
                    ((api.java.io.File) o0).mkdirs();
                    block = 5; continue;
                case 4:
                    options = ((api.io.sentry.SentryOptions) options).getLogger();
                    replayId = api.io.sentry.SentryLevel.WARNING;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "SentryOptions.cacheDirPath is not set, session replay is no-op";
                    ((api.io.sentry.ILogger) options).c(replayId, o1, o0);
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }
}
