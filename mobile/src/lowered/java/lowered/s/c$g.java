package lowered.s;

/** s.c$g */
public final class c$g {
    /** Ls/c; */
    public Object e;
    /** Ls/d; */
    public Object i;
    /** Ljava/util/Set; */
    public Object j;

    /** <init>(Ls/c;Ls/d;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.s.c$g) self).e = arg1;
        ((api.s.c$g) self).i = arg2;
        ((api.s.c$g) self).j = arg3;
        iA1 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LJ4/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.J4.a) arg1).p();
                    o1 = ((api.s.c$g) self).e;
                    o2 = ((api.s.c$g) self).i;
                    o1 = api.s.c.s6(o1, o2);
                    ((api.i5.c) o0).h(o1);
                    o0 = ((api.J4.a) arg1).j();
                    o1 = ((api.s.c$g) self).e;
                    o2 = ((api.s.c$g) self).i;
                    o3 = ((api.s.c$g) self).j;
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
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = api.s.c.z(o1);
                    o5 = ((api.h.d) o6).m(o5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    o1 = api.s.c.A5(o1, o2, o4);
                    ((api.i5.c) o0).h(o1);
                    i0 = 1;
                    ((api.J4.a) arg1).t(i0);
                    o0 = ((api.J4.a) arg1).h();
                    i1 = api.e.b.x;
                    ((api.i5.a) o0).g(i1);
                    o0 = api.K4.c.Activity;
                    o1 = api.s.c$g$a.$allocate();
                    o2 = ((api.s.c$g) self).e;
                    o3 = ((api.s.c$g) self).i;
                    o4 = ((api.s.c$g) self).j;
                    ((api.s.c$g$a) o1).$init(arg2, o2, o3, o4);
                    ((api.J4.a) arg1).q(o0, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J4.a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.s.c$g) self).a(arg1, arg2);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
