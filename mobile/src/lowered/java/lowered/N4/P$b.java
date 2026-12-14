package lowered.N4;

/** N4.P$b */
public final class P$b {
    /** LN4/P; */
    public Object a;

    /** <init>(LN4/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.P$b) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LN4/S;I)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "entity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N4.P$b) self).a;
        o0 = api.N4.P.d(o0);
        oA2 = ((api.N4.P$b) self).h(arg2);
        ((api.O4.c) o0).d(arg1, oA2);
        arg1 = ((api.N4.P$b) self).a;
        oA2 = api.N4.P.d(arg1);
        oA2 = ((api.O4.c) oA2).h();
        ((api.N4.P) arg1).q(oA2);
        return;
    }

    /** b(Ljava/util/List;I)V */
    public static void b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "entities";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N4.P$b) self).a;
        o0 = api.N4.P.d(o0);
        oA2 = ((api.N4.P$b) self).h(arg2);
        ((api.O4.c) o0).b(arg1, oA2);
        arg1 = ((api.N4.P$b) self).a;
        oA2 = api.N4.P.d(arg1);
        oA2 = ((api.O4.c) oA2).h();
        ((api.N4.P) arg1).q(oA2);
        return;
    }

    /** c(LN4/e0$a;LN4/S;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "entity";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        ((api.N4.P$b) self).a(arg2, iA1);
        return;
    }

    /** d(LN4/e0$a;Ljava/util/List;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "entities";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        ((api.N4.P$b) self).b(arg2, iA1);
        return;
    }

    /** e(LN4/e0$a;LN4/S;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "entity";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        iA1 = iA1 + -1;
        ((api.N4.P$b) self).a(arg2, iA1);
        return;
    }

    /** f(LN4/S;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "entity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0x7fffffff;
        ((api.N4.P$b) self).a(arg1, i0);
        return;
    }

    /** g(I)LN4/I; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.N4.P$b) self).h(arg1);
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.N4.P$b) self).a;
                    o1 = api.N4.P.d(o1);
                    i1 = ((api.O4.c) o1).i(oA1);
                    i2 = -1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.N4.P$b) self).a;
                    o2 = api.N4.P.d(o0);
                    o2 = ((api.O4.c) o2).h();
                    ((api.N4.P) o0).q(o2);
                    o0 = api.N4.I.$allocate();
                    ((api.N4.I) o0).$init(oA1, i1);
                    return o0;
            }
        }
    }

    /** h(I)LN4/S; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = ((api.N4.P$b) self).a;
        o0 = ((api.androidx.recyclerview.widget.ListAdapter) o0).getCurrentList();
        o1 = "getCurrentList(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o2 = ((api.N4.P$b) self).a;
        o2 = ((api.androidx.recyclerview.widget.ListAdapter) o2).getCurrentList();
        api.kotlin.jvm.internal.p.f(o2, o1);
        arg1 = ((api.N4.P$b) self).i(arg1, o2);
        oA1 = api.f7.q.o0(o0, arg1);
        oA1 = bridge.Runtime.cast(oA1, api.N4.S.class);
        return oA1;
    }

    /** i(ILjava/util/List;)I */
    public static int i(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.o(arg2);
                    block = 4; continue;
                case 2:
                    if (arg1 >= 0) { block = 4; continue; }
                case 3:
                    arg1 = -1;
                case 4:
                    return arg1;
            }
        }
    }

    /** j(I)LN4/I; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.N4.P$b) self).h(arg1);
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.N4.P$b) self).a;
                    o1 = api.N4.P.d(o1);
                    i1 = ((api.O4.c) o1).k(oA1);
                    i2 = -1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.N4.P$b) self).a;
                    o2 = api.N4.P.d(o0);
                    o2 = ((api.O4.c) o2).h();
                    ((api.N4.P) o0).q(o2);
                    o0 = api.N4.I.$allocate();
                    ((api.N4.I) o0).$init(oA1, i1);
                    return o0;
            }
        }
    }

    /** k(II)V */
    public static void k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    oA2 = api.z7.l.q(i0, arg2);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = oA2;
                    o1 = bridge.Runtime.cast(o1, api.f7.I.class);
                    i1 = ((api.f7.I) o1).nextInt();
                    i1 = i1 + arg1;
                    o1 = ((api.N4.P$b) self).h(i1);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    oA1 = ((api.N4.P$b) self).a;
                    oA1 = api.N4.P.d(oA1);
                    arg1 = ((api.O4.c) oA1).j(o0);
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.N4.P$b) self).a;
                    oA2 = api.N4.P.d(oA1);
                    oA2 = ((api.O4.c) oA2).h();
                    ((api.N4.P) oA1).q(oA2);
                case 6:
                    return;
            }
        }
    }

    /** l(LN4/e0$a;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        ((api.N4.P$b) self).j(iA1);
        return;
    }

    /** m(LN4/e0$a;I)V */
    public static void m(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        iA1 = iA1 + 1;
        ((api.N4.P$b) self).k(iA1, arg2);
        return;
    }

    /** n(LN4/e0$a;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        iA1 = iA1 + -1;
        ((api.N4.P$b) self).j(iA1);
        return;
    }

    /** o(LN4/S;I)V */
    public static void o(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    oA2 = ((api.N4.P$b) self).h(arg2);
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.N4.P$b) self).a;
                    o0 = api.N4.P.d(o0);
                    ((api.O4.c) o0).l(arg1, oA2);
                    arg1 = ((api.N4.P$b) self).a;
                    oA2 = api.N4.P.d(arg1);
                    oA2 = ((api.O4.c) oA2).h();
                    ((api.N4.P) arg1).q(oA2);
                    return;
            }
        }
    }

    /** p(LN4/e0$a;LN4/S;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "entity";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        iA1 = iA1 + -1;
        ((api.N4.P$b) self).o(arg2, iA1);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.N4.P$b) self).a;
        o0 = api.N4.P.e(o0);
        o1 = api.N4.P$b$a.$allocate();
        o2 = ((api.N4.P$b) self).a;
        ((api.N4.P$b$a) o1).$init(o2);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }
}
