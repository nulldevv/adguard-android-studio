package lowered.n4;

/** n4.k$a$c */
public final class k$a$c {
    /** Ln4/n; */
    public Object b;

    /** <init>(Ln4/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "timelinePoint";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = ((api.n4.n) arg1).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "The migration is passed successfully, the actual Timeline point ID: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.n4.k$a) self).$init(o0, o1);
        ((api.n4.k$a$c) self).b = arg1;
        return;
    }
}
