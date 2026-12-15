package lowered.J;

/** HttpsCertificateRemoveResult.kt (J.g$d) */
public final class HttpsCertificateRemoveResult$d {
    /** Ljava/lang/Exception; */
    public Object exception;

    /** <init>(Ljava/lang/Exception;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "exception";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "An error occurred during CA removing: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        ((api.J.HttpsCertificateRemoveResult) self).$init(o0, o1);
        ((api.J.HttpsCertificateRemoveResult$d) self).exception = arg1;
        return;
    }
}
