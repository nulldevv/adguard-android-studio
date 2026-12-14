package lowered.J;

/** J.g$d */
public final class g$d {
    /** Ljava/lang/Exception; */
    public Object b;

    /** <init>(Ljava/lang/Exception;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "exception";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "An error occurred during CA removing: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        ((api.J.g) self).$init(o0, o1);
        ((api.J.g$d) self).b = arg1;
        return;
    }
}
