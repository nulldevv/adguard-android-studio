package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.h */
public abstract class h {
    /** Lio/sentry/android/replay/capture/h$a; */
    public static Object a;

    /** a()V */
    public abstract void a();

    /** c()V */
    public abstract void c();

    /** close()V */
    public abstract void close();

    /** f(Landroid/view/MotionEvent;)V */
    public abstract void f(Object arg1);

    /** g(Lio/sentry/android/replay/s;)V */
    public abstract void g(Object arg1);

    /** h(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V */
    public abstract void h(Object arg1, int arg2, Object arg3, Object arg4);

    /** i()Lio/sentry/protocol/r; */
    public abstract Object i();

    /** j()Lio/sentry/android/replay/capture/h; */
    public abstract Object j();

    /** k(Ljava/util/Date;)V */
    public abstract void k(Object arg1);

    /** l(I)V */
    public abstract void l(int arg1);

    /** m()I */
    public abstract int m();

    /** n(ZLkotlin/jvm/functions/Function1;)V */
    public abstract void n(boolean arg1, Object arg2);

    /** o(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V */
    public abstract void o(Object arg1, Object arg2);

    /** stop()V */
    public abstract void stop();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.h$a.a;
        api.io.sentry.android.replay.capture.h.a = o0;
        return;
    }
}
