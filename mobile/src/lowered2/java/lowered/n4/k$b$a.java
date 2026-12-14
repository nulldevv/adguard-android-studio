package lowered.n4;

/** n4.k$b$a */
public final class k$b$a {
    /** Ln4/n; */
    public Object b;
    public int c;
    public int d;

    /** <init>(Ln4/n;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "point";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = ((api.n4.n) arg1).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Migration is in progress: passing the point #";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ", ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        o0 = " of ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(arg3);
        o0 = " done";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.n4.k$b) self).$init(o0, o1);
        ((api.n4.k$b$a) self).b = arg1;
        ((api.n4.k$b$a) self).c = arg2;
        ((api.n4.k$b$a) self).d = arg3;
        return;
    }
}
