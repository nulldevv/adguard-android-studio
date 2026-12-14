package lowered.j3;

/** j3.a */
public final class a {
    /** Lj3/a$c; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lr3/b; */
    public Object a;
    /** Lp2/j; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j3.a$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j3.a$c) o0).$init(o1);
        api.j3.a.d = o0;
        o0 = api.F2.q.a;
        o1 = api.j3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.j3.a.e = o0;
        return;
    }

    /** <init>(Lr3/b;Li3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.j3.a) self).a = arg1;
        o0 = api.p2.j.$allocate();
        i1 = 1;
        ((api.p2.j) o0).$init(i1);
        ((api.j3.a) self).b = o0;
        arg1 = ((api.r3.b) arg1).h();
        ((api.j3.a) self).c = arg1;
        arg1 = api.j3.a$b.$allocate();
        ((api.j3.a$b) arg1).$init(arg2, self);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        return;
    }

    /** <init>(Lr3/b;Li3/a;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j3.a$a.$allocate();
        ((api.j3.a$a) o0).$init(arg3);
        ((api.j3.a) self).$init$2(arg1, arg2, o0);
        return;
    }

    /** u(Lj3/a;)Lr3/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.j3.a) arg1).a;
        return arg1;
    }

    /** v()LF2/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.j3.a.e;
        return o0;
    }

    /** w(Lj3/a;)Lp2/j; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.j3.a) arg1).b;
        return arg1;
    }

    /** a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$e.$allocate();
        ((api.j3.a$e) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        return arg1;
    }

    /** b(Lh3/c;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$d.$allocate();
        ((api.j3.a$d) o0).$init(self, arg1);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** c(Lh3/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$k.$allocate();
        ((api.j3.a$k) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** d(Lh3/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$l.$allocate();
        ((api.j3.a$l) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
        return arg1;
    }

    /** e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$j.$allocate();
        ((api.j3.a$j) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
        return arg1;
    }

    /** f(Lh3/c;Ljava/util/Set;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$s.$allocate();
        ((api.j3.a$s) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** g(Lh3/c;Ljava/lang/Long;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$q.$allocate();
        ((api.j3.a$q) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** h()Lkotlin/jvm/functions/Function1; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.a) self).c;
        return o0;
    }

    /** i(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j3.a$f.$allocate();
        ((api.j3.a$f) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.t4.e.class);
        return arg1;
    }

    /** j(Lh3/c;Lt4/e$a;)Lt4/e; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.a(self, arg1, arg2);
        return arg1;
    }

    /** k(Lh3/c;Lt4/e$a;)Lh3/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.c(self, arg1, arg2);
        return arg1;
    }

    /** l()Ljava/util/Set; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j3.a$i.$allocate();
        ((api.j3.a$i) o0).$init(self);
        o0 = ((api.j3.a) self).x(o0);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** m(Lh3/c;Lkotlin/jvm/functions/Function1;)Lh3/a; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.b(self, arg1, arg2);
        return arg1;
    }

    /** n(Lh3/c;Ljava/lang/Integer;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$o.$allocate();
        ((api.j3.a$o) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "deserializer";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j3.a$h.$allocate();
        ((api.j3.a$h) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.j3.a) self).x(o0);
        return arg1;
    }

    /** p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$g.$allocate();
        ((api.j3.a$g) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        return arg1;
    }

    /** q(Lh3/c;Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$m.$allocate();
        ((api.j3.a$m) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** r(Lh3/c;Ljava/lang/String;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$r.$allocate();
        ((api.j3.a$r) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "serializer";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j3.a$p.$allocate();
        ((api.j3.a$p) o0).$init(self, arg1, arg2, arg3);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** t(Lh3/c;Lt4/e;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.a$n.$allocate();
        ((api.j3.a$n) o0).$init(self, arg1, arg2);
        ((api.j3.a) self).x(o0);
        return;
    }

    /** x(LB6/a;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.a) self).b;
        ((api.p2.j) o0).a();
        arg1 = ((api.B6.a) arg1).invoke();
        return arg1;
    }
}
