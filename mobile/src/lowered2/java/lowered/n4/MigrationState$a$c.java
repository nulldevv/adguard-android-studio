package lowered.n4;

/** MigrationState.kt (n4.k$a$c) */
public final class MigrationState$a$c {
    /** Ln4/n; */
    public Object timelinePoint;

    /** <init>(Ln4/n;)V */
    public static void initialize(Object self, Object timelinePoint) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "timelinePoint";
        api.kotlin.jvm.internal.Intrinsics.g(timelinePoint, o0);
        i0 = ((api.n4.TimelinePoint) timelinePoint).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The migration is passed successfully, the actual Timeline point ID: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.n4.MigrationState$a) self).$init(o0, o1);
        ((api.n4.MigrationState$a$c) self).timelinePoint = timelinePoint;
        return;
    }
}
