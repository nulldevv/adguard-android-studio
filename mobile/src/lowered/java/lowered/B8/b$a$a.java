package lowered.B8;

/** B8.b$a$a */
public final class b$a$a {
    /** LB8/b; */
    public Object a;
    /** LA8/q0; */
    public Object b;

    /** <init>(LB8/b;LA8/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.B8.b$a$a) self).a = arg1;
        ((api.B8.b$a$a) self).b = arg2;
        ((api.A8.g0$c$a) self).$init();
        return;
    }

    /** a(LA8/g0;LE8/i;)LE8/j; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "state";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "type";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = ((api.B8.b$a$a) self).a;
        o0 = ((api.B8.b$a$a) self).b;
        arg2 = ((api.E8.o) arg1).I(arg2);
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType";
        api.kotlin.jvm.internal.p.e(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.A8.G.class);
        o1 = api.A8.x0.INVARIANT;
        arg2 = ((api.A8.q0) o0).n(arg2, o1);
        o0 = "safeSubstitute(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = ((api.B8.b) arg1).f(arg2);
        api.kotlin.jvm.internal.p.d(arg1);
        return arg1;
    }
}
