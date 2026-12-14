package lowered.J;

/** J.f$d */
public final class f$d {

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "th";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "An error occurred during CA moving: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.J.f) self).$init(arg1, o0);
        return;
    }
}
