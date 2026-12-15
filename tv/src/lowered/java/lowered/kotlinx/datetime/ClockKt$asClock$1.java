package lowered.kotlinx.datetime;

/** Clock.kt (kotlinx.datetime.ClockKt$asClock$1) */
public final class ClockKt$asClock$1 {
    /** Lkotlinx/datetime/Instant; */
    public Object $origin;
    /** LW7/g; */
    public Object startMark;

    /** <init>(LW7/h;Lkotlinx/datetime/Instant;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.kotlinx.datetime.ClockKt$asClock$1) self).$origin = arg2;
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.W7.TimeSource$h) arg1).markNow();
        ((api.kotlinx.datetime.ClockKt$asClock$1) self).startMark = arg1;
        return;
    }

    /** now()Lkotlinx/datetime/Instant; */
    public static Object now(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = ((api.kotlinx.datetime.ClockKt$asClock$1) self).$origin;
        o1 = ((api.kotlinx.datetime.ClockKt$asClock$1) self).startMark;
        l1 = ((api.W7.TimeSource$g) o1).elapsedNow();
        o0 = ((api.kotlinx.datetime.Instant) o0).plus(l1);
        return o0;
    }
}
