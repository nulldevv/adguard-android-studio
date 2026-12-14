package lowered.io.sentry;

/** io.sentry.M0 */
public abstract class M0 {

    /** C0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List; */
    public abstract Object C0(Object arg1, Object arg2);

    /** D()Ljava/lang/Long; */
    public abstract Object D();

    /** L(Lio/sentry/ILogger;)Ljava/util/TimeZone; */
    public abstract Object L(Object arg1);

    /** M()F */
    public abstract float M();

    /** O()D */
    public abstract double O();

    /** P()Ljava/lang/String; */
    public abstract String P();

    /** U(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public abstract Object U(Object arg1, Object arg2);

    /** V(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V */
    public abstract void V(Object arg1, Object arg2, String arg3);

    /** Y()Ljava/lang/Double; */
    public abstract Object Y();

    /** Z()Ljava/lang/String; */
    public abstract String Z();

    /** d0(Lio/sentry/ILogger;)Ljava/util/Date; */
    public abstract Object d0(Object arg1);

    /** e0()I */
    public abstract int e0();

    /** h(Z)V */
    public abstract void h(boolean arg1);

    /** i0()Ljava/lang/Boolean; */
    public abstract Object i0();

    /** j()V */
    public abstract void j();

    /** l()V */
    public abstract void l();

    /** n0()Ljava/lang/Float; */
    public abstract Object n0();

    /** p0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object; */
    public abstract Object p0(Object arg1, Object arg2);

    /** peek()Lio/sentry/vendor/gson/stream/b; */
    public abstract Object peek();

    /** q()Ljava/lang/String; */
    public abstract String q();

    /** w()V */
    public abstract void w();

    /** w0()Ljava/lang/Object; */
    public abstract Object w0();

    /** x0()J */
    public abstract long x0();

    /** y()Ljava/lang/Integer; */
    public abstract Object y();

    /** z(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public abstract Object z(Object arg1, Object arg2);

    /** B0(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/util/Date; */
    public static Object B0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        arg1 = api.io.sentry.j.e(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    try {
                        arg1 = api.io.sentry.j.f(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error when deserializing millis timestamp format.";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                    return o0;
            }
        }
    }
}
