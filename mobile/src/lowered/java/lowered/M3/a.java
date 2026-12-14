package lowered.M3;

/** M3.a */
public final class a {
    /** LM3/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    public String c;
    /** Lo3/f; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M3.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M3.a$a) o0).$init(o1);
        api.M3.a.e = o0;
        o0 = api.C3.q.a;
        o1 = api.M3.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.M3.a.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.o3.f.$allocate();
        ((api.o3.f) o0).$init(arg2);
        ((api.M3.a) self).$init$2(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lo3/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M3.a) self).c = arg1;
        ((api.M3.a) self).d = arg2;
        return;
    }

    /** K1(LM3/a;)Ljava/lang/String; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.M3.a) arg1).c;
        return arg1;
    }

    /** R0()LM3/a$a; */
    public static Object R0() throws Throwable {
        Object o0 = null;
        o0 = api.M3.a.e;
        return o0;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.M3.a.f;
        return o0;
    }

    /** D(Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "stateListener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "finish";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.m3.k.$allocate();
        i1 = 1;
        ((api.m3.k) o0).$init(i1);
        o1 = api.M3.a$d.$allocate();
        ((api.M3.a$d) o1).$init(arg2, o0);
        ((api.M3.a) self).c2(arg1, o1);
        ((api.m3.k) o0).a();
        return;
    }

    /** c2(Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void c2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M3.a) self).d;
                    o1 = ((api.M3.a) self).c;
                    o2 = api.kotlin.jvm.internal.K.$allocate();
                    i3 = 2;
                    ((api.kotlin.jvm.internal.K) o2).$init(i3);
                    o3 = ((api.M3.b) self).z();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.t7.a.class);
                    o6 = api.M3.a$b.$allocate();
                    ((api.M3.a$b) o6).$init(o5, arg1, arg2, self);
                    o5 = api.o3.j.a(o6);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.o3.h[iA1];
                    arg1 = ((api.java.util.Collection) o4).toArray(arg1);
                    ((api.kotlin.jvm.internal.K) o2).b(arg1);
                    arg1 = api.M3.a$c.$allocate();
                    ((api.M3.a$c) arg1).$init(arg2);
                    arg1 = api.o3.j.b(arg1);
                    ((api.kotlin.jvm.internal.K) o2).a(arg1);
                    iA1 = ((api.kotlin.jvm.internal.K) o2).c();
                    arg1 = new api.o3.h[iA1];
                    arg1 = ((api.kotlin.jvm.internal.K) o2).d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.o3.h[].class);
                    ((api.o3.f) o0).f(o1, arg1);
                    return;
            }
        }
    }
}
