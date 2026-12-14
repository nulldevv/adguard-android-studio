package lowered.j3;

/** j3.c */
public final class c {
    /** Lj3/c$c; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lt3/a; */
    public Object a;
    /** Lp2/j; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j3.c$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j3.c$c) o0).$init(o1);
        api.j3.c.c = o0;
        o0 = api.F2.q.a;
        o1 = api.j3.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.j3.c.d = o0;
        return;
    }

    /** <init>(Lt3/a;Li3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.j3.c) self).a = arg1;
        arg1 = api.p2.j.$allocate();
        i0 = 1;
        ((api.p2.j) arg1).$init(i0);
        ((api.j3.c) self).b = arg1;
        arg1 = api.j3.c$b.$allocate();
        ((api.j3.c$b) arg1).$init(arg2, self);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        return;
    }

    /** <init>(Lt3/a;Li3/a;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "_adapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j3.c$a.$allocate();
        ((api.j3.c$a) o0).$init(arg3);
        ((api.j3.c) self).$init(arg1, arg2, o0);
        return;
    }

    /** u()LF2/n; */
    public static Object u() throws Throwable {
        Object o0 = null;
        o0 = api.j3.c.d;
        return o0;
    }

    /** v(Lj3/c;)Lp2/j; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.j3.c) arg1).b;
        return arg1;
    }

    /** g(Lo3/c;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$i.$allocate();
        ((api.j3.c$i) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** i(Lo3/c;)Lo3/c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$e.$allocate();
        ((api.j3.c$e) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.c.class);
        return arg1;
    }

    /** j(Ljava/lang/String;)Lo3/c; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$h.$allocate();
        ((api.j3.c$h) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.c.class);
        return arg1;
    }

    /** l(Lo3/c;Ljava/lang/String;)Z */
    public static int l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "content";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.j3.c$l.$allocate();
        ((api.j3.c$l) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** m(Lo3/c;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$k.$allocate();
        ((api.j3.c$k) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** n(Lo3/c;)Lo3/c; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$d.$allocate();
        ((api.j3.c$d) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.c.class);
        return arg1;
    }

    /** o(Lo3/c;[B)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "content";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.j3.c$m.$allocate();
        ((api.j3.c$m) o0).$init(self, arg1, arg2);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** p(Lo3/c;)Ljava/util/List; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$j.$allocate();
        ((api.j3.c$j) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** q()Lo3/c; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j3.c$g.$allocate();
        ((api.j3.c$g) o0).$init(self);
        o0 = ((api.j3.c) self).w(o0);
        o0 = bridge.Runtime.cast(o0, api.o3.c.class);
        return o0;
    }

    /** r(Lo3/c;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j3.c$f.$allocate();
        ((api.j3.c$f) o0).$init(self, arg1);
        arg1 = ((api.j3.c) self).w(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** w(LB6/a;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.j3.c) self).b;
        ((api.p2.j) o0).a();
        arg1 = ((api.B6.a) arg1).invoke();
        return arg1;
    }

    /** x()Lt3/a; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.c) self).a;
        return o0;
    }
}
