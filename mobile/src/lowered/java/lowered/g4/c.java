package lowered.g4;

/** g4.c */
public final class c {
    /** Lg4/c$c; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lq4/a; */
    public Object a;
    /** Lm3/k; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g4.c$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g4.c$c) o0).$init(o1);
        api.g4.c.c = o0;
        o0 = api.C3.q.a;
        o1 = api.g4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.g4.c.d = o0;
        return;
    }

    /** <init>(Lq4/a;Lf4/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.g4.c) self).a = arg1;
        arg1 = api.m3.k.$allocate();
        i0 = 1;
        ((api.m3.k) arg1).$init(i0);
        ((api.g4.c) self).b = arg1;
        arg1 = api.g4.c$b.$allocate();
        ((api.g4.c$b) arg1).$init(arg2, self);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        return;
    }

    /** <init>(Lq4/a;Lf4/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "_adapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.g4.c$a.$allocate();
        ((api.g4.c$a) o0).$init(arg3);
        ((api.g4.c) self).$init(arg1, arg2, o0);
        return;
    }

    /** w()LC3/n; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.g4.c.d;
        return o0;
    }

    /** x(Lg4/c;)Lm3/k; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.g4.c) arg1).b;
        return arg1;
    }

    /** f(Ll4/e;)Ll4/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$d.$allocate();
        ((api.g4.c$d) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.e.class);
        return arg1;
    }

    /** g(Ll4/e;)Ll4/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$e.$allocate();
        ((api.g4.c$e) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.e.class);
        return arg1;
    }

    /** h(Ll4/e;[B)Z */
    public static int h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "content";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.g4.c$m.$allocate();
        ((api.g4.c$m) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** j(Ll4/e;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "content";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.g4.c$l.$allocate();
        ((api.g4.c$l) o0).$init(self, arg1, arg2);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** k(Ljava/lang/String;)Ll4/e; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$h.$allocate();
        ((api.g4.c$h) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.e.class);
        return arg1;
    }

    /** m(Ll4/e;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$k.$allocate();
        ((api.g4.c$k) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** o(Ll4/e;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$f.$allocate();
        ((api.g4.c$f) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** p(Ll4/e;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$i.$allocate();
        ((api.g4.c$i) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** s()Ll4/e; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g4.c$g.$allocate();
        ((api.g4.c$g) o0).$init(self);
        o0 = ((api.g4.c) self).y(o0);
        o0 = bridge.Runtime.cast(o0, api.l4.e.class);
        return o0;
    }

    /** t(Ll4/e;)Ljava/util/List; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.g4.c$j.$allocate();
        ((api.g4.c$j) o0).$init(self, arg1);
        arg1 = ((api.g4.c) self).y(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** y(Lt7/a;)Ljava/lang/Object; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.g4.c) self).b;
        ((api.m3.k) o0).a();
        arg1 = ((api.t7.a) arg1).invoke();
        return arg1;
    }

    /** z()Lq4/a; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.c) self).a;
        return o0;
    }
}
