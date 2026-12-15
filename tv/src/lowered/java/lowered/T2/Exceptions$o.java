package lowered.T2;

/** Exceptions.kt (T2.o) */
public final class Exceptions$o {
    public int statusCode;

    /** <init>(I)V */
    public static void initialize(Object self, int statusCode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Response status is ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(statusCode);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.Exception) self).$init(o0);
        ((api.T2.Exceptions$o) self).statusCode = statusCode;
        return;
    }
}
