package lowered.J;

/** HttpsCertificateMoveResult.kt (J.f$d) */
public final class HttpsCertificateMoveResult$d {

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object th) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "th";
        api.kotlin.jvm.internal.Intrinsics.g(th, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "An error occurred during CA moving: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(th);
        th = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.J.HttpsCertificateMoveResult) self).$init(th, o0);
        return;
    }
}
