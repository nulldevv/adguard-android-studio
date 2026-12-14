package lowered.g4;

/** g4.a */
public final class a {
    /** Lg4/a$c; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Lo4/b; */
    public Object a;
    /** Lm3/k; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g4.a$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g4.a$c) o0).$init(o1);
        api.g4.a.d = o0;
        o0 = api.C3.q.a;
        o1 = api.g4.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.g4.a.e = o0;
        return;
    }

    /** <init>(Lo4/b;Lf4/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.g4.a) self).a = arg1;
        o0 = api.m3.k.$allocate();
        i1 = 1;
        ((api.m3.k) o0).$init(i1);
        ((api.g4.a) self).b = o0;
        arg1 = ((api.o4.b) arg1).e();
        ((api.g4.a) self).c = arg1;
        arg1 = api.g4.a$b.$allocate();
        ((api.g4.a$b) arg1).$init(arg2, self);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        return;
    }

    /** <init>(Lo4/b;Lf4/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.g4.a$a.$allocate();
        ((api.g4.a$a) o0).$init(arg3);
        ((api.g4.a) self).$init$2(arg1, arg2, o0);
        return;
    }

    /** u(Lg4/a;)Lo4/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.g4.a) arg1).a;
        return arg1;
    }

    /** v()LC3/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.g4.a.e;
        return o0;
    }

    /** w(Lg4/a;)Lm3/k; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.g4.a) arg1).b;
        return arg1;
    }

    /** a(Le4/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$l.$allocate();
        ((api.g4.a$l) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
        return arg1;
    }

    /** b(Le4/c;Ljava/lang/Long;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$q.$allocate();
        ((api.g4.a$q) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "deserializer";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.g4.a$h.$allocate();
        ((api.g4.a$h) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.g4.a) self).x(o0);
        return arg1;
    }

    /** d(Le4/c;Lx5/e;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$n.$allocate();
        ((api.g4.a$n) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.a) self).c;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g4.a$i.$allocate();
        ((api.g4.a$i) o0).$init(self);
        o0 = ((api.g4.a) self).x(o0);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$j.$allocate();
        ((api.g4.a$j) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
        return arg1;
    }

    /** h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$g.$allocate();
        ((api.g4.a$g) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        return arg1;
    }

    /** i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "serializer";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.g4.a$p.$allocate();
        ((api.g4.a$p) o0).$init(self, arg1, arg2, arg3);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** j(Le4/c;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$r.$allocate();
        ((api.g4.a$r) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.b(self, arg1, arg2);
        return arg1;
    }

    /** l(Le4/c;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$d.$allocate();
        ((api.g4.a$d) o0).$init(self, arg1);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** m(Le4/c;Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$m.$allocate();
        ((api.g4.a$m) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** n(Le4/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$k.$allocate();
        ((api.g4.a$k) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** o(Le4/c;Ljava/util/Set;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$s.$allocate();
        ((api.g4.a$s) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** p(Le4/c;Lx5/e$a;)Lx5/e; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.a(self, arg1, arg2);
        return arg1;
    }

    /** q(Le4/c;Lx5/e$a;)Le4/a; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.c(self, arg1, arg2);
        return arg1;
    }

    /** r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e; */
    public static Object r(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.g4.a$f.$allocate();
        ((api.g4.a$f) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.x5.e.class);
        return arg1;
    }

    /** s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$e.$allocate();
        ((api.g4.a$e) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.a) self).x(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        return arg1;
    }

    /** t(Le4/c;Ljava/lang/Integer;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.a$o.$allocate();
        ((api.g4.a$o) o0).$init(self, arg1, arg2);
        ((api.g4.a) self).x(o0);
        return;
    }

    /** x(Lt7/a;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.a) self).b;
        ((api.m3.k) o0).a();
        arg1 = ((api.t7.a) arg1).invoke();
        return arg1;
    }
}
