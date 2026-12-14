package lowered.J;

/** J.g$b */
public final class g$b {
    public String b;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "systemStoragePath";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Failed to find CA in system store by path: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        ((api.J.g) self).$init(o0, o1);
        ((api.J.g$b) self).b = arg1;
        return;
    }
}
