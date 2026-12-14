package lowered.q3;

/** q3.a */
public final class a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.a) self).a = arg1;
        return;
    }

    /** <init>(Lm3/P;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.q3.a$a.$allocate();
        ((api.q3.a$a) o0).$init(arg1);
        ((api.q3.a) self).$init$2(o0);
        return;
    }

    /** a(Lt7/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.q3.a) self).a;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }
}
