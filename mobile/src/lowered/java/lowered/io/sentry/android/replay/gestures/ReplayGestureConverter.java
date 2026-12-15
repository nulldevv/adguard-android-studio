package lowered.io.sentry.android.replay.gestures;

/** ReplayGestureConverter.kt (io.sentry.android.replay.gestures.b) */
public final class ReplayGestureConverter {
    /** Lio/sentry/android/replay/gestures/b$a; */
    public static Object e;
    public static int f;
    /** Lio/sentry/transport/p; */
    public Object dateProvider;
    /** Ljava/util/LinkedHashMap; */
    public Object currentPositions;
    public long touchMoveBaseline;
    public long lastCapturedMoveEvent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.io.sentry.android.replay.gestures.ReplayGestureConverter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.gestures.ReplayGestureConverter$a) o0).$init(o1);
        api.io.sentry.android.replay.gestures.ReplayGestureConverter.e = o0;
        i0 = 8;
        api.io.sentry.android.replay.gestures.ReplayGestureConverter.f = i0;
        return;
    }

    /** <init>(Lio/sentry/transport/p;)V */
    public static void initialize(Object self, Object dateProvider) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "dateProvider";
        api.kotlin.jvm.internal.Intrinsics.g(dateProvider, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) self).dateProvider = dateProvider;
        dateProvider = api.java.util.LinkedHashMap.$allocate();
        i0 = 10;
        ((api.java.util.LinkedHashMap) dateProvider).$init(i0);
        ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) self).currentPositions = dateProvider;
        return;
    }

    /** a(Landroid/view/MotionEvent;Lio/sentry/android/replay/s;)Ljava/util/List; */
    public static Object a(Object self, Object event, Object recorderConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = event;
                    o2 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = "recorderConfig";
                    o3 = recorderConfig;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    i2 = ((api.android.view.MotionEvent) event).getActionMasked();
                    i4 = -1;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    if (i2 == 0) { block = 33; continue; }
                case 1:
                    i7 = 1;
                    if (i2 == i7) { block = 30; continue; }
                case 2:
                    i8 = 2;
                    if (i2 == i8) { block = 8; continue; }
                case 3:
                    i7 = 3;
                    if (i2 == i7) { block = 7; continue; }
                case 4:
                    i7 = 5;
                    if (i2 == i7) { block = 33; continue; }
                case 5:
                    i7 = 6;
                    if (i2 == i7) { block = 30; continue; }
                case 6:
                    block = 36; continue;
                case 7:
                    o2 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    ((api.java.util.LinkedHashMap) o2).clear();
                    o2 = api.io.sentry.rrweb.RRWebInteractionEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).$init();
                    o4 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).dateProvider;
                    l6 = ((api.io.sentry.transport.ICurrentDateProvider) o4).a();
                    ((api.io.sentry.rrweb.RRWebEvent) o2).f(l6);
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i6 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).e());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i6));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).u(Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getY());
                    i3 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).f());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).v(Float.intBitsToFloat(i1));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).q(i5);
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).s(i5);
                    o1 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchCancel;
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o2).r(o1);
                    o6 = api.f7.q.e(o2);
                    block = 36; continue;
                case 8:
                    o2 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).dateProvider;
                    l8 = ((api.io.sentry.transport.ICurrentDateProvider) o2).a();
                    l10 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).lastCapturedMoveEvent;
                    l12 = 0L;
                    i2 = Long.compare(l10, l12);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    i2 = 50;
                    l14 = (long) i2;
                    l10 = l10 + l14;
                    i2 = Long.compare(l10, l8);
                    if (i2 <= 0) { block = 11; continue; }
                case 10:
                    return o6;
                case 11:
                    ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).lastCapturedMoveEvent = l8;
                    o2 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o2 = ((api.java.util.LinkedHashMap) o2).keySet();
                    o10 = "currentPositions.keys";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o10);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 12:
                    i10 = ((api.java.util.Iterator) o2).hasNext();
                    if (i10 == 0) { block = 19; continue; }
                case 13:
                    o10 = ((api.java.util.Iterator) o2).next();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Integer.class);
                    o11 = "pId";
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o11);
                    i11 = ((api.java.lang.Integer) o10).intValue();
                    i11 = ((api.android.view.MotionEvent) o1).findPointerIndex(i11);
                    if (i11 != i4) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    l14 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).touchMoveBaseline;
                    i14 = Long.compare(l14, l12);
                    if (i14 != 0) { block = 17; continue; }
                case 16:
                    ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).touchMoveBaseline = l8;
                case 17:
                    o14 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o10 = ((api.java.util.LinkedHashMap) o14).get(o10);
                    api.kotlin.jvm.internal.Intrinsics.d(o10);
                    o10 = bridge.Runtime.cast(o10, api.java.util.Collection.class);
                    o14 = api.io.sentry.rrweb.RRWebInteractionMoveEvent$b.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).$init();
                    i15 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getX(i11));
                    i16 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).e());
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) * Float.intBitsToFloat(i16));
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).i(Float.intBitsToFloat(i15));
                    i11 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getY(i11));
                    i15 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).f());
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i15));
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).j(Float.intBitsToFloat(i11));
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).f(i5);
                    l5 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).touchMoveBaseline;
                    l5 = l8 - l5;
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).g(l5);
                    ((api.java.util.Collection) o10).add(o14);
                case 18:
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    block = 12; continue;
                case 19:
                    l1 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).touchMoveBaseline;
                    l1 = l8 - l1;
                    l3 = 500L;
                    i3 = Long.compare(l1, l3);
                    if (i3 <= 0) { block = 28; continue; }
                case 20:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o3 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o3 = ((api.java.util.Map) o3).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 27; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    i10 = ((api.java.util.Collection) o4).isEmpty();
                    i10 = i10 ^ i7;
                    if (i10 == 0) { block = 21; continue; }
                case 23:
                    o10 = api.io.sentry.rrweb.RRWebInteractionMoveEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) o10).$init();
                    ((api.io.sentry.rrweb.RRWebEvent) o10).f(l8);
                    o11 = api.java.util.ArrayList.$allocate();
                    i14 = 10;
                    i14 = api.f7.q.x(o4, i14);
                    ((api.java.util.ArrayList) o11).$init(i14);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 24:
                    i14 = ((api.java.util.Iterator) o4).hasNext();
                    if (i14 == 0) { block = 26; continue; }
                case 25:
                    o14 = ((api.java.util.Iterator) o4).next();
                    o14 = bridge.Runtime.cast(o14, api.io.sentry.rrweb.RRWebInteractionMoveEvent$b.class);
                    l15 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).e();
                    l17 = l8;
                    l7 = l15 - l1;
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) o14).g(l7);
                    ((api.java.util.Collection) o11).add(o14);
                    l8 = l17;
                    i7 = 1;
                    block = 24; continue;
                case 26:
                    l17 = l8;
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) o10).n(o11);
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) o10).m(i5);
                    ((api.java.util.Collection) o6).add(o10);
                    o4 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o4 = ((api.java.util.LinkedHashMap) o4).get(o5);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    ((api.java.util.ArrayList) o4).clear();
                    i7 = 1;
                    block = 21; continue;
                case 27:
                    ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).touchMoveBaseline = l12;
                    block = 29; continue;
                case 28:
                    i6 = 0;
                    o6 = null;
                case 29:
                    return o6;
                case 30:
                    i2 = ((api.android.view.MotionEvent) event).getActionIndex();
                    i2 = ((api.android.view.MotionEvent) o1).getPointerId(i2);
                    i5 = ((api.android.view.MotionEvent) o1).findPointerIndex(i2);
                    if (i5 != i4) { block = 32; continue; }
                case 31:
                    i4 = 0;
                    o4 = null;
                    return o4;
                case 32:
                    o4 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o6 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.AbstractMap) o4).remove(o6);
                    o4 = api.io.sentry.rrweb.RRWebInteractionEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).$init();
                    o6 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).dateProvider;
                    l6 = ((api.io.sentry.transport.ICurrentDateProvider) o6).a();
                    ((api.io.sentry.rrweb.RRWebEvent) o4).f(l6);
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getX(i5));
                    i7 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).e());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).u(Float.intBitsToFloat(i6));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getY(i5));
                    i3 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).f());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).v(Float.intBitsToFloat(i1));
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).q(i1);
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).s(i2);
                    o1 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchEnd;
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).r(o1);
                    o6 = api.f7.q.e(o4);
                    block = 36; continue;
                case 33:
                    i2 = ((api.android.view.MotionEvent) event).getActionIndex();
                    i2 = ((api.android.view.MotionEvent) o1).getPointerId(i2);
                    i5 = ((api.android.view.MotionEvent) o1).findPointerIndex(i2);
                    if (i5 != i4) { block = 35; continue; }
                case 34:
                    i4 = 0;
                    o4 = null;
                    return o4;
                case 35:
                    o4 = api.java.lang.Integer.valueOf(i2);
                    o6 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).currentPositions;
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    ((api.java.util.Map) o6).put(o4, o7);
                    o4 = api.io.sentry.rrweb.RRWebInteractionEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).$init();
                    o6 = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).dateProvider;
                    l6 = ((api.io.sentry.transport.ICurrentDateProvider) o6).a();
                    ((api.io.sentry.rrweb.RRWebEvent) o4).f(l6);
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getX(i5));
                    i7 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).e());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).u(Float.intBitsToFloat(i6));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getY(i5));
                    i3 = Float.floatToRawIntBits(((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).f());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).v(Float.intBitsToFloat(i1));
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).q(i1);
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).s(i2);
                    o1 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchStart;
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o4).r(o1);
                    o6 = api.f7.q.e(o4);
                case 36:
                    return o6;
            }
        }
    }
}
