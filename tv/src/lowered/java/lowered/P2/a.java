package lowered.P2;

/** P2.a */
public final class a {
    /** LP2/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    public String c;
    /** Lr2/f; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P2.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P2.a$a) o0).$init(o1);
        api.P2.a.e = o0;
        o0 = api.F2.q.a;
        o1 = api.P2.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.P2.a.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.r2.f.$allocate();
        ((api.r2.f) o0).$init(arg2);
        ((api.P2.a) self).$init$2(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lr2/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P2.a) self).c = arg1;
        ((api.P2.a) self).d = arg2;
        return;
    }

    /** R1()LP2/a$a; */
    public static Object R1() throws Throwable {
        Object o0 = null;
        o0 = api.P2.a.e;
        return o0;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.P2.a.f;
        return o0;
    }

    /** T1(LP2/a;)Ljava/lang/String; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.P2.a) arg1).c;
        return arg1;
    }

    /** U1(Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void U1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.a) self).d;
                    o1 = ((api.P2.a) self).c;
                    o2 = api.kotlin.jvm.internal.J.$allocate();
                    i3 = 2;
                    ((api.kotlin.jvm.internal.J) o2).$init(i3);
                    o3 = ((api.P2.b) self).O0();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.B6.a.class);
                    o6 = api.P2.a$b.$allocate();
                    ((api.P2.a$b) o6).$init(o5, arg1, arg2, self);
                    o5 = api.r2.j.a(o6);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.r2.h[iA1];
                    arg1 = ((api.java.util.Collection) o4).toArray(arg1);
                    ((api.kotlin.jvm.internal.J) o2).b(arg1);
                    arg1 = api.P2.a$c.$allocate();
                    ((api.P2.a$c) arg1).$init(arg2);
                    arg1 = api.r2.j.b(arg1);
                    ((api.kotlin.jvm.internal.J) o2).a(arg1);
                    iA1 = ((api.kotlin.jvm.internal.J) o2).c();
                    arg1 = new api.r2.h[iA1];
                    arg1 = ((api.kotlin.jvm.internal.J) o2).d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.r2.h[].class);
                    ((api.r2.f) o0).f(o1, arg1);
                    return;
            }
        }
    }

    /** z0(Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "stateListener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "finish";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.p2.j.$allocate();
        i1 = 1;
        ((api.p2.j) o0).$init(i1);
        o1 = api.P2.a$d.$allocate();
        ((api.P2.a$d) o1).$init(arg2, o0);
        ((api.P2.a) self).U1(arg1, o1);
        ((api.p2.j) o0).a();
        return;
    }
}
