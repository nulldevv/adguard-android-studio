package lowered.io.sentry.android.replay.capture;

/** CaptureStrategy.kt (io.sentry.android.replay.capture.h) */
public abstract class CaptureStrategy {
    /** Lio/sentry/android/replay/capture/h$a; */
    public static Object a;

    /** a()V */
    public abstract void a();

    /** c()V */
    public abstract void c();

    /** close()V */
    public abstract void close();

    /** f(Landroid/view/MotionEvent;)V */
    public abstract void f(Object event);

    /** g(Lio/sentry/android/replay/s;)V */
    public abstract void g(Object recorderConfig);

    /** h(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V */
    public abstract void h(Object recorderConfig, int segmentId, Object replayId, Object replayType);

    /** i()Lio/sentry/protocol/r; */
    public abstract Object getCurrentReplayId();

    /** j()Lio/sentry/android/replay/capture/h; */
    public abstract Object j();

    /** k(Ljava/util/Date;)V */
    public abstract void setSegmentTimestamp(Object arg1);

    /** l(I)V */
    public abstract void setCurrentSegment(int arg1);

    /** m()I */
    public abstract int getCurrentSegment();

    /** n(ZLkotlin/jvm/functions/Function1;)V */
    public abstract void n(boolean isTerminating, Object onSegmentSent);

    /** o(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V */
    public abstract void o(Object bitmap, Object store);

    /** stop()V */
    public abstract void stop();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.CaptureStrategy$a.a;
        api.io.sentry.android.replay.capture.CaptureStrategy.a = o0;
        return;
    }
}
