package lowered.kotlinx.datetime;

/** Clock.kt (kotlinx.datetime.Clock) */
public abstract class Clock {
    /** Lkotlinx/datetime/Clock$Companion; */
    public static Object Companion;

    /** now()Lkotlinx/datetime/Instant; */
    public abstract Object now();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Clock$Companion.$$INSTANCE;
        api.kotlinx.datetime.Clock.Companion = o0;
        return;
    }
}
