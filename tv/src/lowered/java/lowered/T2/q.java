package lowered.T2;

/** T2.q */
public final class q {

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "UTF-8";
        arg1 = api.java.net.URLEncoder.encode(arg1, o0);
        o0 = "encode(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }
}
