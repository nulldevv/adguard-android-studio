package lowered.L6;

/** L6.w */
public final class w {
    /** Lm6/g; */
    public Object v;
    /** Lm6/g; */
    public Object w;

    /** <init>(LL6/n;LR6/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.L6.A) self).$init(arg1, arg2);
        arg1 = api.m6.k.PUBLICATION;
        arg2 = api.L6.w$b.$allocate();
        ((api.L6.w$b) arg2).$init(self);
        arg2 = api.m6.h.b(arg1, arg2);
        ((api.L6.w) self).v = arg2;
        arg2 = api.L6.w$c.$allocate();
        ((api.L6.w$c) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.w) self).w = arg1;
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
        ((api.L6.A) self).$init(arg1, arg2, arg3, arg4);
        arg1 = api.m6.k.PUBLICATION;
        arg2 = api.L6.w$b.$allocate();
        ((api.L6.w$b) arg2).$init(self);
        arg2 = api.m6.h.b(arg1, arg2);
        ((api.L6.w) self).v = arg2;
        arg2 = api.L6.w$c.$allocate();
        ((api.L6.w$c) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.w) self).w = arg1;
        return;
    }

    /** N()LL6/A$c; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.w) self).Q();
        return o0;
    }

    /** Q()LL6/w$a; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.w) self).v;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.w$a.class);
        return o0;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.w) self).Q();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.L6.j) o0).call(arg1);
        return arg1;
    }

    /** getDelegate(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.L6.w) self).w;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        i1 = 0;
        o1 = null;
        arg1 = ((api.L6.A) self).L(o0, arg1, o1);
        return arg1;
    }

    /** getGetter()LI6/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.w) self).Q();
        return o0;
    }

    /** getGetter()LI6/m$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.w) self).Q();
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L6.w) self).get(arg1);
        return arg1;
    }
}
