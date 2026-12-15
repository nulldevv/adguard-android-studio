package lowered.n4;

/** MigrationState.kt (n4.k$b$a) */
public final class MigrationState$b$a {
    /** Ln4/n; */
    public Object point;
    public int passed;
    public int total;

    /** <init>(Ln4/n;II)V */
    public static void initialize(Object self, Object arg1, int passed, int total) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "point";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = ((api.n4.TimelinePoint) arg1).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Migration is in progress: passing the point #";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ", ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(passed);
        o0 = " of ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(total);
        o0 = " done";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.n4.MigrationState$b) self).$init(o0, o1);
        ((api.n4.MigrationState$b$a) self).point = arg1;
        ((api.n4.MigrationState$b$a) self).passed = passed;
        ((api.n4.MigrationState$b$a) self).total = total;
        return;
    }
}
