package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.h */
public final class h {
    /** Lio/sentry/android/replay/h$a; */
    public static Object r;
    public static int s;
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/protocol/r; */
    public Object i;
    /** Lio/sentry/android/replay/s; */
    public Object j;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object k;
    /** Ljava/lang/Object; */
    public Object l;
    /** Lio/sentry/android/replay/video/c; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    /** Ljava/util/LinkedHashMap; */
    public Object p;
    /** Le7/g; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.io.sentry.android.replay.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.h$a) o0).$init(o1);
        api.io.sentry.android.replay.h.r = o0;
        i0 = 8;
        api.io.sentry.android.replay.h.s = i0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/protocol/r;Lio/sentry/android/replay/s;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "replayId";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.h) self).e = arg1;
        ((api.io.sentry.android.replay.h) self).i = arg2;
        ((api.io.sentry.android.replay.h) self).j = arg3;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.h) self).k = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.io.sentry.android.replay.h) self).l = arg1;
        arg1 = api.io.sentry.android.replay.h$d.$allocate();
        ((api.io.sentry.android.replay.h$d) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.io.sentry.android.replay.h) self).n = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.io.sentry.android.replay.h) self).o = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.io.sentry.android.replay.h) self).p = arg1;
        arg1 = api.io.sentry.android.replay.h$b.$allocate();
        ((api.io.sentry.android.replay.h$b) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.io.sentry.android.replay.h) self).q = arg1;
        return;
    }

    /** N(Lio/sentry/android/replay/h;JJIIILjava/io/File;ILjava/lang/Object;)Lio/sentry/android/replay/b; */
    public static Object N(Object arg1, long arg2, long arg3, int arg4, int arg5, int arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o11 = null;
        int i0 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 32;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.android.replay.h) arg1).p0();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i8 = arg4;
                    ((api.java.lang.StringBuilder) o2).append(i8);
                    o3 = ".mp4";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.File) o0).$init(o1, o2);
                    o11 = o0;
                    block = 3; continue;
                case 2:
                    i8 = arg4;
                    o11 = arg7;
                case 3:
                    o3 = arg1;
                    l4 = arg2;
                    l6 = arg3;
                    i8 = arg4;
                    i9 = arg5;
                    i10 = arg6;
                    o0 = ((api.io.sentry.android.replay.h) o3).K(l4, l6, i8, i9, i10, o11);
                    return o0;
            }
        }
    }

    /** f(Lio/sentry/android/replay/h;Ljava/io/File;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.replay.h) arg1).R(arg2);
        return;
    }

    /** i(Lio/sentry/android/replay/h;)Lio/sentry/q2; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.h) arg1).e;
        return arg1;
    }

    /** n(Lio/sentry/android/replay/h;)Lio/sentry/protocol/r; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.h) arg1).i;
        return arg1;
    }

    /** v(Lio/sentry/android/replay/h;Ljava/io/File;JLjava/lang/String;ILjava/lang/Object;)V */
    public static void v(Object arg1, Object arg2, long arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg4 = null;
                case 2:
                    ((api.io.sentry.android.replay.h) arg1).p(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** D(Landroid/graphics/Bitmap;JLjava/lang/String;)V */
    public static void D(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bitmap";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.h) self).p0();
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = ((api.android.graphics.Bitmap) arg1).isRecycled();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = ((api.io.sentry.android.replay.h) self).p0();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.io.File) o0).mkdirs();
                case 5:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.android.replay.h) self).p0();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o3 = ".jpg";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.File) o0).$init(o1, o2);
                    ((api.java.io.File) o0).createNewFile();
                    o1 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o1).$init(o0);
                case 6:
                    try {
                        o2 = api.android.graphics.Bitmap$CompressFormat.JPEG;
                        i3 = 80;
                        ((api.android.graphics.Bitmap) arg1).compress(o2, i3, o1);
                        ((api.java.io.OutputStream) o1).flush();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    api.q7.c.a(o1, arg1);
                    ((api.io.sentry.android.replay.h) self).p(o0, arg2, arg3);
                    return;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    oA2 = caughtError;
                    api.q7.c.a(o1, arg1);
                    throw (Throwable) oA2;
                case 11:
                    return;
            }
        }
    }

    /** K(JJIIILjava/io/File;)Lio/sentry/android/replay/b; */
    public static Object K(Object self, long arg1, long arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null, o20 = null, o21 = null, oA5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l21 = 0L, l23 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    l2 = arg2;
                    o0 = arg6;
                    o4 = "videoFile";
                    api.kotlin.jvm.internal.p.g(o0, o4);
                    i4 = ((api.java.io.File) arg6).exists();
                    l13 = 0L;
                    if (i4 == 0) { block = 3; continue; }
                case 1:
                    l4 = ((api.java.io.File) arg6).length();
                    i4 = Long.compare(l4, l13);
                    if (i4 <= 0) { block = 3; continue; }
                case 2:
                    ((api.java.io.File) arg6).delete();
                case 3:
                    o4 = ((api.io.sentry.android.replay.h) o1).o;
                    i4 = ((api.java.util.List) o4).isEmpty();
                    i15 = 0;
                    o15 = null;
                    i12 = 0;
                    o12 = null;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.replay.h) o1).e;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.DEBUG;
                    o3 = "No captured frames, skipping generating a video segment";
                    o4 = new api.java.lang.Object[i12];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o4);
                    return o15;
                case 5:
                    o11 = ((api.io.sentry.android.replay.h) o1).l;
                    bridge.Runtime.lock(o11);
                case 6:
                    try {
                        o10 = api.io.sentry.android.replay.video.c.$allocate();
                        o9 = ((api.io.sentry.android.replay.h) o1).e;
                        o4 = ((api.io.sentry.android.replay.h) o1).j;
                        i8 = ((api.io.sentry.android.replay.s) o4).b();
                        o4 = ((api.io.sentry.android.replay.h) o1).j;
                        i16 = ((api.io.sentry.android.replay.s) o4).a();
                        o17 = api.io.sentry.android.replay.video.a.$allocate();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 7:
                    i18 = 32;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o4 = o17;
                    o5 = arg6;
                    i6 = arg5;
                    i7 = arg4;
                    o21 = o9;
                    i9 = i16;
                    oA5 = o10;
                    o10 = o20;
                    o16 = o11;
                    i11 = i18;
                    i15 = i12;
                    o12 = o19;
                case 8:
                    try {
                        ((api.io.sentry.android.replay.video.a) o4).$init(o5, i6, i7, i8, i9, o10, i11, o12);
                        i8 = 4;
                        i9 = 0;
                        o9 = null;
                        i7 = 0;
                        o7 = null;
                        o4 = oA5;
                        o5 = o21;
                        o6 = o17;
                        ((api.io.sentry.android.replay.video.c) o4).$init(o5, o6, o7, i8, o9);
                        ((api.io.sentry.android.replay.video.c) oA5).j();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o16);
                    o4 = oA5;
                    ((api.io.sentry.android.replay.h) o1).m = o4;
                    i4 = 1000;
                    l4 = (long) i4;
                    o6 = ((api.io.sentry.android.replay.h) o1).j;
                    i6 = ((api.io.sentry.android.replay.s) o6).b();
                    l6 = (long) i6;
                    l4 = l4 / l6;
                    o6 = ((api.io.sentry.android.replay.h) o1).o;
                    o6 = api.f7.q.l0(o6);
                    o6 = bridge.Runtime.cast(o6, api.io.sentry.android.replay.i.class);
                    l7 = l2 + arg1;
                    o2 = api.z7.l.r(l2, l7);
                    o2 = api.z7.l.p(o2, l4);
                    l9 = ((api.z7.i) o2).b();
                    l11 = ((api.z7.i) o2).c();
                    l2 = ((api.z7.i) o2).d();
                    i16 = Long.compare(l2, l13);
                    if (i16 <= 0) { block = 11; continue; }
                case 10:
                    i17 = Long.compare(l9, l11);
                    if (i17 <= 0) { block = 13; continue; }
                case 11:
                    if (i16 >= 0) { block = 25; continue; }
                case 12:
                    i16 = Long.compare(l11, l9);
                    if (i16 > 0) { block = 25; continue; }
                case 13:
                    i16 = i15;
                case 14:
                    o13 = ((api.io.sentry.android.replay.h) o1).o;
                    o13 = ((api.java.util.List) o13).iterator();
                case 15:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 20; continue; }
                case 16:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.io.sentry.android.replay.i.class);
                    l21 = l9 + l4;
                    l23 = ((api.io.sentry.android.replay.i) o14).c();
                    i17 = Long.compare(l9, l23);
                    if (i17 > 0) { block = 19; continue; }
                case 17:
                    i17 = Long.compare(l23, l21);
                    if (i17 > 0) { block = 19; continue; }
                case 18:
                    o6 = o14;
                    block = 20; continue;
                case 19:
                    l23 = ((api.io.sentry.android.replay.i) o14).c();
                    i14 = Long.compare(l23, l21);
                    if (i14 <= 0) { block = 15; continue; }
                case 20:
                    i13 = ((api.io.sentry.android.replay.h) o1).X(o6);
                    if (i13 == 0) { block = 22; continue; }
                case 21:
                    i16 = i16 + 1;
                case 22:
                    i13 = Long.compare(l9, l11);
                    if (i13 == 0) { block = 24; continue; }
                case 23:
                    l9 = l9 + l2;
                    block = 14; continue;
                case 24:
                    i12 = i16;
                    block = 26; continue;
                case 25:
                    i12 = i15;
                case 26:
                    if (i12 != 0) { block = 28; continue; }
                case 27:
                    o2 = ((api.io.sentry.android.replay.h) o1).e;
                    o2 = ((api.io.sentry.q2) o2).getLogger();
                    o3 = api.io.sentry.h2.DEBUG;
                    o4 = "Generated a video with no frames, not capturing a replay segment";
                    o5 = new api.java.lang.Object[i15];
                    ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                    ((api.io.sentry.android.replay.h) o1).R(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 28:
                    o2 = ((api.io.sentry.android.replay.h) o1).l;
                    bridge.Runtime.lock(o2);
                case 29:
                    try {
                        o3 = ((api.io.sentry.android.replay.h) o1).m;
                        if (o3 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 30:
                    try {
                        ((api.io.sentry.android.replay.video.c) o3).i();
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o0 = caughtError;
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 32:
                    try {
                        o3 = ((api.io.sentry.android.replay.h) o1).m;
                        if (o3 == null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 33:
                    try {
                        l13 = ((api.io.sentry.android.replay.video.c) o3).c();
                        i3 = 0;
                        o3 = null;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 34:
                    try {
                        i3 = 0;
                        o3 = null;
                        l13 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 35:
                    try {
                        ((api.io.sentry.android.replay.h) o1).m = o3;
                        o3 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 36:
                    bridge.Runtime.unlock(o2);
                    ((api.io.sentry.android.replay.h) o1).x0(l7);
                    o2 = api.io.sentry.android.replay.b.$allocate();
                    ((api.io.sentry.android.replay.b) o2).$init(o0, i12, l13);
                    return o2;
                case 37:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) o0;
                case 38:
                    o0 = caughtError;
                    block = 40; continue;
                case 39:
                    o0 = caughtError;
                    o16 = o11;
                case 40:
                    bridge.Runtime.unlock(o16);
                    throw (Throwable) o0;
            }
        }
    }

    /** R(Ljava/io/File;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Failed to delete replay frame: %s";
                case 1:
                    try {
                        i1 = ((api.java.io.File) arg1).delete();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.replay.h) self).e;
                        o1 = ((api.io.sentry.q2) o1).getLogger();
                        o2 = api.io.sentry.h2.ERROR;
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o1).c(o2, o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.replay.h) self).e;
                    o2 = ((api.io.sentry.q2) o2).getLogger();
                    o3 = api.io.sentry.h2.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o0, arg1);
                case 5:
                    return;
            }
        }
    }

    /** X(Lio/sentry/android/replay/i;)Z */
    public static int X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.io.sentry.android.replay.i) arg1).b();
                        arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                        arg1 = api.android.graphics.BitmapFactory.decodeFile(arg1);
                        o0 = ((api.io.sentry.android.replay.h) self).l;
                        bridge.Runtime.lock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.replay.h) self).m;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = "bitmap";
                        api.kotlin.jvm.internal.p.f(arg1, o2);
                        ((api.io.sentry.android.replay.video.c) o1).b(arg1);
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        ((api.android.graphics.Bitmap) arg1).recycle();
                        iA1 = 1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    o0 = ((api.io.sentry.android.replay.h) self).e;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.WARNING;
                    o2 = "Unable to decode bitmap and encode it into a video, skipping frame";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    return iA1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.h) self).l;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.replay.h) self).m;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.android.replay.video.c) o1).i();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.replay.h) self).m = o1;
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.io.sentry.android.replay.h) self).k;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** f0()Ljava/util/List; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.h) self).o;
        return o0;
    }

    /** l0()Ljava/io/File; */
    public static Object l0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.h) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
        return o0;
    }

    /** p(Ljava/io/File;JLjava/lang/String;)V */
    public static void p(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "screenshot";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.io.sentry.android.replay.i.$allocate();
        ((api.io.sentry.android.replay.i) o0).$init(arg1, arg2, arg3);
        arg1 = ((api.io.sentry.android.replay.h) self).o;
        ((api.java.util.Collection) arg1).add(o0);
        return;
    }

    /** p0()Ljava/io/File; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.h) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
        return o0;
    }

    /** s0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void s0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "key";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.io.sentry.android.replay.h) self).k;
                        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.io.sentry.android.replay.h) self).p;
                        i0 = ((api.java.util.AbstractMap) o0).isEmpty();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.android.replay.h) self).l0();
                        if (o0 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o2 = api.N8.d.b;
                        o3 = api.java.io.InputStreamReader.$allocate();
                        o4 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o4).$init(o0);
                        ((api.java.io.InputStreamReader) o3).$init(o4, o2);
                        i0 = (o3 instanceof api.java.io.BufferedReader ? 1 : 0);
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o3 = bridge.Runtime.cast(o3, api.java.io.BufferedReader.class);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        i2 = 8192;
                        ((api.java.io.BufferedReader) o0).$init(o3, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    o3 = o0;
                case 11:
                    try {
                        o0 = api.q7.o.d(o3);
                        o2 = ((api.io.sentry.android.replay.h) self).p;
                        o0 = ((api.M8.h) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i4 = ((api.java.util.Iterator) o0).hasNext();
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o4 = ((api.java.util.Iterator) o0).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        o4 = "=";
                        o6 = new api.java.lang.String[] {(api.java.lang.String) o4};
                        i9 = 2;
                        i10 = 0;
                        o10 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 2;
                        o4 = api.N8.o.D0(o5, o6, i7, i8, i9, o10);
                        i5 = 0;
                        o5 = null;
                        o5 = ((api.java.util.List) o4).get(i5);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        i6 = 1;
                        o4 = ((api.java.util.List) o4).get(i6);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o4 = api.e7.t.a(o5, o4);
                        o5 = ((api.e7.n) o4).c();
                        o4 = ((api.e7.n) o4).d();
                        ((api.java.util.Map) o2).put(o5, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 12; continue;
                case 15:
                    arg1 = caughtError;
                    block = 18; continue;
                case 16:
                    try {
                        api.q7.c.a(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    block = 21; continue;
                case 18:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    arg2 = caughtError;
                case 20:
                    try {
                        api.q7.c.a(o3, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        if (arg2 != null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        arg2 = ((api.io.sentry.android.replay.h) self).p;
                        ((api.java.util.AbstractMap) arg2).remove(arg1);
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        o0 = ((api.io.sentry.android.replay.h) self).p;
                        ((api.java.util.Map) o0).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        arg1 = ((api.io.sentry.android.replay.h) self).l0();
                        if (arg1 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        arg2 = ((api.io.sentry.android.replay.h) self).p;
                        o2 = ((api.java.util.LinkedHashMap) arg2).entrySet();
                        arg2 = "ongoingSegment.entries";
                        api.kotlin.jvm.internal.p.f(o2, arg2);
                        o3 = "\n";
                        o8 = api.io.sentry.android.replay.h$c.e;
                        i9 = 30;
                        i10 = 0;
                        o10 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        arg2 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                        i0 = 2;
                        api.q7.i.i(arg1, arg2, o1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    bridge.Runtime.unlock(self);
                    return;
                case 27:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** x0(J)Ljava/lang/String; */
    public static Object x0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.kotlin.jvm.internal.G.$allocate();
        ((api.kotlin.jvm.internal.G) o0).$init();
        o1 = ((api.io.sentry.android.replay.h) self).o;
        o2 = api.io.sentry.android.replay.h$e.$allocate();
        ((api.io.sentry.android.replay.h$e) o2).$init(arg1, self, o0);
        api.f7.q.I(o1, o2);
        oA1 = ((api.kotlin.jvm.internal.G) o0).e;
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
        return oA1;
    }
}
