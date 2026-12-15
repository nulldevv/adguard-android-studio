package lowered.P3;

/** Exceptions.kt (P3.b) */
public final class Exceptions$b {

    /** <init>(Le7/D;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "e";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Base url was not specified: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.io.IOException) self).$init(arg1);
        return;
    }
}
