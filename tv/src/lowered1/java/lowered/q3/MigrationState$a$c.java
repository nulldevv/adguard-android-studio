package lowered.q3;

/** MigrationState.kt (q3.k$a$c) */
public final class MigrationState$a$c {
    /** Lq3/n; */
    public Object timelinePoint;

    /** <init>(Lq3/n;)V */
    public static void initialize(Object self, Object timelinePoint) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "timelinePoint";
        api.kotlin.jvm.internal.Intrinsics.f(timelinePoint, o0);
        i0 = ((api.q3.TimelinePoint) timelinePoint).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The migration is passed successfully, the actual Timeline point ID: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.q3.MigrationState$a) self).$init(o0, o1);
        ((api.q3.MigrationState$a$c) self).timelinePoint = timelinePoint;
        return;
    }
}
