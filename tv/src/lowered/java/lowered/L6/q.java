package lowered.L6;

/** L6.q */
public final class q {
    /** Lm6/g; */
    public Object x;

    /** <init>(LL6/n;LR6/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.L6.w) self).$init(arg1, arg2);
        arg1 = api.m6.k.PUBLICATION;
        arg2 = api.L6.q$b.$allocate();
        ((api.L6.q$b) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.q) self).x = arg1;
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.L6.w) self).$init(arg1, arg2, arg3, arg4);
        arg1 = api.m6.k.PUBLICATION;
        arg2 = api.L6.q$b.$allocate();
        ((api.L6.q$b) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.q) self).x = arg1;
        return;
    }

    /** R()LL6/q$a; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.q) self).x;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.q$a.class);
        return o0;
    }

    /** getSetter()LI6/g$a; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.q) self).R();
        return o0;
    }

    /** getSetter()LI6/i$a; */
    public static Object getSetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.q) self).R();
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.q) self).R();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        ((api.L6.j) o0).call(arg1);
        return;
    }
}
