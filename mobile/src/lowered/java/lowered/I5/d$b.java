package lowered.I5;

/** I5.d$b */
public final class d$b {

    /** <init>(LI5/d$c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.I5.d) self).$init(o0, arg1);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I5.d) self).b();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.java.util.List) o0).add(arg1);
        ((api.I5.d) self).$parent$a(arg1);
        return;
    }
}
