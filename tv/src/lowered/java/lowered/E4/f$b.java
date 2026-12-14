package lowered.E4;

/** E4.f$b */
public final class f$b {

    /** <init>(LE4/f$c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.E4.f) self).$init(o0, arg1);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.E4.f) self).b();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.java.util.List) o0).add(arg1);
        ((api.E4.f) self).$parent$a(arg1);
        return;
    }
}
