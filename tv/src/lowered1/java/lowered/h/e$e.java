package lowered.h;

/** h.e$e */
public final class e$e {
    /** Lh/e$e$b; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Le1/d; */
    public Object a;
    /** Lp2/e; */
    public Object b;
    public boolean c;
    /** Lp2/K; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.e$e$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.e$e$b) o0).$init(o1);
        api.h.e$e.f = o0;
        o0 = api.F2.q.a;
        o1 = api.h.e$e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.h.e$e.g = o0;
        return;
    }

    /** <init>(Le1/d;Lp2/e;Lp2/M;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "updateManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.e$e) self).a = arg1;
        ((api.h.e$e) self).b = arg2;
        ((api.h.e$e) self).c = arg4;
        arg1 = "initial-crlite-update";
        arg1 = ((api.p2.M) arg3).b(arg1);
        ((api.h.e$e) self).d = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.h.e$e) self).e = arg1;
        o5 = api.h.e$e$a.$allocate();
        ((api.h.e$e$a) o5).$init(self);
        arg3 = api.I2.g.class;
        o1 = api.kotlin.jvm.internal.G.b(arg3);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = arg2;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg1 = api.h.e$e.g;
        arg2 = "InitialCRLiteUpdateAssistant is initialized";
        ((api.F2.n) arg1).info(arg2);
        return;
    }

    /** <init>(Le1/d;Lp2/e;Lp2/M;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA4 = null;
                case 2:
                    ((api.h.e$e) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lh/e$e;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.h.e$e) arg1).b;
        return arg1;
    }

    /** b()LF2/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.h.e$e.g;
        return o0;
    }

    /** c(Lh/e$e;)Ljava/util/ArrayList; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.e$e) arg1).e;
        return arg1;
    }

    /** d(Lh/e$e;)Le1/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.h.e$e) arg1).a;
        return arg1;
    }

    /** e(Lh/e$e;LP2/d;Lp2/j;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.h.e$e) arg1).g(arg2, arg3);
        return;
    }

    /** f(Lh/e$e;LI2/g;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.h.e$e) arg1).h(arg2);
        return;
    }

    /** g(LP2/d;Lp2/j;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.h.e$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.h.e$c.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.h.e$e.g;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "An unexpected state \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(arg1);
                    arg1 = "\' was received";
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o0).debug(arg1);
                    ((api.p2.j) arg2).c();
                    arg1 = ((api.h.e$e) self).b;
                    arg2 = ((api.h.e$e) self).e;
                    api.p2.e$a.b(arg1, arg2, i3, i2, o1);
                    return;
                case 5:
                    arg1 = api.h.e$c$b.a;
                    iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.h.e$e.g;
                    arg2 = "CRLite DB update is in progress";
                    ((api.F2.n) arg1).debug(arg2);
                    return;
                case 7:
                    iA1 = (o0 instanceof api.h.e$c$a ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = api.h.e$e.g;
                    o0 = bridge.Runtime.cast(o0, api.h.e$c$a.class);
                    o4 = ((api.h.e$c$a) o0).a();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "CRLite DB update finished with state: \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.n) arg1).debug(o4);
                    arg1 = ((api.h.e$c$a) o0).a();
                    iA1 = (arg1 instanceof api.h.e$b$a ? 1 : 0);
                    iA1 = iA1 ^ 1;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    iA1 = ((api.h.e$e) self).c;
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.h.e$e) self).b;
                    o0 = ((api.h.e$e) self).e;
                    api.p2.e$a.b(arg1, o0, i3, i2, o1);
                case 11:
                    ((api.p2.j) arg2).c();
                case 12:
                    return;
            }
        }
    }

    /** h(LI2/g;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h.e$e) self).d;
        o1 = api.h.e$e$c.$allocate();
        ((api.h.e$e$c) o1).$init(arg1, self);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
