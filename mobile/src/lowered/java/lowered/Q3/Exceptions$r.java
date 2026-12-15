package lowered.Q3;

/** Exceptions.kt (Q3.r) */
public final class Exceptions$r {

    /** <init>(JLjava/lang/String;)V */
    public static void initialize(Object self, long arg1, Object url) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "The response from ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(url);
        url = " exceeded the limit of ";
        ((api.java.lang.StringBuilder) o0).append(url);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = " bytes";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.Exception) self).$init(oA1);
        return;
    }
}
