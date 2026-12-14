package lowered.io.sentry;

/** io.sentry.M0 */
public abstract class M0 {

    /** B(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public abstract Object B(Object arg1, Object arg2);

    /** B0()J */
    public abstract long B0();

    /** F()Ljava/lang/Long; */
    public abstract Object F();

    /** H0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List; */
    public abstract Object H0(Object arg1, Object arg2);

    /** L(Lio/sentry/ILogger;)Ljava/util/TimeZone; */
    public abstract Object L(Object arg1);

    /** M()F */
    public abstract float M();

    /** O()D */
    public abstract double O();

    /** P()Ljava/lang/String; */
    public abstract String P();

    /** S(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public abstract Object S(Object arg1, Object arg2);

    /** T(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V */
    public abstract void T(Object arg1, Object arg2, String arg3);

    /** Y()Ljava/lang/Double; */
    public abstract Object Y();

    /** a0()Ljava/lang/String; */
    public abstract String a0();

    /** d0(Lio/sentry/ILogger;)Ljava/util/Date; */
    public abstract Object d0(Object arg1);

    /** e0()I */
    public abstract int e0();

    /** h(Z)V */
    public abstract void h(boolean arg1);

    /** h0()Ljava/lang/Boolean; */
    public abstract Object h0();

    /** k()V */
    public abstract void k();

    /** m()V */
    public abstract void m();

    /** o0()Ljava/lang/Float; */
    public abstract Object o0();

    /** peek()Lio/sentry/vendor/gson/stream/b; */
    public abstract Object peek();

    /** q0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object; */
    public abstract Object q0(Object arg1, Object arg2);

    /** s()Ljava/lang/String; */
    public abstract String s();

    /** x()V */
    public abstract void x();

    /** y0()Ljava/lang/Object; */
    public abstract Object y0();

    /** z()Ljava/lang/Integer; */
    public abstract Object z();

    /** F0(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/util/Date; */
    public static Object F0(Object arg1, Object arg2) throws Throwable {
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
