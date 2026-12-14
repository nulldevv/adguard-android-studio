package lowered.R6;

/** R6.K$b */
public final class K$b {
    public boolean p;
    /** Ljava/util/List; */
    public Object q;
    /** LI7/l; */
    public Object r;

    /** <init>(LH7/n;LR6/m;Lq7/f;ZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i2 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "storageManager";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "container";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o5 = api.R6.b0.a;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.U6.g) o1).$init(o2, o3, o4, o5, i6);
                    ((api.R6.K$b) self).p = arg4;
                    iA2 = 0;
                    arg2 = null;
                    arg2 = api.H6.l.o(iA2, arg5);
                    arg3 = api.java.util.ArrayList.$allocate();
                    arg4 = 10;
                    arg4 = api.n6.q.x(arg2, arg4);
                    ((api.java.util.ArrayList) arg3).$init(arg4);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    oA4 = arg2;
                    oA4 = bridge.Runtime.cast(oA4, api.n6.I.class);
                    i5 = ((api.n6.I) oA4).nextInt();
                    oA4 = api.S6.g.b;
                    o1 = ((api.S6.g$a) oA4).b();
                    o3 = api.I7.x0.INVARIANT;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    arg5 = 84;
                    ((api.java.lang.StringBuilder) oA4).append$2(arg5);
                    ((api.java.lang.StringBuilder) oA4).append(i5);
                    oA4 = ((api.java.lang.StringBuilder) oA4).$toString();
                    o4 = api.q7.f.j(oA4);
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    o6 = arg1;
                    oA4 = api.U6.K.O0(o0, o1, i2, o3, o4, i5, o6);
                    ((api.java.util.Collection) arg3).add(oA4);
                    block = 1; continue;
                case 3:
                    ((api.R6.K$b) self).q = arg3;
                    arg2 = api.I7.l.$allocate();
                    arg3 = api.R6.h0.d(self);
                    oA4 = api.y7.c.p(self);
                    oA4 = ((api.R6.H) oA4).n();
                    oA4 = ((api.O6.h) oA4).i();
                    oA4 = api.n6.V.c(oA4);
                    ((api.I7.l) arg2).$init(self, arg3, oA4, arg1);
                    ((api.R6.K$b) self).r = arg2;
                    return;
            }
        }
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** H0()LB7/h$b; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.B7.h$b.b;
        return o0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I0()LI7/l; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.K$b) self).r;
        return o0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.R6.K$b) self).p;
        return i0;
    }

    /** J0(LJ7/g;)LB7/h$b; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.B7.h$b.b;
        return arg1;
    }

    /** O()LR6/d; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** P()LB7/h; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.K$b) self).H0();
        return o0;
    }

    /** R()LR6/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S6.g.b;
        o0 = ((api.S6.g$a) o0).b();
        return o0;
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.t.e;
        o1 = "PUBLIC";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.K$b) self).I0();
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j()LR6/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.R6.f.CLASS;
        return o0;
    }

    /** k()LR6/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.R6.E.FINAL;
        return o0;
    }

    /** l()Ljava/util/Collection; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** n0(LJ7/g;)LB7/h; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.R6.K$b) self).J0(arg1);
        return arg1;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.K$b) self).q;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U6.a) self).getName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " (not found)";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** x0()LR6/i0; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
