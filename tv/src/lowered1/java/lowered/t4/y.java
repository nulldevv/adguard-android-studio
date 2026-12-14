package lowered.t4;

/** t4.y */
public final class y {

    /** a(Lt4/x;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "str";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = "UTF-8";
        arg1 = api.java.net.URLDecoder.decode(arg2, arg1);
        return arg1;
    }

    /** b(Lt4/x;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "str";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = "UTF-8";
        arg1 = api.java.net.URLEncoder.encode(arg2, arg1);
        return arg1;
    }
}
