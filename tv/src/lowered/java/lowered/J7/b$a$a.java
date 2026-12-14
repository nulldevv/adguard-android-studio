package lowered.J7;

/** J7.b$a$a */
public final class b$a$a {
    /** LJ7/b; */
    public Object a;
    /** LI7/q0; */
    public Object b;

    /** <init>(LJ7/b;LI7/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.J7.b$a$a) self).a = arg1;
        ((api.J7.b$a$a) self).b = arg2;
        ((api.I7.g0$c$a) self).$init();
        return;
    }

    /** a(LI7/g0;LM7/i;)LM7/j; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "state";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "type";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = ((api.J7.b$a$a) self).a;
        o0 = ((api.J7.b$a$a) self).b;
        arg2 = ((api.M7.o) arg1).o(arg2);
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType";
        api.kotlin.jvm.internal.p.d(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.I7.G.class);
        o1 = api.I7.x0.INVARIANT;
        arg2 = ((api.I7.q0) o0).n(arg2, o1);
        o0 = "safeSubstitute(...)";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        arg1 = ((api.J7.b) arg1).c(arg2);
        api.kotlin.jvm.internal.p.c(arg1);
        return arg1;
    }
}
