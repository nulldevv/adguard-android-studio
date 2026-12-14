package lowered.io.sentry;

/** io.sentry.u1 */
public final class u1 {
    /** Lio/sentry/protocol/r; */
    public Object e;
    /** Lio/sentry/protocol/c; */
    public Object i;
    /** Lio/sentry/protocol/p; */
    public Object j;
    /** Lio/sentry/protocol/m; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;
    public String m;
    public String n;
    public String o;
    /** Lio/sentry/protocol/B; */
    public Object p;
    /** Ljava/lang/Throwable; */
    public transient Object q;
    public String r;
    public String s;
    /** Ljava/util/List; */
    public Object t;
    /** Lio/sentry/protocol/d; */
    public Object u;
    /** Ljava/util/Map; */
    public Object v;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.r.$allocate();
        ((api.io.sentry.protocol.r) o0).$init();
        ((api.io.sentry.u1) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.protocol.c.$allocate();
        ((api.io.sentry.protocol.c) o0).$init();
        ((api.io.sentry.u1) self).i = o0;
        ((api.io.sentry.u1) self).e = arg1;
        return;
    }

    /** A(Lio/sentry/u1;Ljava/lang/String;)Ljava/lang/String; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).r = arg2;
        return arg2;
    }

    /** a(Lio/sentry/u1;)Lio/sentry/protocol/r; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).e;
        return arg1;
    }

    /** b(Lio/sentry/u1;Lio/sentry/protocol/r;)Lio/sentry/protocol/r; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).e = arg2;
        return arg2;
    }

    /** c(Lio/sentry/u1;)Lio/sentry/protocol/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).i;
        return arg1;
    }

    /** d(Lio/sentry/u1;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).s;
        return arg1;
    }

    /** e(Lio/sentry/u1;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).s = arg2;
        return arg2;
    }

    /** f(Lio/sentry/u1;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).t;
        return arg1;
    }

    /** g(Lio/sentry/u1;Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).t = arg2;
        return arg2;
    }

    /** h(Lio/sentry/u1;)Lio/sentry/protocol/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).u;
        return arg1;
    }

    /** i(Lio/sentry/u1;Lio/sentry/protocol/d;)Lio/sentry/protocol/d; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).u = arg2;
        return arg2;
    }

    /** j(Lio/sentry/u1;)Ljava/util/Map; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).v;
        return arg1;
    }

    /** k(Lio/sentry/u1;Ljava/util/Map;)Ljava/util/Map; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).v = arg2;
        return arg2;
    }

    /** l(Lio/sentry/u1;)Lio/sentry/protocol/p; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).j;
        return arg1;
    }

    /** m(Lio/sentry/u1;Lio/sentry/protocol/p;)Lio/sentry/protocol/p; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).j = arg2;
        return arg2;
    }

    /** n(Lio/sentry/u1;)Lio/sentry/protocol/m; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).k;
        return arg1;
    }

    /** o(Lio/sentry/u1;Lio/sentry/protocol/m;)Lio/sentry/protocol/m; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).k = arg2;
        return arg2;
    }

    /** p(Lio/sentry/u1;)Ljava/util/Map; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).l;
        return arg1;
    }

    /** q(Lio/sentry/u1;Ljava/util/Map;)Ljava/util/Map; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).l = arg2;
        return arg2;
    }

    /** r(Lio/sentry/u1;)Ljava/lang/String; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).m;
        return arg1;
    }

    /** s(Lio/sentry/u1;Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).m = arg2;
        return arg2;
    }

    /** t(Lio/sentry/u1;)Ljava/lang/String; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).n;
        return arg1;
    }

    /** u(Lio/sentry/u1;Ljava/lang/String;)Ljava/lang/String; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).n = arg2;
        return arg2;
    }

    /** v(Lio/sentry/u1;)Ljava/lang/String; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).o;
        return arg1;
    }

    /** w(Lio/sentry/u1;Ljava/lang/String;)Ljava/lang/String; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).o = arg2;
        return arg2;
    }

    /** x(Lio/sentry/u1;)Lio/sentry/protocol/B; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).p;
        return arg1;
    }

    /** y(Lio/sentry/u1;Lio/sentry/protocol/B;)Lio/sentry/protocol/B; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) arg1).p = arg2;
        return arg2;
    }

    /** z(Lio/sentry/u1;)Ljava/lang/String; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.u1) arg1).r;
        return arg1;
    }

    /** B()Ljava/util/List; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).t;
        return o0;
    }

    /** C()Lio/sentry/protocol/c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).i;
        return o0;
    }

    /** D()Lio/sentry/protocol/d; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).u;
        return o0;
    }

    /** E()Ljava/lang/String; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).s;
        return o0;
    }

    /** F()Ljava/lang/String; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).n;
        return o0;
    }

    /** G()Lio/sentry/protocol/r; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).e;
        return o0;
    }

    /** H()Ljava/util/Map; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).v;
        return o0;
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).o;
        return o0;
    }

    /** J()Ljava/lang/String; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).m;
        return o0;
    }

    /** K()Lio/sentry/protocol/m; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).k;
        return o0;
    }

    /** L()Lio/sentry/protocol/p; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).j;
        return o0;
    }

    /** M()Ljava/lang/String; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).r;
        return o0;
    }

    /** N()Ljava/util/Map; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).l;
        return o0;
    }

    /** O()Ljava/lang/Throwable; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.u1) self).q;
                    i1 = (o0 instanceof api.io.sentry.exception.a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.exception.a.class);
                    o0 = ((api.io.sentry.exception.a) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** P()Ljava/lang/Throwable; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).q;
        return o0;
    }

    /** Q()Lio/sentry/protocol/B; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.u1) self).p;
        return o0;
    }

    /** R(Ljava/util/List;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        arg1 = api.io.sentry.util.b.c(arg1);
        ((api.io.sentry.u1) self).t = arg1;
        return;
    }

    /** S(Lio/sentry/protocol/d;)V */
    public static void S(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).u = arg1;
        return;
    }

    /** T(Ljava/lang/String;)V */
    public static void T(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).s = arg1;
        return;
    }

    /** U(Ljava/lang/String;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).n = arg1;
        return;
    }

    /** V(Lio/sentry/protocol/r;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).e = arg1;
        return;
    }

    /** W(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void W(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.u1) self).v;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.io.sentry.u1) self).v = o0;
                case 2:
                    o0 = ((api.io.sentry.u1) self).v;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** X(Ljava/util/Map;)V */
    public static void X(Object self, Object arg1) throws Throwable {
        arg1 = api.io.sentry.util.b.e(arg1);
        ((api.io.sentry.u1) self).v = arg1;
        return;
    }

    /** Y(Ljava/lang/String;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).o = arg1;
        return;
    }

    /** Z(Ljava/lang/String;)V */
    public static void Z(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).m = arg1;
        return;
    }

    /** a0(Lio/sentry/protocol/m;)V */
    public static void a0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).k = arg1;
        return;
    }

    /** b0(Lio/sentry/protocol/p;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).j = arg1;
        return;
    }

    /** c0(Ljava/lang/String;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).r = arg1;
        return;
    }

    /** d0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void d0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.u1) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.io.sentry.u1) self).l = o0;
                case 2:
                    o0 = ((api.io.sentry.u1) self).l;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** e0(Ljava/util/Map;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        arg1 = api.io.sentry.util.b.e(arg1);
        ((api.io.sentry.u1) self).l = arg1;
        return;
    }

    /** f0(Lio/sentry/protocol/B;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.u1) self).p = arg1;
        return;
    }
}
